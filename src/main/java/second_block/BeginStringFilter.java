package second_block;

public class BeginStringFilter implements Filter {
    private String pattern;

    public BeginStringFilter(String pattern) {
        if (pattern == null || pattern.equals("")) {
            throw new IllegalArgumentException("pattern is null or empty");
        }
        this.pattern = pattern;
    }

    @Override
    public boolean apply(String str) {
        if (str == null) {
            throw new IllegalArgumentException("str is null");
        }
        return str.startsWith(pattern);
    }

}