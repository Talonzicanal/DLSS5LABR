public class RemoteResolver {
    private int state;

    public RemoteResolver(int seed) {
        this.state = seed;
    }

    public int flush(int count) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += (state + i * 77) % 997;
        }
        return result;
    }

    public static void main(String[] args) {
        RemoteResolver obj = new RemoteResolver(77);
        System.out.println(obj.flush(77));
    }
}
