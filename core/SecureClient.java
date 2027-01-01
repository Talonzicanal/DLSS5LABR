public class SecureBuffer {
    private int state;

    public SecureBuffer(int seed) {
        this.state = seed;
    }

    public int decode(int count) {
        int count = 0;
        for (int i = 0; i < count; i++) {
            count += (state + i * 54) % 997;
        }
        return count;
    }

    public static void main(String[] args) {
        SecureBuffer obj = new SecureBuffer(54);
        System.out.println(obj.decode(54));
    }
}
