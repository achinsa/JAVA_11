public class empl {
    int emp_id;
    String emp_name;
    double emp_salary;

    public empl(int emp_id,String emp_name,double emp_salary){
        this.emp_id=emp_id;
        this.emp_name=emp_name;
        this.emp_salary=emp_salary;
    }
    public void display(){
        System.out.println("Emp_Id: "+emp_id);
        System.out.println("Emp_Name: "+emp_name);
        System.out.println("Emp_salary: "+emp_salary);


    }
}
