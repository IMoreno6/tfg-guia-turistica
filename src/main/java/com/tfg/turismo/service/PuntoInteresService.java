package com.tfg.turismo.service;

import com.tfg.turismo.model.PuntoInteres;
import com.tfg.turismo.repository.PuntoInteresRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PuntoInteresService {

    private final PuntoInteresRepository repository;
    private static final double RADIO_TIERRA_METROS = 6371000.0;

    public PuntoInteresService(PuntoInteresRepository repository) {
        this.repository = repository;
    }

    public List<PuntoInteres> obtenerTodos() {
        return repository.findAll();
    }

    public PuntoInteres guardar(PuntoInteres poi) {
        return repository.save(poi);
    }

    public List<PuntoInteres> buscarCercanos(double latUsuario, double lonUsuario, Double radioExtraMetros) {
        return repository.findAll().stream()
                .filter(poi -> {
                    double distancia = calcularDistanciaMetros(latUsuario, lonUsuario, poi.getLatitud(), poi.getLongitud());
                    double limite = (radioExtraMetros != null) ? radioExtraMetros : poi.getRadioMetros();
                    return distancia <= limite;
                })
                .collect(Collectors.toList());
    }

    public double calcularDistanciaMetros(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                   Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                   Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return RADIO_TIERRA_METROS * c;
    }
}