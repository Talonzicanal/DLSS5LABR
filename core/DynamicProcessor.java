public class SecureProcessor {
    private int state;

    public SecureProcessor(int seed) {
        this.state = seed;
    }

    public int render(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 7) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        SecureProcessor obj = new SecureProcessor(7);
        System.out.println(obj.render(7));
    }
}
