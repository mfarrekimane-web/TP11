package ma.rest.spring.config;
import ma.rest.spring.entities.*;
import ma.rest.spring.projections.*;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

@Configuration
public class RestConfig implements RepositoryRestConfigurer {
    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {
        config.exposeIdsFor(Compte.class, Client.class);
        config.getProjectionConfiguration().addProjection(CompteProjection.class);
        config.getProjectionConfiguration().addProjection(ClientProjection.class);
    }
}
