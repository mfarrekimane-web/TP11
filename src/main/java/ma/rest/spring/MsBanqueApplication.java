package ma.rest.spring;
import ma.rest.spring.entities.*;
import ma.rest.spring.repositories.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;

@SpringBootApplication
public class MsBanqueApplication {
    public static void main(String[] args) { SpringApplication.run(MsBanqueApplication.class,args); }
    @Bean CommandLineRunner initialiser(CompteRepository comptes, ClientRepository clients) {
        return args -> {
            Client amal=clients.save(new Client("Amal", "amal@example.test"));
            Client ali=clients.save(new Client("Ali", "ali@example.test"));
            comptes.save(new Compte(4500, LocalDate.of(2026,12,1), TypeCompte.EPARGNE, amal));
            comptes.save(new Compte(2500, LocalDate.of(2026,12,2), TypeCompte.COURANT, amal));
            comptes.save(new Compte(7200, LocalDate.of(2026,12,3), TypeCompte.EPARGNE, ali));
        };
    }
}
