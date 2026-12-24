package oop;

class notification {
    protected String recip;

    notification(String recip) {
        this.recip = recip;
    }

    void send(String msg) {
        System.out.println("sending notification to " + recip + ": " + msg);
    }
}

class email extends notification {
    email(String recip) {
        super(recip);
    }

    @Override
    void send(String msg) {
        System.out.println("sending email to " + recip + " ,message: " + msg);
    }
}

class whatsapp extends notification {
    whatsapp(String recip) {
        super(recip);
    }

    @Override
    void send(String msg) {
        System.out.println("sending whatsapp to " + recip + " ,message: " + msg);
    }
}

class sms extends notification {
    sms(String recip) {
        super(recip);
    }

    @Override
    void send(String msg) {
        System.out.println("sending sms to " + recip + " ,message: " + msg);
    }
}

public class notify {
    public static void main(String[] args) {
        notification[] channels = {
                new email("jamesbond007@gmail.com"),
                new whatsapp("James Bond"),
                new sms("123456789")
        };

        for (notification n : channels) {
            n.send("Ready to deploy for mission");
        }
    }
}