
package com.employee_directory.tp5.rest;

import com.employee_directory.tp5.entity.Employee;
import com.employee_directory.tp5.service.EmployeeService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private final EmployeeService employeeService;
    private final JsonMapper jsonMapper;

    // Injection de dépendances
    public EmployeeRestController(
            EmployeeService employeeService,
            JsonMapper jsonMapper) {

        this.employeeService = employeeService;
        this.jsonMapper = jsonMapper;
    }

    // GET : récupérer tous les employés
    @GetMapping("/employees")
    public List<Employee> findAll() {
        return employeeService.findAll();
    }

    // GET : récupérer un employé par son ID
    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId) {

        Employee employee = employeeService.findById(employeeId);

        if (employee == null) {
            throw new RuntimeException(
                    "Employee id not found - " + employeeId
            );
        }

        return employee;
    }

    // POST : ajouter un employé
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee theEmployee) {

        // Forcer id = 0 pour créer un nouvel employé
        theEmployee.setId(0);

        return employeeService.save(theEmployee);
    }

    // PUT : modifier un employé
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee) {

        return employeeService.save(theEmployee);
    }

    // DELETE : supprimer un employé
    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId) {

        Employee employee = employeeService.findById(employeeId);

        if (employee == null) {
            throw new RuntimeException(
                    "Employee id not found - " + employeeId
            );
        }

        employeeService.deleteById(employeeId);

        return "Deleted employee id - " + employeeId;
    }

    // PATCH : modifier partiellement un employé
    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(
            @PathVariable int employeeId,
            @RequestBody Map<String, Object> patchPayload) {

        // 1. Récupérer l'employé existant
        Employee tempEmployee = employeeService.findById(employeeId);

        if (tempEmployee == null) {
            throw new RuntimeException(
                    "Employee id not found - " + employeeId
            );
        }

        // 2. Empêcher la modification de l'identifiant
        if (patchPayload.containsKey("id")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Employee id cannot be modified."
            );
        }

        // 3. Fusionner les modifications partielles
        Employee patched = jsonMapper.updateValue(
                tempEmployee,
                patchPayload
        );

        // 4. Sauvegarder les modifications
        return employeeService.save(patched);
    }
}
