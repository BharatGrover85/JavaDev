public class Try {
    public static void main(String[] args) {

        // First Student Object
        Student s = new Student();
        s.name ="Bharat Grover";
        s.rollNumber = 1;
        s.age = 23;
        s.marks= 89;

        System.out.println("----------------------------");
        System.out.println("Student Name: "+s.name);
        System.out.println("Student Roll No.: "+s.rollNumber);
        System.out.println("Student Age: "+s.age);
        System.out.println("Student Marks: "+s.marks);
        System.out.println("----------------------------");

        // Second Student Object
        Student s2 = new Student();

        s2.name = "Khushal Grover";
        s2.age =21;
        s2.rollNumber =2;
        s2.marks =73;
        System.out.println("Student Name: "+s2.name);
        System.out.println("Student Roll No.: "+s2.rollNumber);
        System.out.println("Student Age: "+s2.age);
        System.out.println("Student Marks: "+s2.marks);
        System.out.println("----------------------------");


        // Third Student Object
        Student s3 = new Student();

        s3.name = "Fateh Grover";
        s3.age =35;
        s3.rollNumber =3;
        s3.marks =79;
        System.out.println("Student Name: "+s3.name);
        System.out.println("Student Roll No.: "+s3.rollNumber);
        System.out.println("Student Age: "+s3.age);
        System.out.println("Student Marks: "+s3.marks);
        System.out.println("----------------------------");


        // Car Class objects

        //1st Car
        Car Nano = new Car();
        Nano.brand="Tata";
        Nano.model="AY/24-25";
        Nano.color="Yellow";
        Nano.price = 298670;
        System.out.println(Nano.brand);
        System.out.println(Nano.model);
        System.out.println(Nano.color);
        System.out.println(Nano.price);

        //2nd Car
        Car i20 = new Car();
        i20.brand="Hyundai";
        i20.model="AY/11-12";
        i20.color="White";
        i20.price = 288419;
        System.out.println(i20.brand);
        System.out.println(i20.model);
        System.out.println(i20.color);
        System.out.println(i20.price);


        // Third Student Object
        Student s4 = new Student();


        System.out.println("----------------------------");
        s4.name = "Bharat Grover's Farm House";
        s4.age =23;
        s4.rollNumber =1;
        s4.marks =85;

        s4.displayDetails();
        System.out.println("----------------------------");


    }

}
