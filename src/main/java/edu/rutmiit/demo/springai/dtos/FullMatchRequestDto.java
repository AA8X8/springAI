package edu.rutmiit.demo.springai.dtos;

public class FullMatchRequestDto {
    private String player1;
    private String player2;
    private int rank1;
    private int rank2;
    private int pts1;
    private int pts2;
    private float odd1;
    private float odd2;

    // Геттеры и сеттеры
    public String getPlayer1() { return player1; }
    public void setPlayer1(String player1) { this.player1 = player1; }

    public String getPlayer2() { return player2; }
    public void setPlayer2(String player2) { this.player2 = player2; }

    public int getRank1() { return rank1; }
    public void setRank1(int rank1) { this.rank1 = rank1; }

    public int getRank2() { return rank2; }
    public void setRank2(int rank2) { this.rank2 = rank2; }

    public int getPts1() { return pts1; }
    public void setPts1(int pts1) { this.pts1 = pts1; }

    public int getPts2() { return pts2; }
    public void setPts2(int pts2) { this.pts2 = pts2; }

    public float getOdd1() { return odd1; }
    public void setOdd1(float odd1) { this.odd1 = odd1; }

    public float getOdd2() { return odd2; }
    public void setOdd2(float odd2) { this.odd2 = odd2; }
}
