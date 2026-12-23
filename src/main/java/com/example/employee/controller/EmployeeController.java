package com.example.employee.controller;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeRepository repository;
    public EmployeeController(EmployeeRepository repository) { this.repository = repository; }

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@RequestBody Employee request) { return repository.save(request); }
    @GetMapping public List<Employee> findAll() { return repository.findAll(); }
    @GetMapping("/{id}")
    public Employee findById(@PathVariable Long id) { return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + id)); }
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee request) {
        Employee current = findById(id);
        current.setName(request.getName());
        current.setEmail(request.getEmail());
        current.setJobTitle(request.getJobTitle());
        return repository.save(current);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found: " + id); repository.deleteById(id); }
}
