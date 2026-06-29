package Project.suri;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")
public class StudentResources {
   
    @Autowired
    StudentDAO dao;
    @PostMapping("/add")
    public String add(@RequestBody model st) {
    	//dao.createTable();
        dao.insertData(st);
        return "Student Added";
        
    }
    @GetMapping("/show")
    public List<model> getstd(){
    	return dao.show();
    }
    @GetMapping("/single/branch/{branch}")
    public List<model> getbranch(@PathVariable String branch){
    	return dao.stdnames(branch);
    }
    @GetMapping("/single/name/{name}")
    public List<model> getsingle(@PathVariable String name) {
        return dao.single(name);
    }
    @PutMapping("/update")
    public String updatest(@RequestBody model st) {
    	int rows=dao.update(st);
    	if(rows>0) {
    		return "students updated";
    	}
    	else {
    		return "not updated";
    	}
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
    	int rows=dao.Delete(id);
    	if(rows>0) {
    		return "deleted";
    	}
    	else {
    		return "not deleted";
    	}
    }
    @PutMapping("insert")
    public String Add_at(@RequestBody model st) {
    	dao.insert_at(st);
    	return "added_at_place";
    }
    }