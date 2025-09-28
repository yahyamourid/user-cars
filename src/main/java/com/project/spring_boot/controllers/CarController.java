package com.project.spring_boot.controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.spring_boot.entities.Car;
import com.project.spring_boot.services.CarService;


@RestController
@RequestMapping("/api/v1/cars")
public class CarController {

    @Autowired
    private CarService carService;

    @PostMapping
    public ResponseEntity<Car> createCar(@RequestBody Car car) {
        Car createdCar = carService.create(car);
        return ResponseEntity.ok(createdCar);
    }

    @PostMapping("/list")
    public ResponseEntity<List<Car>> createListCar(@RequestBody List<Car> cars){
        List<Car> createdCars = carService.createList(cars);
        return ResponseEntity.ok(createdCars);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Car> getCarById(Long id) {
        Car car = carService.findById(id);
        return ResponseEntity.ok(car);
    }

    @GetMapping
    public ResponseEntity<Page<Car>> getAllCars(
            @RequestParam(required = false) String registrationNumber,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Car> cars = carService.findAll(registrationNumber == null ? "" : registrationNumber, page, size);
        return ResponseEntity.ok(cars);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Car> updateCar(@PathVariable Long id, @RequestBody Car car) {
        Car updatedCar = carService.update(id, car);
        return ResponseEntity.ok(updatedCar);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        carService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
