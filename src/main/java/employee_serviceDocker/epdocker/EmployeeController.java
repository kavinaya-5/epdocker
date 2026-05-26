package employee_serviceDocker.epdocker;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    @GetMapping("/employee")
    public String getEmployee()
    {
        return new Employee(2,"Nagarajan").toString();
    }
}

