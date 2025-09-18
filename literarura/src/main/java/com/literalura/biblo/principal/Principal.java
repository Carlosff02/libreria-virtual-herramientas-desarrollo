package com.literalura.biblo.principal;


import com.literalura.biblo.dto.AutorDTO;
import com.literalura.biblo.dto.LibroDTO;
import com.literalura.biblo.models.Autor;
import com.literalura.biblo.models.Libro;
import com.literalura.biblo.repository.AutorRepository;
import com.literalura.biblo.repository.LibroRepository;
import com.literalura.biblo.service.ConvierteDatos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Scanner;


public class Principal {
    Scanner lector = new Scanner(System.in);

    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }


    public void muestraElMenu() throws IOException, InterruptedException {





        var busqueda = -1;
        while(busqueda!=0) {
            System.out.println("************************************");
            System.out.println("Elija la opción a través de su número:");
            System.out.println("1) buscar libro por titulo\n" +
                    "2) listar libros registrados\n" +
                    "3) listar autores registrados\n" +
                    "4) listar libros por idioma\n" +
                    "0) Salir");
            busqueda = lector.nextInt();
            System.out.println(busqueda);
            switch (busqueda) {
                case 1:
                    buscarLibro();
                    break;
                case 2: buscarLibrosRegistrados();
                break;
                case 3:
                    buscarAutoresRegistrados();
                    break;
                case 4:
                    buscarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Saliendo....");
                    break;
                default:
                    System.out.println("Por favor, elija una opción válida");
                    break;
            }
        }
    }
    public void buscarLibro() throws IOException, InterruptedException {
        String url_str = "https://gutendex.com/books/";
        Scanner lectors = new Scanner(System.in);
        System.out.println("Escriba el titulo del libro a buscar:");
        var lectura = lectors.nextLine();
        lectura = lectura.replaceAll(" ", "%20");
        url_str= url_str+"?search="+lectura;
        HttpRequest request = (HttpRequest) HttpRequest.newBuilder()
                .uri(URI.create(url_str))
                .build();
        HttpClient client = HttpClient.newHttpClient();

        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());




            String json = response.body();

            System.out.println(json);
            //Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).create();

            ConvierteDatos conversor = new ConvierteDatos();
            if(json.isEmpty()){
                System.out.println("No se encontraron libros.");

            }
            else {
                LibroDTO datos = conversor.obtenerDatos(json, LibroDTO.class);
                if(datos!=null) {
                    Libro libro = new Libro(datos);
                    System.out.println(libro);
                    Autor autor = new Autor(datos.autor().get(0));
                    System.out.println(autor);
                    System.out.println(autorRepository);
                    System.out.println(libroRepository);
                    autor = autorRepository.save(autor);
                    libro.setAutor(autor);
                    libroRepository.save(libro);


                    System.out.println(datos);
                } else{
                    System.out.println("No se encontraron libros");
                }
            }

    }
    public void buscarLibrosRegistrados(){
        List<Libro> librosRegistrados = libroRepository.findAll();
        for (Libro libro : librosRegistrados) {
            // Aquí va el código que quieras ejecutar para cada libro
            System.out.println(libro.getTitulo());
        }
    }

    public void buscarAutoresRegistrados(){
        List<Autor> autoresRegistrados = autorRepository.findAll();
        for (Autor autor : autoresRegistrados){
            System.out.println(autor.getNombre());
        }
    }

    public void buscarAutorVivoPorAño(){

    }

    public void buscarLibrosPorIdioma(){
        System.out.println("Introduzca el idioma de los libros que quiere buscar");
        Scanner lectura = new Scanner(System.in);
        var idioma = lectura.nextLine();
        if(idioma.equalsIgnoreCase("español")){
            idioma="es";
        } else if(idioma.equalsIgnoreCase("ingles")){
            idioma = "en";
        }
        System.out.println(idioma);
        List<Libro> librosPorIdioma = libroRepository.findByIdioma(idioma);
        if(!librosPorIdioma.isEmpty()){

        for(Libro libro : librosPorIdioma){
            System.out.println(libro.getTitulo());
        }
        }
        else{
            System.out.println("No se encontro el idioma indicado");
        }
    }
}
