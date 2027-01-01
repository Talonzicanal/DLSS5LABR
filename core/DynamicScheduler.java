public class LocalLoader {
    private int state;

    public LocalLoader(int seed) {
        this.state = seed;
    }

    public int load(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 56) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        LocalLoader obj = new LocalLoader(56);
        System.out.println(obj.load(56));
    }
}
