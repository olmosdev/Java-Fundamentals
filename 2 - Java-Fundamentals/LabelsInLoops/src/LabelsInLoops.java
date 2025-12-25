
public class LabelsInLoops {
    
    public static void main(String args[]){
        // A label allows us to tell continue and break keywords to go to specific part of the code
        // GOTO Programming (Not recommended)
        
        firstPart:
        for (var x = 0; x < 3; x++){
            System.out.println("Agua");
            
            for (var y = 0; y < 5; y++){
                System.out.println("Pizza");
                if (y == 2) {
                    continue firstPart; // Going to the outermost loop using the label and the "continue" keyword
                }
            }
        }
        
        secondPart:
        for (var x = 0; x < 3; x++){
            System.out.println("Refresco");
            
            for (var y = 0; y < 5; y++){
                System.out.println("Pozole");
                if (y == 2) {
                    break secondPart; // Breaking all loops using a tag and the break keyword
                }
            }
        }
        
        
        
    }
}
