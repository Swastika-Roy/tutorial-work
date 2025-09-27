package com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.service;

import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.Entity.EmployeeEntity;
import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.Exception.ResourceNotFoundExp;
import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.dto.Employeedto;
import com.codingshuttle.springbootWebtutoriale.springbootwebTutorial.repositories.EmployeeRepositories;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepositories employeeRepositories;

    private final ModelMapper modelMapper;

    public EmployeeService(EmployeeRepositories employeeRepositories, ModelMapper modelMapper) {
        this.employeeRepositories = employeeRepositories;
        this.modelMapper = modelMapper;
    }

    public Optional<Employeedto> getEmployeeById(long id) {
        return employeeRepositories.findById(id).map(EmployeeEntity -> modelMapper.
                map(EmployeeEntity, Employeedto.class));
    }

    public List<Employeedto> getAllEmployees() {
        List<EmployeeEntity> employeeEntities = employeeRepositories.findAll();
        return employeeEntities
                .stream()
                .map(employeeEntity -> modelMapper.map(employeeEntity, Employeedto.class))
                .collect(Collectors.toList());
    }

    public Employeedto createNextEmployee(Employeedto inputemployee) {
        EmployeeEntity tosaveEmployeeentity = modelMapper.map(inputemployee,EmployeeEntity.class);
        EmployeeEntity savedemployeeEntity = employeeRepositories.save(tosaveEmployeeentity);
        return modelMapper.map(savedemployeeEntity,Employeedto.class);
    }

    public Employeedto updateEmployeebyId(Long employeeId, Employeedto employeedto) {
        isExistsByEmployeeId(employeeId);
        EmployeeEntity employeeEntity = modelMapper.map(employeedto,EmployeeEntity.class);
        employeeEntity.setId(employeeId);
        EmployeeEntity savedEmployeeEntity = employeeRepositories.save(employeeEntity);
        return modelMapper.map(savedEmployeeEntity,Employeedto.class);
    }

    public void isExistsByEmployeeId(long employeeId){
        boolean exists = employeeRepositories.existsById(employeeId);
        if(! exists) throw new ResourceNotFoundExp("Element not found with id " + employeeId);
    }

    public boolean deleteemployeebyId(long employeeId) {
        isExistsByEmployeeId(employeeId);
        employeeRepositories.deleteById(employeeId);
        return true;
    }

    public Employeedto updatePartialEmployeeById(long employeeId, Map<String, Object> updates) {
        isExistsByEmployeeId(employeeId);
        EmployeeEntity employeeEntity = employeeRepositories.findById(employeeId).get();
        updates.forEach((field,value) ->{
            Field fieldToBeUpdated = ReflectionUtils.findRequiredField(EmployeeEntity.class, field);
            fieldToBeUpdated.setAccessible(true);
            ReflectionUtils.setField(fieldToBeUpdated, employeeEntity, value);
        });
        return modelMapper.map(employeeRepositories.save(employeeEntity),Employeedto.class);
        }
    }


