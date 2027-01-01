public class LiteMonitor {
    private int state;

    public LiteMonitor(int seed) {
        this.state = seed;
    }

    public int parse(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 69) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        LiteMonitor obj = new LiteMonitor(69);
        System.out.println(obj.parse(69));
    }
}
