import java.util.*;

public class TaskClass {

    public static void main(String[] args) {
        System.out.println(ConvertBinaryArrayToInt(new ArrayList<>(Arrays.asList(0,1,1,0))));
    }

    public static int ConvertBinaryArrayToInt(List<Integer> binary) {
        String s = "";
        for(Integer i : binary){
            s = s + Integer.toString(i.intValue());
        }

        return Integer.parseInt(s, 2);
    }
}
