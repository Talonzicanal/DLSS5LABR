public class CoreSession {
    private int state;

    public CoreSession(int seed) {
        this.state = seed;
    }

    public int decode(int count) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += (state + i * 20) % 997;
        }
        return result;
    }

    public static void main(String[] args) {
        CoreSession obj = new CoreSession(20);
        System.out.println(obj.decode(20));
    }
}
