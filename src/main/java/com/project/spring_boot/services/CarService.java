package com.project.spring_boot.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.project.spring_boot.dao.DAO;
import com.project.spring_boot.entities.Car;
import com.project.spring_boot.exceptions.ResourceNotFoundException;
import com.project.spring_boot.repositories.CarRepository;

@Service
public class CarService implements DAO<Car> {

    @Autowired
    private CarRepository carRepository;

    @Override
    public Car create(Car car) {
        if (carRepository.existsByRegistrationNumber(car.getRegistrationNumber())) {
            throw new ResourceNotFoundException(
                    "Car with registration number '" + car.getRegistrationNumber() + "' already exists.");
        }
        return carRepository.save(car);
    }

    public List<Car> createList(List<Car> cars) {
        List<Car> savedCars = new ArrayList<>();
        for (Car car : cars) {
            if (!carRepository.existsByRegistrationNumber(car.getRegistrationNumber()))
                savedCars.add(car);
        }
        return carRepository.saveAll(savedCars);
    }

    @Override
    public Car findById(Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car not found with id: " + id));

    }

    @Override
    public List<Car> findAll() {
        return carRepository.findAll();
    }

    public Page<Car> findAll(String registrationNumber, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        if (registrationNumber == null || registrationNumber.isBlank())
            return carRepository.findAll(pageable);
        else
            return carRepository.findByRegistrationNumberContainingIgnoreCase(registrationNumber, pageable);

    }

    @Override
    public Car update(Long id, Car car) {
        Car existingCar = findById(id);
        existingCar.setBrand(car.getBrand());
        existingCar.setModel(car.getModel());
        existingCar.setYear(car.getYear());
        existingCar.setColor(car.getColor());
        return carRepository.save(existingCar);
    }

    @Override
    public void delete(Long id) {
        Car existingCar = findById(id);
        carRepository.delete(existingCar);
    }

}
