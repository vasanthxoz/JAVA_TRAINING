import java.util.function.Function;
public class CalculateQube{
    public static void main(String[] args) {
        Function<Integer,Integer> calculate  = number ->{
            int square = number * number * number;
            return square;
        };
        int result = calculate.apply(7);
        System.out.println("Qube: "+result);
    }
}
