import java.util.Scanner;

public class  EmpFilterSystem {
    public class  employee
    {
        Scanner sc=new Scanner(System.in);
        int id;
        String name;
        String dept;
        int salary;
        employee(int id,String name,String dept,int salary)
        {
           this.id=id;
           this.name=name;
           this.dept=dept;
           this.salary=salary;
        }
        class demo{
            public  void main(String[] args) {
                employee[] emplist=new employee[5];
                emplist[0]=new employee(101,"a","cse",60000);
                emplist[1]=new employee(102,"b","cse",70000);

            }
        }
    }
}
