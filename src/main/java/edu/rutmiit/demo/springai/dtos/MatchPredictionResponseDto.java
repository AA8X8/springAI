package edu.rutmiit.demo.springai.dtos;

public class MatchPredictionResponseDto {
    private String player1;
    private String player2;
    private double probabilityPlayer1Wins; // в процентах (97.02)
    private double probabilityPlayer2Wins; // в процентах (2.98)
    private String predictedWinner;

    public MatchPredictionResponseDto(String player1, String player2, double probabilityPlayer1Wins) {
        this.player1 = player1;
        this.player2 = player2;

        // Преобразуем вероятность из [0,1] в проценты [0,100]
        this.probabilityPlayer1Wins = Math.round(probabilityPlayer1Wins * 10000.0) / 100.0; // 97.02
        this.probabilityPlayer2Wins = Math.round((1 - probabilityPlayer1Wins) * 10000.0) / 100.0; // 2.98
        this.predictedWinner = probabilityPlayer1Wins > 0.5 ? player1 : player2;
    }

    // Геттеры
    public String getPlayer1() { return player1; }
    public String getPlayer2() { return player2; }
    public double getProbabilityPlayer1Wins() { return probabilityPlayer1Wins; }
    public double getProbabilityPlayer2Wins() { return probabilityPlayer2Wins; }
    public String getPredictedWinner() { return predictedWinner; }
}