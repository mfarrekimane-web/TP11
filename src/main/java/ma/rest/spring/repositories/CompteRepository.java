package ma.rest.spring.repositories;
import ma.rest.spring.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@RepositoryRestResource(path="comptes", collectionResourceRel="comptes")
public interface CompteRepository extends JpaRepository<Compte, Long> {
    @RestResource(path="byType", rel="byType")
    Page<Compte> findByType(@Param("type") TypeCompte type, Pageable pageable);
    @RestResource(path="findByType", rel="findByType")
    Page<Compte> findAllByType(@Param("type") TypeCompte type, Pageable pageable);
}
