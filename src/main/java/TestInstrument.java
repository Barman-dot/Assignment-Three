/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLICK
 */

abstract class Instrument {
    abstract void play();
    abstract void tune();
}

class Glockenspiel extends Instrument {
    void play() {
        System.out.println("Playing Glockenspiel");
    }

    void tune() {
        System.out.println("Tuning Glockenspiel");
    }
}

class Violin extends Instrument {
    void play() {
        System.out.println("Playing Violin");
    }

    void tune() {
        System.out.println("Tuning Violin");
    }
}

public class TestInstrument {
    public static void main(String[] args) {
        Instrument g = new Glockenspiel();
        Instrument v = new Violin();

        g.tune();
        g.play();

        v.tune();
        v.play();
    }
}
