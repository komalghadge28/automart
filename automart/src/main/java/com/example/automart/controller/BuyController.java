package com.example.automart.controller;

import com.example.automart.model.Car;
import com.example.automart.model.BuyRequest;
import com.example.automart.service.CarService;
import com.example.automart.service.BuyRequestService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/buy")
public class BuyController {

    private final CarService carService;
    private final BuyRequestService buyRequestService;

    public BuyController(CarService carService, BuyRequestService buyRequestService) {
        this.carService = carService;
        this.buyRequestService = buyRequestService;
    }

    // 1️⃣ Show all approved cars
    @GetMapping("/cars")
    public String showCars(Model model) {
        List<Car> approvedCars = carService.getApprovedCars(); // create this method
        model.addAttribute("carsList", approvedCars);
        return "buy/buy-cars";
    }

    // 2️⃣ Show buy form
    @GetMapping("/form/{id}")
    public String showBuyForm(@PathVariable Long id, Model model) {
        Car car = carService.getCarById(id);
        BuyRequest request = new BuyRequest();
        request.setCarId(car.getId());
        request.setCarName(car.getBrand() + " " + car.getModel());
        request.setCarPrice(car.getPrice());

        model.addAttribute("request", request);
        return "buy/buy-form";
    }

    // 3️⃣ Submit buy request
    @PostMapping("/submit")
    public String submitBuyRequest(@ModelAttribute BuyRequest request) {
        buyRequestService.saveRequest(request);
        return "buy/thank-you";
    }
}
