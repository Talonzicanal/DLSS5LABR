public class HybridHandler {
    private int state;

    public HybridHandler(int seed) {
        this.state = seed;
    }

    public int resolve(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 28) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        HybridHandler obj = new HybridHandler(28);
        System.out.println(obj.resolve(28));
    }
}
