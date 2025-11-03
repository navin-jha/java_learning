package interFace_01;

interface bicycle {
    void applyBrack(int decrement);
    void speedUP(int increment);
}

interface byHoran {
    void carHoran();
    void cycleHoran();
}

class AvonCycle implements bicycle, byHoran {
    void blowHoran() {
        System.out.println("horen link.. peep ");
    }

    public void applyBrack(int decrement) {
        System.out.println("the brack is stop!" + decrement);
    }

    public void speedUP(int increment) {
        System.out.println("the increment of the speed!" + increment);
    }

    public void carHoran() {
        System.out.println("the car horan like.. popo");
    }

    public void cycleHoran() {
        System.out.println("the cycle horan like.. tring tring");
    }
}

class InterfaceDemo {
    public static void main(String[] args) {
        bicycle t1 = new AvonCycle();
        t1.applyBrack(23);
        t1.speedUP(223);
        byHoran t2= new AvonCycle();
        t2.carHoran();
        t2.cycleHoran();
    }
}
