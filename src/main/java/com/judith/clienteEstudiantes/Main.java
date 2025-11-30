package com.judith.clienteEstudiantes;

/*
 * Autor: Judith Piedra
 * Fecha: 30/11/2025
 * Descripción: Esta clase denominada Main,
 * contiene la implementación por consola de todos los pasos a realizar
 * para el registro de las notas de los estudiantes
 */

import com.judith.gestionestudiante.services.EstudianteService;
import com.judith.gestionestudiante.services.EstudianteServiceImplementService;
import com.judith.gestionestudiante.services.Estudiantes;
import com.judith.gestionestudiante.services.Notas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

public class Main {
    static void main(String[]args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        EstudianteService service = new EstudianteServiceImplementService().getEstudianteServiceImplementPort();
        String nombre, apellido, correo, direccion, telefono;
        Long id, idBuscar;
        int opcion;
        double n1, n2, n3, examen;
        do{
            System.out.println("*** SISTEMA DE GESTIÓN DE ESTUDIANTES *** ");
            // Menú
            System.out.println(" ");
            System.out.println(" ********** MENÚ ********* ");
            System.out.println("1.- Crear Estudiante ");
            System.out.println("2.- Ingresar Notas ");
            System.out.println("3.- Listar Estudiantes ");
            System.out.println("4.- Buscar por Id (número de registro) ");
            System.out.println("5.- Salir");
            System.out.println("Seleccione una opción");
            opcion = Integer.parseInt(br.readLine());

            switch(opcion){
                case 1:
                    System.out.println("Ingrese los siguientes datos del Estudiante");
                    System.out.println("Nombre: ");
                    nombre = br.readLine();
                    System.out.println("Apellido: ");
                    apellido = br.readLine();
                    System.out.println("Correo: ");
                    correo = br.readLine();
                    System.out.println("Dirección: ");
                    direccion = br.readLine();
                    System.out.println("Teléfono: ");
                    telefono = br.readLine();

                    Estudiantes estudiante = new Estudiantes();
                    estudiante.setNombre(nombre);
                    estudiante.setApellido(apellido);
                    estudiante.setCorreo(correo);
                    estudiante.setDireccion(direccion);
                    estudiante.setTelefono(telefono);

                    Estudiantes registrado = service.estudiante(estudiante);
                    System.out.print("Estudiante registrado con el siguiente número de registro ID: " + registrado.getIdEstudiante());
                    break;

                case 2:
                    System.out.println("Ingrese los siguientes datos para registrar las notas");
                    System.out.println("Número de registro (Id) del estudiante: ");
                    id = Long.parseLong(br.readLine());
                    System.out.println("Nota 1: ");
                    n1 = Double.parseDouble(br.readLine());
                    System.out.println("Nota 2: ");
                    n2 = Double.parseDouble(br.readLine());
                    System.out.println("Nota 3: ");
                    n3 = Double.parseDouble(br.readLine());
                    System.out.println("Examen: ");
                    examen = Double.parseDouble(br.readLine());
                    Notas promedio = service.calcularNotas(id, n1, n2, n3, examen);
                    System.out.printf("Promedio: %2f/n", promedio.getPromedio());
                    System.out.println("Estado: " + promedio.getEstado());
                    break;
                case 3:
                    List<Estudiantes> estudiantes = service.listar();
                    System.out.println("\n Lista de Estudiantes ");
                    for(Estudiantes e: estudiantes) {
                        System.out.println("Número registro del Estudiante (Id): " + e.getIdEstudiante());
                        System.out.println("Nombre del Estudiante: " + e.getNombre());
                        System.out.println("Apellido del Estudiante: " + e.getApellido());
                        System.out.println("Correo del Estudiante: " + e.getCorreo());
                        System.out.println("Dirección del Estudiante: " + e.getDireccion());
                        System.out.println("Teléfono del Estudiante (Id): " + e.getTelefono());
                        System.out.println(" ");
                    }
                    break;
                case 4:
                    System.out.println("Ingrese la siguiente información para listar las notas");
                    System.out.println("Número de registro del estudiante (Id): ");
                    idBuscar = Long.parseLong(br.readLine());
                    Estudiantes estudianteEncontrado = service.buscarPorId(idBuscar);
                    if(estudianteEncontrado != null){
                        System.out.println(" >>> Estudiante Encontrado <<<");
                        System.out.println("*** Datos del Estudiante ***");
                        System.out.println("Número de registro del Estudiante (Id): " + estudianteEncontrado.getIdEstudiante());
                        System.out.println("Nombre del Estudiante: " + estudianteEncontrado.getNombre());
                        System.out.println("Apellido del Estudiante: " + estudianteEncontrado.getApellido());
                        System.out.println("Correo del Estudiante: " + estudianteEncontrado.getCorreo());
                        System.out.println("Dirección del Estudiante: " + estudianteEncontrado.getDireccion());
                        System.out.println("Teléfono del Estudiante: " + estudianteEncontrado.getTelefono());
                        System.out.println(" ");

                        Notas notas = service.obtenerNotas(idBuscar);
                        if(notas != null){
                            System.out.println("*** Notas del Estudiante *** ");
                            System.out.println("Nota 1: " + notas.getNota1());
                            System.out.println("Nota 2: " + notas.getNota2());
                            System.out.println("Nota 3: " + notas.getNota3());
                            System.out.println("Examen: " + notas.getExamen());
                            System.out.println("Promedio: " + notas.getPromedio());
                            System.out.println("Estado: " + notas.getEstado());
                            System.out.println(" ");
                        } else {
                            System.out.println(">>> Estudiante no encontrado <<< ");
                        }
                    } else {
                        System.out.println("Estudiante con número de registro (Id) " + idBuscar + "no ha sido encontrado");
                    }
                        break;
                case 5:
                    System.out.println(" --- Saliendo del sistema --- ");
                default:
                    System.out.println(" ### Opción no válida intente de nuevo###" );
                    }
            } while (opcion != 5);
    }
}