
import java.util.HashSet;

public class hashhse {
    public static void main(String[] args) {
        HashSet<Integer>ha=new HashSet<>();
             ha.add(1);
             ha.add(2);
             ha.add(4);
             System.out.println(ha);
            ha.remove(2);
             System.out.println(ha);
             System.out.println(ha.contains(2));
    }
}
