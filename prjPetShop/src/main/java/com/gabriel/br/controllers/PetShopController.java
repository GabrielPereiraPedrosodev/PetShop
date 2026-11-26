
package com.gabriel.br.controllers;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.gabriel.br.entities.Animal;
import com.gabriel.br.services.PetShopService;

@RestController
@RequestMapping("/animal")
public class PetShopController {

    private final PetShopService petshopservice;

    public PetShopController(PetShopService petshopservice) {
        this.petshopservice = petshopservice;
    }

   
    @GetMapping("/{id}")
    public ResponseEntity<Animal> getAnimal(@PathVariable Long id) {

        Animal animal = petshopservice.getAnimalByid(id);

        if (animal != null) {
            return ResponseEntity.ok(animal);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping
    public List<Animal> getAllAnimal() {
        return petshopservice.getTodosAnimal();
    }

    
    @PostMapping("/create")
    public Animal createAnimal(
            @RequestParam("name") String name,
            @RequestParam("tipo") String tipo,
            @RequestParam("raca") String raca,
            @RequestParam("sexo") String sexo,
            @RequestParam("idade") double idade,
            @RequestParam("tutornome") String tutornome,
            @RequestParam("foto") MultipartFile foto) throws IOException {

        Animal animal = new Animal();

        animal.setName(name);
        animal.setTipo(tipo);
        animal.setRaca(raca);
        animal.setSexo(sexo);
        animal.setIdade(idade);
        animal.setTutornome(tutornome);

        
        

        return petshopservice.salvarAnimal(animal);
    }
}
