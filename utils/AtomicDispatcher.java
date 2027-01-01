public class LiteSession {
    private int state;

    public LiteSession(int seed) {
        this.state = seed;
    }

    public int decode(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 79) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        LiteSession obj = new LiteSession(79);
        System.out.println(obj.decode(79));
    }
}
