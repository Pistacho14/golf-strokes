package edu.teamrocket.golfstrokes;

public class Hole {

    private Byte number;
    private Byte par;

    public Hole(Byte number, Byte par) {
        this.number = number;
        this.par = par;
    }

    public Byte getNumber() {
        return number;
    }

    public void setNumber(Byte number) {
        this.number = number;
    }

    public Byte getPar() {
        return par;
    }

    public void setPar(Byte par) {
        this.par = par;
    }

    @Override
    public String toString() {
        return "Hole " + this.number + " (par " + this.par + ")";
    }
}
