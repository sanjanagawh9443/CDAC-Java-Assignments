
package JavaAssignment;

import java.lang.reflect.*;
import java.util.*;

// Renamed classes to avoid "Duplicate Class" conflicts
class ShapeRectangle {
    void area(int l, int b) {}
}

class UserStudent {
    void info(String name, int age, String grade) {}
}

class PersonFriend {
    void details(String name, long phone) {}
}

class MyClass {
    // Methods with 4 parameters as requested
    void method5(int a, int b, int c, int d) {
        System.out.println("Invoking method5: All 4 parameters received.");
    }
    
    void method6(String s, double d, boolean b, float f) {
        System.out.println("Invoking method6: All 4 parameters received.");
    }
    
    void smallMethod(int x) {}
}

public class ReflectionDemo {

    public static void main(String[] args) {
        // List of classes to inspect
        Class[] classes = {ShapeRectangle.class, UserStudent.class, PersonFriend.class, MyClass.class};

        for (Class cls : classes) {
            System.out.println("\n--- Inspecting Class: " + cls.getSimpleName() + " ---");
            Method[] methods = cls.getDeclaredMethods();

            for (Method m : methods) {
                System.out.println("Method Name: " + m.getName());
                
                Parameter[] params = m.getParameters();
                System.out.println("Count of Parameters: " + params.length);

                for (Parameter p : params) {
                    System.out.println(" -> Param Name: " + p.getName() + " | Type: " + p.getType().getSimpleName());
                }

                // Logic: If parameters to a method >= 3, invoke it
                if (params.length >= 3) {
                    try {
                        System.out.println(">>> Count >= 3. Attempting to invoke " + m.getName() + "...");
                        
                        // Creating an instance of the class
                        Object obj = cls.getDeclaredConstructor().newInstance();
                        
                        // Creating dummy arguments based on parameter types
                        Object[] dummyArgs = new Object[params.length];
                        for(int i = 0; i < params.length; i++) {
                            Class<?> type = params[i].getType();
                            if(type == int.class) dummyArgs[i] = 0;
                            else if(type == double.class) dummyArgs[i] = 0.0;
                            else if(type == boolean.class) dummyArgs[i] = false;
                            else if(type == float.class) dummyArgs[i] = 0.0f;
                            else if(type == String.class) dummyArgs[i] = "DefaultValue";
                            else dummyArgs[i] = null;
                        }
                        
                        // Dynamic Invocation
                        m.invoke(obj, dummyArgs);
                        
                    } catch (Exception e) {
                        System.out.println("Could not invoke " + m.getName() + ": " + e.getMessage());
                    }
                }
                System.out.println("---------------------------");
            }
        }
    }
}
