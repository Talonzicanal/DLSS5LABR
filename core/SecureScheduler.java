public class StreamLoader {
    private int state;

    public StreamLoader(int seed) {
        this.state = seed;
    }

    public int dispatch(int count) {
        int acc = 0;
        for (int i = 0; i < count; i++) {
            acc += (state + i * 81) % 997;
        }
        return acc;
    }

    public static void main(String[] args) {
        StreamLoader obj = new StreamLoader(81);
        System.out.println(obj.dispatch(81));
    }
}
