public class colstudent1 extends Student1{
    public int roll_no;

    public colstudent1(String address, int roll_no) {
        super(address);
        this.roll_no = roll_no;
    }
    public void show_roll()
    {
        System.out.println("Roll No is "+roll_no);
    }
}