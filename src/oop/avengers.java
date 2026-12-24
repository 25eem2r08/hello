package oop;

class avengers {
    void saveearth() {
        System.out.println("Saving earth");
    }

    void helppeople() {
        System.out.println("helping people");
    }

    public static void main(String[] args) {
        spiderman sp = new spiderman();
        sp.saveearth();
        sp.helppeople();
        sp.showdetails();
        sp.usepower();

            shangchi sh= new shangchi();
            sh.helppeople();
            sh.saveearth();
            sh.details();
    }
}

class spiderman extends avengers {
    String locations = "New york";
    String power = "web";

    void usepower() {
        System.out.println("spiderman uses " + power);
    }

    void showdetails() {
        System.out.println("spiderman details");
        System.out.println("spiderman location " + locations);
        System.out.println("spiderman details " + power);
    }
}

class shangchi extends avengers{
    String locations = "china";
    String power= "10 rings";

    void details(){
        System.out.println("shangchi location "+ locations);
        System.out.println("shangchi power is "+ power);
    }




}