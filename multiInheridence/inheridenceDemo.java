package multiInheridence;
interface phone {
    void call();

    void message();
}

interface smartPhone {
    void callandWhatapp();

    void playMedia();
}

interface maywifi {
    String[] getNetwork();

    void getToNetwork(String network);

}

class ipad extends laptop implements phone, maywifi, smartPhone {
    public String[] getNetwork() {
        System.out.println("gating the network");
        String[] newworkList = { "rahul", "mukesha5G", "ramesh" };
        return newworkList;
    }

    public void getToNetwork(String network) {
        System.out.println("connectedn to" + network);
    }

    public void call() {
        System.out.println("this to call someone!");
    }

    public void message() {
        System.out.println("they can toking to some one on message!");
    }

    public void callandWhatapp() {
        System.out.println("they can do multiple think lick play whatappcall!");
    }

    public void playMedia() {
        System.out.println("they can do multiple think lick watch moves!");
    }
}

class laptop {
    void program() {
        System.out.println("they can by devlopment somthing!");
    }
}

public class inheridenceDemo {
    public static void main(String[] args) {
        ipad ms = new ipad();
        String[] ar = ms.getNetwork();
        for (String items : ar) {
            System.out.println(items);
        }
    }
}
