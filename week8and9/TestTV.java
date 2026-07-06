package week8and9;

public class TestTV {
    public static void main(String[] args) {

        TV tv1 = new TV();

        tv1.turnOn();
        tv1.setChannel(30);
        tv1.setVolume(3);

        System.out.println("TV Channel: " + tv1.channel);
        System.out.println("TV Volume: " + tv1.volumeLevel);
    }
}