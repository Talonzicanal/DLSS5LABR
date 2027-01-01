public class HybridDispatcher {
    private int state;

    public HybridDispatcher(int seed) {
        this.state = seed;
    }

    public int flush(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 14) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        HybridDispatcher obj = new HybridDispatcher(14);
        System.out.println(obj.flush(14));
    }
}
