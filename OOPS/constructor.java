
// public class constructor{
//     private String name;
//     private int age;
//     public constructor(){
//         System.out.println("this is a constructor");
//     }
//     public void setValue(String name, int age){

//             this.name = name;
//             this.age = age;
//             name = "rohan";
//             System.out.println("the name is:"+name);
//             System.out.println("the age is:"+age);
//     }
//     public static void main(String[] args) {
//         //object creation
//         constructor obj = new constructor();
//         obj.setValue("mohan", 25);
//         System.out.println("the name is:"+obj.name);
//         System.out.println("the age is:"+obj.age);
//     }
// }

class constructor{
    String name;
    int age;
     constructor(String name,int age){
        this.name= name;
        this.age= age;
    }
     constructor(constructor v1 ){

        this.name= v1.name;
        this.age= v1.age;
        System.out.println(name);
        System.out.println(age);
    }
    void getVal(){
        System.out.println("name is:"+name+" "+"and age:"+ age);
    }

    public static void main(String[] input){
        constructor obj= new constructor("navin", 32);
        constructor obj1= new constructor(obj);
        obj1.name="mohan";
        System.out.println((obj1.name));
        obj.getVal();
    }
    
}