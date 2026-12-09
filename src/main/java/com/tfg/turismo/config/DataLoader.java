package com.tfg.turismo.config;

import com.tfg.turismo.model.PuntoInteres;
import com.tfg.turismo.repository.PuntoInteresRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final PuntoInteresRepository repository;

    public DataLoader(PuntoInteresRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            List<PuntoInteres> puntosSevilla = List.of(
                new PuntoInteres(
                    null,
                    "La Giralda y Catedral de Sevilla",
                    "Antiguo alminar de la mezquita almohade convertido en campanario renacentista. Patrimonio de la Humanidad.",
                    37.3862,
                    -5.9926,
                    60,
                    "/audios/giralda.mp3",
                    "Monumento"
                ),
                new PuntoInteres(
                    null,
                    "Real Alcázar de Sevilla",
                    "Conjunto palaciego amurallado con estilos islámico, mudéjar y gótico, aún en uso por la familia real.",
                    37.3831,
                    -5.9902,
                    70,
                    "/audios/alcazar.mp3",
                    "Monumento"
                ),
                new PuntoInteres(
                    null,
                    "Plaza de España",
                    "Obra maestra regionalista diseñada por Aníbal González para la Exposición Iberoamericana de 1929.",
                    37.3772,
                    -5.9869,
                    100,
                    "/audios/plaza_espana.mp3",
                    "Plaza"
                ),
                new PuntoInteres(
                    null,
                    "Torre del Oro",
                    "Torre albarrana almohade del siglo XIII situada junto al río Guadalquivir para defender el puerto.",
                    37.3824,
                    -5.9964,
                    50,
                    "/audios/torre_oro.mp3",
                    "Monumento"
                ),
                new PuntoInteres(
                    null,
                    "Setas de Sevilla (Metropol Parasol)",
                    "La estructura de madera más grande del mundo, situada en la céntrica Plaza de la Encarnación.",
                    37.3933,
                    -5.9918,
                    60,
                    "/audios/setas.mp3",
                    "Mirador"
                )
            );

            repository.saveAll(puntosSevilla);
            System.out.println("✅ 5 Monumentos de Sevilla cargados correctamente en la base de datos.");
        }
    }
}