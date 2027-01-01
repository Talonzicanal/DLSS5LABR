public class SmartParser {
    private int state;

    public SmartParser(int seed) {
        this.state = seed;
    }

    public int render(int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += (state + i * 27) % 997;
        }
        return total;
    }

    public static void main(String[] args) {
        SmartParser obj = new SmartParser(27);
        System.out.println(obj.render(27));
    }
}
