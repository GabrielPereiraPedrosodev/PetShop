package com.gabriel.br.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gabriel.br.entities.Animal;
import com.gabriel.br.repositories.PetShopRepository;



@Service
public class PetShopService {

private final PetShopRepository petshoprepository;
	
	public PetShopService(PetShopRepository petshoprepository) {
		this.petshoprepository = petshoprepository;
	}
	
	public Animal getAnimalByid(Long id) {
		return petshoprepository.findById(id).orElse(null);
	}
	
	public List<Animal> getTodosAnimal(){
		return petshoprepository.findAll();
	}
	
	public Animal salvarAnimal(Animal animal) {
		return petshoprepository.save(animal);
	}
	
	public void deleteAnimal(Long id) {
		petshoprepository.deleteById(id);
	}
}
