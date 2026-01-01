class Wonder {
    void display() {
        System.out.println("Seven Wonders of the World");
    }
}
class TajMahal extends Wonder {
    void display() {
        System.out.println("Taj Mahal - Agra, India");
    }
}

class GreatWall extends Wonder {
    void display() {
        System.out.println("Great Wall of China - China");
    }
}

class Petra extends Wonder {
    void display() {
        System.out.println("Petra - Jordan");
    }
}

class Colosseum extends Wonder {
    void display() {
        System.out.println("Colosseum - Rome, Italy");
    }
}

class ChichenItza extends Wonder {
    void display() {
        System.out.println("Chichen Itza - Mexico");
    }
}

class MachuPicchu extends Wonder {
    void display() {
        System.out.println("Machu Picchu - Peru");
    }
}

class ChristRedeemer extends Wonder {
    void display() {
        System.out.println("Christ the Redeemer - Rio de Janeiro, Brazil");
    }
}
public class location {
    public static void main(String[] args) {

        Wonder[] wonders = {
            new TajMahal(),
            new GreatWall(),
            new Petra(),
            new Colosseum(),
            new ChichenItza(),
            new MachuPicchu(),
            new ChristRedeemer()
        };
        for (Wonder w : wonders) {
            w.display();
        }
    }
}
