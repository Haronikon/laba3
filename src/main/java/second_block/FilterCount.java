package second_block;

public class FilterCount implements Filter {
    private int count;

    public FilterCount(int count){
        if(count<=0){
            throw new IllegalArgumentException("count is zero or negative");
        }
        this.count = count;
    }
    @Override
    public boolean apply(String str){
        return str.length()<=count;
    }
}
