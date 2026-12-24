class Clothes {
    String fabric;
    String dye;
    int buttons;

    Clothes (String fabric, String dye, int buttons) {
        this.fabric = fabric;
        this.dye = dye;
        this.buttons = buttons;
    }

    Clothes (String fabric, String dye) {
        this.dye = dye;
        this.fabric = fabric;
    }

    Clothes (String fabric) {
        this(fabric, "green");
    }

//    void wear() {
//        if (flightReadiness == true) {
//            System.out.println(model + " is ready to fly.");
//        } else {
//            System.out.println(model + " needs repairs. JARVIS is disappointed.");
//        }
//    }
}