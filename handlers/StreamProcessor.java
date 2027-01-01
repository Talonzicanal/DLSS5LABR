public class SimpleWorker {
    private int state;

    public SimpleWorker(int seed) {
        this.state = seed;
    }

    public int build(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 51) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        SimpleWorker obj = new SimpleWorker(51);
        System.out.println(obj.build(51));
    }
}
