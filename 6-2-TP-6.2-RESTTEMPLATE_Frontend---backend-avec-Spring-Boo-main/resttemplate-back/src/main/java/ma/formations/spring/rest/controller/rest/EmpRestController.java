package ma.formations.spring.rest.controller.rest;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import ma.formations.spring.rest.domaine.EmpVo;
import ma.formations.spring.rest.service.IService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*", maxAge = 3600)
@AllArgsConstructor
public class EmpRestController {

    private IService service;

    @GetMapping("/rest/emp")
    public List<EmpVo> getAll() {
        return service.getEmployees();
    }

    @GetMapping("/rest/emp/id/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        EmpVo emp = service.getEmpById(id);
        if (emp == null)
            return ResponseEntity.ok("Employee doesn't exist");
        return ResponseEntity.ok(emp);
    }

    @PostMapping("/rest/emp")
    public ResponseEntity<?> create(@Valid @RequestBody EmpVo empVo) {
        service.save(empVo);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Employee created successfully");
    }

    @PutMapping("/rest/emp/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody EmpVo empVo) {
        if (service.getEmpById(id) == null)
            return ResponseEntity.ok("Employee doesn't exist");
        empVo.setId(id);
        service.save(empVo);
        return ResponseEntity.ok("Employee updated successfully");
    }

    @DeleteMapping("/rest/emp/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (service.getEmpById(id) == null)
            return ResponseEntity.ok("Employee doesn't exist");
        service.delete(id);
        return ResponseEntity.ok("Employee deleted successfully");
    }

    @DeleteMapping("/rest/emp")
    public ResponseEntity<?> deleteAll() {
        service.deleteAll();
        return ResponseEntity.ok("All employees deleted successfully");
    }
}
