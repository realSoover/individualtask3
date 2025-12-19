public class InvalidDate extends Exception {
    String desc;
    public InvalidDate(String desc) {
        this.desc=desc;
    }
    static int[] m = {31,28,31,30,31,30,31,31,30,31,30,31};
}
