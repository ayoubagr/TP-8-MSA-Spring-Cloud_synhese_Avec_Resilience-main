package ma.formations.spring.rest.controller;

import ma.formations.spring.rest.domaine.EmpVo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Controller
public class EmpController {

    private final RestTemplate restTemplate;

    @Value("${server.rest.url}")
    private String url;

    public EmpController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @RequestMapping("/")
    public String welcome(Model m) {
        return "index";
    }

    @RequestMapping("/empform")
    public String showForm(Model m) {
        m.addAttribute("empVo", new EmpVo());
        return "empform";
    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(@ModelAttribute("empVo") EmpVo emp) {
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<EmpVo> entity = new HttpEntity<>(emp, headers);

        restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

        return "redirect:/viewemp";
    }

    @RequestMapping("/viewemp")
    public String viewEmployees(Model m) {

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<EmpVo[]> response =
                restTemplate.exchange(url, HttpMethod.GET, entity, EmpVo[].class);

        EmpVo[] list = response.getBody();

        m.addAttribute("list", Arrays.asList(list));

        return "viewemp";
    }

    @RequestMapping("/editemp/{id}")
    public String edit(@PathVariable Long id, Model m) {

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<EmpVo> response =
                restTemplate.exchange(url + "/id/" + id, HttpMethod.GET, entity, EmpVo.class);

        m.addAttribute("empVo", response.getBody());

        return "empeditform";
    }

    @RequestMapping(value = "/editsave", method = RequestMethod.POST)
    public String editsave(@ModelAttribute("empVo") EmpVo emp) {

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(List.of(MediaType.APPLICATION_JSON));
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<EmpVo> entity = new HttpEntity<>(emp, headers);

        restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

        return "redirect:/viewemp";
    }

    @RequestMapping("/deleteemp/{id}")
    public String delete(@PathVariable Long id) {

        restTemplate.exchange(url + "/" + id, HttpMethod.DELETE, null, String.class);

        return "redirect:/viewemp";
    }

}
