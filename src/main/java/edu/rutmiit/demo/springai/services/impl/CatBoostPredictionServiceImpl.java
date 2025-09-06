package edu.rutmiit.demo.springai.services.impl;

import ai.catboost.CatBoostError;
import ai.catboost.CatBoostModel;
import ai.catboost.CatBoostPredictions;
import edu.rutmiit.demo.springai.dtos.PredictionRequestDto;
import edu.rutmiit.demo.springai.dtos.PredictionResponseDto;
import edu.rutmiit.demo.springai.services.PredictionService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class CatBoostPredictionServiceImpl implements PredictionService {

    private static final Logger logger = LoggerFactory.getLogger(CatBoostPredictionServiceImpl.class);
    private CatBoostModel model;
    private final String modelPath = "/catboost.cbm";

    @PostConstruct
    public void init() {
        try {
            model = CatBoostModel.loadModel(getClass().getResourceAsStream(modelPath));
        } catch (IOException e) {
            throw new RuntimeException("Could not load CatBoost model from " + modelPath, e);
        } catch (CatBoostError e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public PredictionResponseDto predict(PredictionRequestDto requestDto) {

        String[] catFeatures = new String[] {};

        float[] numFeatures = new float[] {
                (float) requestDto.getRankDiff(),
                (float) requestDto.getPtsDiff(),
                requestDto.getOddsDiff()
        };

        try {
            CatBoostPredictions prediction = model.predict(numFeatures, catFeatures);

            // Получаем raw prediction и преобразуем в вероятность
            double rawPrediction = prediction.get(0, 0);

            // Сигмоида для бинарной классификации
            double probability = 1.0 / (1.0 + Math.exp(-rawPrediction));

            logger.info("Raw: {}, Probability: {}", rawPrediction, probability);

            return new PredictionResponseDto(probability);

        } catch (Exception e) {
            throw new RuntimeException("Failed to get prediction", e);
        }
    }
}
