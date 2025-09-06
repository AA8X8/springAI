package edu.rutmiit.demo.springai.controllers;

import edu.rutmiit.demo.springai.dtos.FullMatchRequestDto;
import edu.rutmiit.demo.springai.dtos.MatchPredictionResponseDto;
import edu.rutmiit.demo.springai.dtos.PredictionRequestDto;
import edu.rutmiit.demo.springai.services.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PredictionController {

    private final PredictionService predictionService;

    @Autowired
    public PredictionController(PredictionService predictionService) {
        this.predictionService = predictionService;
    }

    @PostMapping("/predict")
    public MatchPredictionResponseDto getPrediction(@RequestBody FullMatchRequestDto fullRequest) {

        // Преобразуем полные данные в ML-признаки
        PredictionRequestDto mlRequest = new PredictionRequestDto();
        mlRequest.setRankDiff(fullRequest.getRank2() - fullRequest.getRank1());    // ← исправлено!
        mlRequest.setPtsDiff(fullRequest.getPts1() - fullRequest.getPts2());       // ← исправлено!
        mlRequest.setOddsDiff(fullRequest.getOdd2() - fullRequest.getOdd1());      // ← исправлено!

        // Получаем вероятность от ML (используем getPredictedValue())
        double probability = predictionService.predict(mlRequest).getPredictedValue();

        // Возвращаем понятный ответ с именами
        return new MatchPredictionResponseDto(
                fullRequest.getPlayer1(),
                fullRequest.getPlayer2(),
                probability
        );
    }
}
