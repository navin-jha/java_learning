// package practicSet_03;

abstract class pan {
    abstract void write();

    abstract void refill();
}

class fountainPen extends pan {
    void changeNib() {
        System.out.println("chageNib..");
    }

    void write() {
        System.out.println("write..");
    }

    void refill() {
        System.out.println("refill..");
    }
}

class monkey {
    void jump() {
        System.out.println("Jumping...");
    };

    void bite() {
        System.out.println("Biting...");
    };
}

interface basicAnimal {
    void eat();

    void sleep();
}

class human extends monkey implements basicAnimal {
    void Speek() {
        System.out.println("Speek!");
    }

    @Override
    public void eat() {
        System.out.println("Eating...");
    }

    @Override
    public void sleep() {
        System.out.println("sleeping...");
    }
}

interface TVremote {
    void TVrem();
}

interface SmartTvRemote extends TVremote {
    void TVrem();

    void SmartTvRe();
}

class TVSmart implements SmartTvRemote {
    public void TVSmar() {
        System.out.println("TVSmart");
    }

    public void TVrem() {
        System.out.println("TVRemote!");
    }

    public void SmartTvRe() {
        System.out.println("smartTVRemote!");
    }
}

abstract class telePhone {
    abstract void ring();

    abstract void lift();

    abstract void disConnect();
}

class smartTelephone extends telePhone {
    void ring() {
        System.out.println("ring");
    }

    void lift() {
        System.out.println("left");
    }

    void disConnect() {
        System.out.println("disConnect");
    }
}

public class allPractic {
    public static void main(String[] args) {
        // Q1 + Q2
        System.out.println("this is answer is first and second Question!");
        fountainPen pen = new fountainPen();
        pen.changeNib();

        // Q3
        System.out.println("this is answer is third Question!");
        human t3 = new human();
        t3.Speek();
        t3.sleep();
        // Q4
        System.out.println("this is answer is fourth Question!");
        smartTelephone phone = new smartTelephone();
        phone.disConnect();
        phone.ring();
        phone.lift();
        // Q6
        System.out.println("five Question!");
        TVSmart tv = new TVSmart();
        tv.SmartTvRe();
        tv.TVSmar();
        tv.TVrem();
    }
}
