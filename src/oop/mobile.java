package oop;

interface Phone {
    void call(String number);
}

interface Camera {
    void takePicture();
}

interface MusicPlayer {
    void playMusic(String song);
}

class Smartphone implements Phone, Camera, MusicPlayer {
    public void call(String number) {
        System.out.println("Calling " + number);
    }

    public void takePicture() {
        System.out.println("Photo Clicked...");
    }

    public void playMusic(String song) {
        System.out.println("Playing " + song);
    }
}

public class mobile {
    public static void main(String[] args) {
        Smartphone sm = new Smartphone();
        Camera cam = sm;
        cam.takePicture();
        sm.call("007");
        sm.playMusic("No time to die");
    }
}
