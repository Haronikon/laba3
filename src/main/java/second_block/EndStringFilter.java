package second_block;

public class EndStringFilter implements Filter{
    private String pattern;

    public EndStringFilter(String pattern){
        if(pattern==null || pattern.equals("")){
            throw new IllegalArgumentException("pattern is null or empty");
        }
        this.pattern = pattern;
    }

    @Override
    public boolean apply(String str){
        return str.endsWith(pattern);
    }
}
