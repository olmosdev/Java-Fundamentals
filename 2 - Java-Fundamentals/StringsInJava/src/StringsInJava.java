import java.text.MessageFormat;

public class StringsInJava {
    public static void main(String args[]){
        /*
            About strings:
            String is not a primitive type.
            It needs a special treatment.
            We have String context.
            It's not necessary create an instance with the keyword "new".
            We cannot to use "==" to  make comparations. Instead of that, we have ".equals()".
        */
        
        String message = "Hi there!";
        System.out.println("message = " + message);
        var secondMessage = "Bye";
        System.out.println("secondMessage = " + secondMessage);
        System.out.println("secondMessage (type) = " + ((Object)secondMessage).getClass().getSimpleName());
        System.out.println(message.equals(secondMessage));
        
        String person = "Diego Olmos";
        String greeting = "Hi there! I'm";
        StringBuilder completeSentence = new StringBuilder();
        completeSentence.append(greeting).append(" ").append(person);
        System.out.println("completeSentence = " + completeSentence);
        System.out.println("completeSentence = " + completeSentence.toString());
        
        float myNumber = (float)10.1256545;
        String myText = String.format("Hi there! My name is %s and my number is %.2f", person, myNumber);
        System.out.println(myText);
        String mySecondText = MessageFormat.format("{0} {1}", greeting, person);
        System.out.println("mySecondText = " + mySecondText);
    }
}
