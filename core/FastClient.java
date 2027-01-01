public class RemoteWorker {
    private int state;

    public RemoteWorker(int seed) {
        this.state = seed;
    }

    public int load(int count) {
        int value = 0;
        for (int i = 0; i < count; i++) {
            value += (state + i * 80) % 997;
        }
        return value;
    }

    public static void main(String[] args) {
        RemoteWorker obj = new RemoteWorker(80);
        System.out.println(obj.load(80));
    }
}
