package br.com.nb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.nb.model.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {

}
