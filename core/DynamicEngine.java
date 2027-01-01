public class RemoteService {
    private int state;

    public RemoteService(int seed) {
        this.state = seed;
    }

    public int decode(int count) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += (state + i * 6) % 997;
        }
        return result;
    }

    public static void main(String[] args) {
        RemoteService obj = new RemoteService(6);
        System.out.println(obj.decode(6));
    }
}
