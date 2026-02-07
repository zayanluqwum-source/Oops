class Employee{
    int emp;
    String name;
    float sal;
    Employee(){
        System.out.println("***********************");
        emp=101;
        name="Susan Micheals";
        sal=5000f;        
    }
    void displayDetails(){
        System.out.println(emp+" | "+name+" | "+sal);
    }
}
//main class
class Main{
    public static void main(String[] args) {
        Employee emp1 =new Employee();
        Employee emp2 =new Employee();
        Employee emp3 =new Employee();
        Employee emp4 =new Employee();
        //execute the classes object
        emp1.displayDetails();
        emp2.displayDetails();
        emp3.displayDetails();
        emp4.displayDetails();
    }
}