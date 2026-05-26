package employee_serviceDocker.epdocker;


import org.springframework.stereotype.Component;

//@Component
public class Employee {

    public Employee(int id,String name) {
        this.name = name;
        this.id = id;
    }

    private String name;
    private int id;

    public String toString()
    {
        return "Id is:"+id +"\n"+
                "Name is:"+name;
    }


}
