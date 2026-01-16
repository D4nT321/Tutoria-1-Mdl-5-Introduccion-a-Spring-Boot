package com.devsenior.dante.tutoria1documentacion.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

//Manje esta clase como un servicio 
//Todas las clases service se etiquetan con @Service
//Maneja esta clase como un servicio para mas adelante hacer inyeccion de dependencias en el controlador
@Service
public class MenuService {

    private Map<String, List<String>> comentariosPorStarter = new HashMap<>();

    public Map<String, String> saludoDeBienvenida(String nombre, String curso) {

        Map<String, String> saludo = new HashMap<>();

        saludo.put("mensaje", "hola " + nombre + " bienvenido al curso de " + curso);
        return saludo;
    }

    // Introduccion a Spring Boot
    public Map<String, String> introduccionSpringboot() {

        Map<String, String> introduccion = new HashMap<>();

        introduccion.put("introduccion", "bienvenido a este modulo de spring boot en donde conoceras sus mejoras en el desarrollo de software en java");

        return introduccion;

    }

    //Conceptos de Spring Boot
    //
    public Map<String, String> conceptosSpringboot(String concepto) {

        Map<String, String> respuesta = new HashMap<>();

        //trim hace un orden y tolower es para letras en mayuscula
        switch (concepto.trim().toLowerCase()) {
            case "ioc":
                
                respuesta.put("concepto", "inversion de control" );
                respuesta.put("explicacion", "es un principio donde el framework controla el flujo de la aplicacion"
                    + "el programa, Spring crea y gestiona los objetos por ti" );

                break;

                case "bean":
                    respuesta.put("concepto", "bean" );
                    respuesta.put("explicacion", "un bean es un objeto gestionado por spring boot el contenedor de"
                        + "spring se encarga de crear, configurar y destruir estos objetos");
                break;

                case "mvc":

                respuesta.put("concepto", "MVC - modelo de vista controlador" );
                respuesta.put("explicacion", "es un patron de arquitectura que separa las aplicaciones en 3 capas");
                        
                break;

                case "rest":

                respuesta.put("concepto", "REST - representacion de estado transaccional" );
                respuesta.put("explicacion", "es un estilo de arquitectura para crear apis web usando HTTP");
                        
                break;

                default:
                    respuesta.put("error", "concepto no fue encontrado" );

                     break;
        }
        return respuesta; 
    

    }

    //Comentario por starter 
    //Es agregar las librerias, al metodo
    public String comentariosPorStarter(String starter, String comentario) {

        Map<String, String> info = starterSpringboot(starter);

        if (info.containsKey("no encontrado")) {

            return "starter no fue encontrado";

    }

    else {
        if(!comentariosPorStarter.containsKey(starter)) {
            comentariosPorStarter.put(starter, new ArrayList<>());
                
        }
        comentariosPorStarter.get(starter).add(comentario);
        return "comentario fue agregado exitosamente";
    }

    }

    public Map<String, String> starterSpringboot(String starter) {

        Map<String, String> info = new HashMap<>();

        switch (starter.trim().toLowerCase()) {
            case "web":
                info.put("starter", "spring - boot - starter - web");
                info.put("proposito", "para crear aplicaciones y Apis Reset");
                info.put("incluye", "spring MVC tomcat embebido, Jackson para los JSON");

                break;

                case "devtools":
                    info.put("starter", "spring - boot - starter - devtools");
                    info.put("proposito", "herramienta de desarrollo para mejorar la productividad spring boot");
                    info.put("uso", "reinicia automaticamente la aplicacion apenas detecta un cambio");
        
            default:
                info.put("no encontrado", "la opcion que se vio no esta en el sistema");
                break;     
              
        }
        return info;

    }

    public Map<String, String> glosarioDePalabras(String palabra) {

        Map<String, String> definicion = new HashMap<>();

        switch (palabra.trim().toLowerCase()) {

            case "controller":
                definicion.put("termino", "@controller/@RestController");
                definicion.put("definicion", "anotacion que marca una clase como controlador que maneja peticiones http");
                
                break;

                case "service":
                definicion.put("termino", "@service");
                definicion.put("definicion", "anota una clase como un servicio que contiene logica de negocio");

                break;

            default:
                definicion.put("error", "palabra no encontrada en el glosario");

                 break;
                
        }
        
        return definicion;

    }


}
