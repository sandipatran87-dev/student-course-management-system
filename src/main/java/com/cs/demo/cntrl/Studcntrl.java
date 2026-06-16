package com.cs.demo.cntrl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import com.cs.demo.modul.SStud;
import com.cs.demo.repo.Studrepo;

import jakarta.validation.Valid;

@RestController  
public class Studcntrl {
	
	

	  @GetMapping("/cstud")
	    public Map<String, List<SStud>> rpb() {
	        List<SStud> list = repo.findAll();
	        Map<String, List<SStud>> response = new HashMap<>();
	        response.put("students", list);
	        return response;
	    }

	
	     @GetMapping("/Mx")
	     public Map<String, Object> getMax() {
	         long total = repo.count();   // ✅ correct
	         Map<String, Object> result = new HashMap<>();
	         result.put("Max", total);
	         return result;
	     }
	  
	     
	     @GetMapping("/count")
	     public Map<String,Object> count() {

	    	 
	         Map<String,Object> map =
	                 new HashMap<>();

	         map.put("totalStudents",
	                 repo.getTotalStud());

	         return map;
	     }
	     
	     
	     @GetMapping("/cnt")
	 	public Map<String, Object> getSummary() {
	 	    Long total = repo.getTotalStud();
	 	    Map<String, Object> result = new HashMap<>();
	 	    result.put("total", total);
	 	    return result;
	 	}
	     
	
	@Autowired
	private Studrepo repo;
    @GetMapping("/SStud")
    public List<SStud> pb(){
    	List<SStud> lst=repo.findAll();
    	return lst;
    }
    
  
    
    @GetMapping("/StudByid/{id}")
    public Optional<SStud> pbid(@PathVariable("id") int id) {
        return repo.findById(id);
    }
    
    
    @PostMapping("/save") 
	public SStud saveps( @Valid @RequestBody SStud p) {
		return repo.save(p);
	}
    
    //update 
    @PutMapping("/updt") 
	public SStud updtps(@RequestBody SStud p) {
		return repo.save(p);
	}
    
    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable("id") int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Student deleted successfully";
        } else {
            return "Student not found";
        }
    }

}

