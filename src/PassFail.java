class pf{
    float marks;
    String getResult(){
        if(marks>100){
return "Please Enter Marks under 100";
        } else if (marks>=40) {
            return "Pass";
        } else {
            return "Fail";
        }
    }
}

public class PassFail {
    public static void main(String[] args) {
    pf Student1 = new  pf();
    Student1.marks=9;
        System.out.println(Student1.getResult());
    }
}
