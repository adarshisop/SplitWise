import java.util.Map;
import java.util.List;
public interface Split{

    //total amount to be split 
    //participants in the list 
    // return a map where key is the user and the value is the amount the owe 
Map<User,Double> calculateSplit(double amount , 
List<User> participants , Map<String , Object> splitDetails);
    
}
