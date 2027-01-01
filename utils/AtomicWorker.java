public class LocalRouter {
    private int state;

    public LocalRouter(int seed) {
        this.state = seed;
    }

    public int resolve(int count) {
        int result = 0;
        for (int i = 0; i < count; i++) {
            result += (state + i * 80) % 997;
        }
        return result;
    }

    public static void main(String[] args) {
        LocalRouter obj = new LocalRouter(80);
        System.out.println(obj.resolve(80));
    }
}
