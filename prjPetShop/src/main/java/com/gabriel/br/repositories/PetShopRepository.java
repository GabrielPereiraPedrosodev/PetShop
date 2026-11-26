package com.gabriel.br.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabriel.br.entities.Animal;

public interface  PetShopRepository extends JpaRepository<Animal, Long> {

}
