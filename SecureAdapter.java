public class LiteWorker {
    private int state;

    public LiteWorker(int seed) {
        this.state = seed;
    }

    public int fetch(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 72) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        LiteWorker obj = new LiteWorker(72);
        System.out.println(obj.fetch(72));
    }
}
