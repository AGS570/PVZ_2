package logic.record;

import control.Level;

public class Record {

    private Level level;
    private int record;

    public Record(Level level, int record) {
        this.level = level;
        this.record = record;
    }

    // Indica si este récord es del nivel dado
    public boolean isLevel(Level level) {
        return this.level.equals(level);
    }

    // Sustituye el récord si la puntuación es mayor
    public void update(int score) {
        if (score > this.record) this.record = score;
    }

    public int getRecord() {
        return this.record;
    }

    // Formato con el que se guarda en el archivo
    @Override
    public String toString() {
        return level.toString() + ":" + record;
    }
}