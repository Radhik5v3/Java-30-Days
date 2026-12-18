
import java.util.HashMap;

public class hashmapp {
    public static void main(String[] args) {
        HashMap<Integer,String>map=new HashMap<>();
        map.put(1, "radhik");
        map.put(2,"sravan");
        map.put(3, "charan");
        System.out.println(map);
        System.out.println( map.get(2));
       System.out.println( map.containsKey(3));
       System.out.println(map.getOrDefault(1," found"));
     map.clear();
     System.out.println(map);
    }
}
