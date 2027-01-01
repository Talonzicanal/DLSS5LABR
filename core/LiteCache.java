public class SmartProvider {
    private int state;

    public SmartProvider(int seed) {
        this.state = seed;
    }

    public int decode(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 84) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        SmartProvider obj = new SmartProvider(84);
        System.out.println(obj.decode(84));
    }
}
