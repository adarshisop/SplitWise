public class SplitFactory {

    public static Split createSplit(String type){
         
        switch (type) {
            case "PERCENTAGE" :
                return new PercentageSplit();

            case "EQUAL" :
                 return new EqualSplit();
        
            default:
                 throw new IllegalArgumentException("Unknow split type : " + type);
        }
    }
    
}
