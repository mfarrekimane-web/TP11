package ma.rest.spring.projections;
import ma.rest.spring.entities.Compte;
import ma.rest.spring.entities.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

@Projection(name="compteDetails", types=Compte.class)
public interface CompteProjection {
    Long getId();
    double getSolde();
    TypeCompte getType();
}
