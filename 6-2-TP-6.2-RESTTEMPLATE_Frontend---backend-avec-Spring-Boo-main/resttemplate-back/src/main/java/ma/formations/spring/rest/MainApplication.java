package ma.formations.spring.rest;

import ma.formations.spring.rest.domaine.EmpVo;
import ma.formations.spring.rest.service.IService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MainApplication {

    public static void main(String[] args) {
        SpringApplication.run(MainApplication.class, args);
        System.out.println("APPLICATION BACKEND DEMARREE");
    }

    @Bean
    public CommandLineRunner init(IService service) {
        return args -> {
            service.deleteAll();

            service.save(EmpVo.builder().firstName("ALAMI").salaire(10000D).fonction("INGENIEUR").build());
            service.save(EmpVo.builder().firstName("AMRANI").salaire(200000D).fonction("DIRECTEUR").build());
            service.save(EmpVo.builder().firstName("JAMALI").salaire(3000D).fonction("TECHNICIEN").build());
            service.save(EmpVo.builder().firstName("KAOUTAR").salaire(20000D).fonction("INGENIEUR").build());
        };
    }
}
