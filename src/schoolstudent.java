public class schoolstudent extends student {
    schoolstudent(int roll_no ,String name,int marks){
        super(roll_no,name,marks);
    }
    public void attend_class(){
        System.out.println(name+" is present in the class today.");
    }
    public void give_exam(){
        System.out.println(name+" is giving test on pen and paper.");
    }
    public void show_marks(){
        System.out.println(name+" scored "+marks+" marks in the last exam." );
    }
}