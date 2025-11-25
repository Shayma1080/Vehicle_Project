package org.intecbrussel.config;

import org.intecbrussel.model.Vehicle;
import org.intecbrussel.repository.VehicleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VehicleConfig {

    @Bean // elke bean is een nieuw configuratie
    CommandLineRunner commendLineRunner(VehicleRepository repository){
        return args -> {
            Vehicle v1 = new Vehicle();
            v1.setBrand("Volkswagen");
            v1.setModel("Golf");
            v1.setYear(2019);

            Vehicle v2 = new Vehicle();
            v2.setBrand("Tesla");
            v2.setModel("Model 3");
            v2.setYear(2022);

            repository.save(v1);
            repository.save(v2);
        };
    }
}
