package in.campusmitra.MySQL_Connection.controls;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controllers {

    @Autowired
    private student_Repository Student_repository;

    @PostMapping("/insert")
    public void insertData(){
        Student_repository.save(new student_Entity("Prakash"));
    }

    @GetMapping("/")
    public String home(){
        return "ok";
    }


    @GetMapping("/about")
    public String about(){
        return "hey! i'm About";
    }
}
