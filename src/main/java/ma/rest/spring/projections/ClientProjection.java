package ma.rest.spring.projections;
import ma.rest.spring.entities.Client;
import org.springframework.data.rest.core.config.Projection;
@Projection(name="clientDetails", types=Client.class)
public interface ClientProjection {
    String getNom();
    String getEmail();
}
