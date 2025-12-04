package ma.formations.spring.rest.service;

import lombok.AllArgsConstructor;
import ma.formations.spring.rest.dao.EmpRepository;
import ma.formations.spring.rest.domaine.EmpVo;
import ma.formations.spring.rest.service.modele.Emp;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class ServiceImpl implements IService {

    private EmpRepository empRepository;
    private ModelMapper modelMapper;

    @Override
    public List<EmpVo> getEmployees() {
        return empRepository.findAll()
                .stream().map(e -> modelMapper.map(e, EmpVo.class)).toList();
    }

    @Override
    public void save(EmpVo vo) {
        empRepository.save(modelMapper.map(vo, Emp.class));
    }

    @Override
    public EmpVo getEmpById(Long id) {
        return empRepository.findById(id)
                .map(emp -> modelMapper.map(emp, EmpVo.class))
                .orElse(null);
    }

    @Override
    public void delete(Long id) {
        empRepository.deleteById(id);
    }

    @Override
    public List<EmpVo> findBySalary(Double salary) {
        return empRepository.findBySalaire(salary)
                .stream().map(e -> modelMapper.map(e, EmpVo.class)).toList();
    }

    @Override
    public List<EmpVo> findEmployeesByName(String name) {
        return empRepository.findByFirstName(name)
                .stream().map(e -> modelMapper.map(e, EmpVo.class)).toList();
    }

    @Override
    public List<EmpVo> findByFonction(String fonction) {
        return empRepository.findByFonction(fonction)
                .stream().map(e -> modelMapper.map(e, EmpVo.class)).toList();
    }

    @Override
    public List<EmpVo> findBySalaryAndFonction(Double salary, String fonction) {
        return empRepository.findBySalaireAndFonction(salary, fonction)
                .stream().map(e -> modelMapper.map(e, EmpVo.class)).toList();
    }

    @Override
    public EmpVo getEmpHavaingMaxSalary() {
        return modelMapper.map(empRepository.getEmpHavaingMaxSalary(), EmpVo.class);
    }

    @Override
    public List<EmpVo> findAll(int pageId, int size) {
        Page<Emp> page = empRepository.findAll(
                PageRequest.of(pageId, size, Sort.by("salaire"))
        );
        return page.getContent()
                .stream().map(e -> modelMapper.map(e, EmpVo.class)).toList();
    }

    @Override
    public List<EmpVo> sortBy(String... fieldNames) {
        return empRepository.findAll(Sort.by(fieldNames))
                .stream().map(e -> modelMapper.map(e, EmpVo.class)).toList();
    }

    @Override
    public void deleteAll() {
        empRepository.deleteAll();
    }
}
