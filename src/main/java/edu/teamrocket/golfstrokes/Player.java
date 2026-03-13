package edu.teamrocket.golfstrokes;

public class Player {

    private String initials;
    private Byte handicap;
    private Short score;
    private Short points;

    public Player(String initials, Byte handicap) {
        this.initials = initials;
        this.handicap = handicap;
        this.score = 0;
        this.points = 0;
    }

    public String getInitials() {
        return initials;
    }

    public Byte getHandicap() {
        return handicap;
    }

    @Override
    public String toString() {
        return "Player " +
                initials +
                "has " +
                handicap;
    }
}
