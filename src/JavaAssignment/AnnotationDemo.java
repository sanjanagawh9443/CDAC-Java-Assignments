
package JavaAssignment;

import java.lang.annotation.*;
import java.lang.reflect.*;

// 1. Point: CustomAnnotation creation
@Retention(RetentionPolicy.RUNTIME) 
@Target(ElementType.METHOD)         
@interface CustomAnnotation {}

// Classes renamed to ensure no conflict with previous assignments
class AcademicInfo {
    void display() {}
}

class ContactPerson {
    void call() {}
}

// Renamed from MyClass to AnnotatedService to fix your error
class AnnotatedService {
    
    // 2. Point: Annotate method1 and method3
    @CustomAnnotation
    public void method1() {
        System.out.println(">>> Executing: method1 (Annotated)");
    }

    public void method2() {
        // This method has no annotation
    }

    @CustomAnnotation
    public void method3() {
        System.out.println(">>> Executing: method3 (Annotated)");
    }

    public void method4() {
        // This method has no annotation
    }
}

public class AnnotationDemo {
    public static void main(String[] args) {
        try {
            AnnotatedService obj = new AnnotatedService();
            Class<?> cls = obj.getClass();
            Method[] methods = cls.getDeclaredMethods();

            System.out.println("--- Annotation Execution & Scan ---\n");

            for (Method m : methods) {
                // 2. Point: Check and Invoke only annotated methods
                if (m.isAnnotationPresent(CustomAnnotation.class)) {
                    m.invoke(obj);
                } 
                else {
                    // 3. Point: Print names of methods that are NOT annotated
                    System.out.println("Not Annotated (Skipped): " + m.getName());
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
