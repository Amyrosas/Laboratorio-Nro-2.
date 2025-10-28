package com.udea.lab2fsi.controller;

import com.udea.lab2fsi.model.Passenger;
import com.udea.lab2fsi.model.Flight;
import com.udea.lab2fsi.model.Luggage;
import com.udea.lab2fsi.model.FlightResponse;
import com.udea.lab2fsi.service.FlightEvaluationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/flight")
public class FlightEvaluationController {

    @Autowired
    private FlightEvaluationService evaluationService;

    // --- API REST (opcional para pruebas en Postman) ---
    @PostMapping("/api/evaluate")
    @ResponseBody
    public FlightResponse evaluateFlightApi(
            @Valid @RequestBody Passenger passenger,
            @RequestParam(required = false) String flightNumber,
            @RequestParam(required = false) Double flightDuration,
            @RequestParam(required = false) Double flightDelayMinutes,
            @RequestParam(required = false) Double luggageWeight,
            @RequestParam(required = false) Boolean emergencyExitAvailable,
            BindingResult result) {

        if (result.hasErrors()) {
            String errorMessage = result.getAllErrors().stream()
                    .map(error -> error.getDefaultMessage())
                    .reduce((msg1, msg2) -> msg1 + "; " + msg2)
                    .orElse("Errores de validación");

            FlightResponse errorResponse = new FlightResponse();
            errorResponse.setMessage("Error de validación: " + errorMessage);
            return errorResponse;
        }

        Flight flight = new Flight();
        flight.setFlightNumber(flightNumber);
        flight.setDuration(flightDuration != null ? flightDuration : 0);
        flight.setDelayMinutes(flightDelayMinutes != null ? flightDelayMinutes : 0);
        flight.setEmergencyExitAvailable(emergencyExitAvailable != null ? emergencyExitAvailable : false);

        Luggage luggage = new Luggage();
        luggage.setWeight(luggageWeight != null ? luggageWeight : 0);

        return evaluationService.evaluateFlight(passenger, flight, luggage);
    }

    // --- Formulario Web ---
    @GetMapping("/form")
    public String showFlightForm(Model model) {
        model.addAttribute("passenger", new Passenger());
        model.addAttribute("flight", new Flight());
        model.addAttribute("luggage", new Luggage());
        return "flight_form";
    }

    @PostMapping("/evaluate")
    public String evaluateFlightWeb(
            @Valid Passenger passenger,
            BindingResult result,
            Model model,
            @RequestParam(required = false) Double flightDuration,
            @RequestParam(required = false) Double flightDelayMinutes,
            @RequestParam(required = false) Double luggageWeight,
            @RequestParam(required = false) Boolean emergencyExitAvailable) {

        // Validación del formulario
        if (result.hasErrors()
                || flightDuration == null
                || flightDelayMinutes == null
                || luggageWeight == null
                || emergencyExitAvailable == null) {

            model.addAttribute("error", "⚠️ Por favor completa todos los campos antes de evaluar el vuelo.");
            return "flight_form";
        }

        Flight flight = new Flight();
        flight.setDuration(flightDuration);
        flight.setDelayMinutes(flightDelayMinutes);
        flight.setEmergencyExitAvailable(emergencyExitAvailable);

        Luggage luggage = new Luggage();
        luggage.setWeight(luggageWeight);

        FlightResponse response = evaluationService.evaluateFlight(passenger, flight, luggage);
        model.addAttribute("flightResponse", response);

        return "flight_result";
    }
}
