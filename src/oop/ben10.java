package oop;

interface transform {
    void transform(String transform);
}

interface scan {
    void scan();
}

interface ultimate {
    void ultimate();
}

class ominitrix implements transform, scan, ultimate {
    public void transform(String transform) {
        System.out.println("Transforming into " + transform);
    }

    @Override
    public void scan() {
        System.out.println("Scanning an alien...");
    }

    @Override
    public void ultimate() {
        System.out.println("Converting into ultimate form..");
    }
}

public class ben10 {
    public static void main(String[] args) {
        System.out.println("Ominitrix is charged...");
        ominitrix om = new ominitrix();
        scan s= om;
        om.scan();
        om.transform("Brain Storm");
        ultimate u= om;
        om.ultimate();
    }
}

