public class HybridController {
    private int state;

    public HybridController(int seed) {
        this.state = seed;
    }

    public int load(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 80) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        HybridController obj = new HybridController(80);
        System.out.println(obj.load(80));
    }
}
