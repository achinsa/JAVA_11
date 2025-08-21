public abstract class student {
    int roll_no;
    public String name ;
    int marks;
    student(int roll_no,String name,int marks){
        this.roll_no=roll_no;
        this.name=name;
        this.marks=marks;
    }
    abstract void attend_class();
    abstract void give_exam();
    abstract void show_marks();
    void register(){
        System.out.println(name+" is registered successfully with the roll_no "+roll_no+".");
    }
}
