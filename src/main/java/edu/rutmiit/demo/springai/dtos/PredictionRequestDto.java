package edu.rutmiit.demo.springai.dtos;

public class PredictionRequestDto {
    private int rankDiff;    // ← исправлено на camelCase!
    private int ptsDiff;     // ← исправлено!
    private float oddsDiff;  // ← исправлено!

    // Правильные геттеры и сеттеры
    public int getRankDiff() { return rankDiff; }
    public void setRankDiff(int rankDiff) { this.rankDiff = rankDiff; }

    public int getPtsDiff() { return ptsDiff; }
    public void setPtsDiff(int ptsDiff) { this.ptsDiff = ptsDiff; }

    public float getOddsDiff() { return oddsDiff; }
    public void setOddsDiff(float oddsDiff) { this.oddsDiff = oddsDiff; }
}