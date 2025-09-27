package com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.controller;

import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.Entity.EmployeeEntity;
import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.Exception.ResourceNotFoundExp;
import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.dto.Employeedto;
import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.repositories.EmployeeRepositories;
import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RestController
@RequestMapping(path = "/Employee")


public class EmployeeController {
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    private final EmployeeService employeeService;

//    @GetMapping(path = "/getSecretMessage")
//    public  String getMySuperSecretmessage(){
//        return "secret message : @abcd@#456";
//    }

    @GetMapping(path = "/{employeeId}")
    public ResponseEntity<Employeedto> getEmployeeById(@PathVariable(name = "employeeId") long id) {
       Optional<Employeedto> employeedto = employeeService.getEmployeeById(id);
        if(employeedto == null) return ResponseEntity.notFound().build();
        return employeedto.map(Employeedto1 -> ResponseEntity.ok(Employeedto1))
                .orElseThrow(() -> new ResourceNotFoundExp("Element not found with id " + id));
    }


    @GetMapping
    public ResponseEntity<List<Employeedto>> getAllEmployees(
            @RequestParam(required = false, name = "input age") Integer age,
            @RequestParam(required = false) String sortby) {
           return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @PostMapping
    public ResponseEntity<Employeedto> createNextEmployee(@RequestBody @Valid Employeedto inputemployee){
        Employeedto savedEmployee = employeeService.createNextEmployee(inputemployee);
        return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
    }

    @PutMapping (path = "/{employeeId}")
    public ResponseEntity<Employeedto> updateEmployeebyId(@RequestBody @Valid Employeedto employeedto,
                                          @PathVariable Long employeeId){
        return ResponseEntity.ok(employeeService.updateEmployeebyId(employeeId,employeedto));
    }

    @DeleteMapping  (path = "/{employeeId}")
    public ResponseEntity<Boolean> deleteemployeebyId(@PathVariable long employeeid){
        boolean gotDeleted = employeeService.deleteemployeebyId(employeeid);
        if (gotDeleted ) return ResponseEntity.ok(true);
        return ResponseEntity.notFound().build();
    }

    @PatchMapping(path = "/{employeeId}")
    public ResponseEntity<Employeedto> updatePartialEmployeeById(@RequestBody Map<String,Object> updates,
                                                 @PathVariable long employeeid){
        Employeedto employeedto = employeeService.updatePartialEmployeeById(employeeid,updates);
        if (employeedto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(employeedto);
    }






}
