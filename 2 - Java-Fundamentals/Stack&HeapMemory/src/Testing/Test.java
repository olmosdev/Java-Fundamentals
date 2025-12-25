package Testing;

public class Test {

    public static void main(String[] args) {
        /*
            Stack memory is used to store local variables and functions calls. Variables stored in this type of memory have a short lifetime.
            For example, "g" is stored on stack memory due to it is a local variable and only contains a memory reference of the Greeting() object.
            Heap memory is used to store Java objects, including their attributes. Objects stored in this type of memory have a long lifetime.
            For example: "new Greeting" is stored on heap memory due to it is an object created by the user and it is being created with the "new" keyword.
        */
        Greeting g = new Greeting("Alma Marcela Gozo");
        g.Greet();
        /*
            Calling the Grabage collector. If it is free, we are indicating that it has to free all Java objects that are not being used in the program.
            (All Java Objects that are not bound by any memory reference within any variable).
            Call the Garbage Collector is not guarantee to work. This is because that process requires a large amount of resources.
        */
        System.gc();
        
        // How to know if any variable was pointing to an object that no longer contains a reference of some Java object? 
        g = null; // Now, this variable is candidate for removal G from the heap memory by the Garbage Collector.
    }
}
