package com.udea.lab2fsi.service;

import com.udea.lab2fsi.model.Passenger;
import com.udea.lab2fsi.model.Flight;
import com.udea.lab2fsi.model.Luggage;
import com.udea.lab2fsi.model.FlightResponse;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class FlightEvaluationService {

    @Autowired
    private KieContainer kieContainer;

    /**
     * Evalúa las reglas de negocio definidas en aero_rules.drl
     * @param passenger información del pasajero
     * @param flight información del vuelo
     * @param luggage información del equipaje
     * @return objeto FlightResponse con las acciones aplicadas
     */
    public FlightResponse evaluateFlight(Passenger passenger, Flight flight, Luggage luggage) {

        FlightResponse response = new FlightResponse();

        KieSession kieSession = kieContainer.newKieSession();

        try {

            kieSession.insert(passenger);
            kieSession.insert(flight);
            kieSession.insert(luggage);
            kieSession.insert(response);


            kieSession.fireAllRules();
        } finally {

            kieSession.dispose();
        }


        return response;
    }
}
