public class DynamicController {
    private int state;

    public DynamicController(int seed) {
        this.state = seed;
    }

    public int flush(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 44) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        DynamicController obj = new DynamicController(44);
        System.out.println(obj.flush(44));
    }
}
