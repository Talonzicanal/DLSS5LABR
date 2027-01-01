public class SharedFactory {
    private int state;

    public SharedFactory(int seed) {
        this.state = seed;
    }

    public int dispatch(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 35) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        SharedFactory obj = new SharedFactory(35);
        System.out.println(obj.dispatch(35));
    }
}
