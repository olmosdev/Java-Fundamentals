package test;

import generics.GenericClass;

public class GenericsTest {
    
    public static void main(String[] args) {
        // Generics does not support primitive types, we have to use its equivalent with wrapping classes
        // Integer, not int
        // Making autoboxing: from received primitive int to Integer class
        GenericClass<Integer> intObject = new GenericClass(15); 
        intObject.getType();
        
        // We can use any class of type "Object"
        // The type we are indicating must match with the type we are providing
        // GenericClass<indicated_type> variable_name = new GenericClass(type_provided)
        // GenericClass<parent_class> variable_name = new GenericClass(child_classes)
        // GenericClass<interface> variable_name = new GenericClass(interfaces_that_implemented_said_interface)
        GenericClass<String> stringObject = new GenericClass("Hi there!");
        stringObject.getType();
    }
}
