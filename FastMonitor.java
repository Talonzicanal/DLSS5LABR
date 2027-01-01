public class HybridFactory {
    private int state;

    public HybridFactory(int seed) {
        this.state = seed;
    }

    public int collect(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 20) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        HybridFactory obj = new HybridFactory(20);
        System.out.println(obj.collect(20));
    }
}
