
class Person{
private String pname;
private String mob;

//Default parameter
public Person() {

}
// Parameterized
public Person (String pname,String mob) {
this.pname=pname;
this.mob=mob;
}
//Setter
public void setPname(String pname) {
this.pname=pname;
}
public void setMob(String mob) {
this.mob=mob;
}
@Override
public String toString() {
return "Name:"+pname+",mobile:"+mob;
}
}

public class TestPerson {
public static void main(String[] args) {
Person p1=new Person("Sanjay","44444444");
System.out.println(p1);

Person p2=new Person("Gauri","55555");
System.out.println(p2);

Person p3=new Person();
p3.setPname("Ashu");
p3.setMob("44444");
System.out.println(p3);

}
}

