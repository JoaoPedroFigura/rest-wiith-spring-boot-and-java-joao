package br.com.joao.repository;

import br.com.joao.data.dto.PersonDTO;
import br.com.joao.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {
    List<PersonDTO> id(Long id);
}
