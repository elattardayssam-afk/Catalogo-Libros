Subida del codigo principal Main.javaimport java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.ENGLISH);

        String nombreArchivo = "catalogo.txt";

        String[] isbns = new String[100];
        String[] titulos = new String[100];
        String[] autores = new String[100];
        String[] generos = new String[100];
        double[] precios = new double[100];
        int[] anyos = new int[100];
        int totalLibros = 0;

        File archivo = new File(nombreArchivo);
        if (archivo.exists()) {
            try {
                FileReader lectorArchivo = new FileReader(archivo);
                BufferedReader lectorLinea = new BufferedReader(lectorArchivo);
                String linea;
                while ((linea = lectorLinea.readLine()) != null) {
                    String[] datos = linea.split(";");
                    isbns[totalLibros] = datos[0];
                    titulos[totalLibros] = datos[1];
                    autores[totalLibros] = datos[2];
                    generos[totalLibros] = datos[3];
                    precios[totalLibros] = Double.parseDouble(datos[4]);
                    anyos[totalLibros] = Integer.parseInt(datos[5]);
                    totalLibros++;
                }
            } catch (Exception e) {
                System.out.println("Aviso: Error al leer el archivo inicial.");
            }
        }

        int opcion = 0;
        while (opcion != 5) {
            System.out.println();
            System.out.println("=======================================================");
            System.out.println("  Bienvenido/a al Gestor del Catalogo de Libros");
            System.out.println("=======================================================");
            System.out.println("  1. Registrar un nuevo libro (Create)");
            System.out.println("  2. Buscar / Mostrar libros (Read)");
            System.out.println("  3. Actualizar un libro existente (Update)");
            System.out.println("  4. Eliminar un libro (Delete)");
            System.out.println("  5. Salir del programa");
            System.out.println("-------------------------------------------------------");
            System.out.print("Selecciona una opcion (1-5): ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Error: Introduce un numero valido del 1 al 5.");
                opcion = 0;
                continue;
            }

            if (opcion == 1) {
                System.out.println();
                System.out.println("--- REGISTRAR UN NUEVO LIBRO ---");

                if (totalLibros >= 100) {
                    System.out.println("Error: El catalogo esta lleno.");
                    continue;
                }

                System.out.print("ISBN: ");
                String isbn = sc.nextLine();

                if (isbn.equals("")) {
                    System.out.println("Error: El ISBN no puede estar vacio.");
                    continue;
                }

                boolean existe = false;
                for (int i = 0; i < totalLibros; i++) {
                    if (isbns[i].toLowerCase().equals(isbn.toLowerCase())) {
                        existe = true;
                        break;
                    }
                }

                if (existe) {
                    System.out.println("Error: Ya existe un libro con ese ISBN.");
                    continue;
                }

                System.out.print("Titulo: ");
                String titulo = sc.nextLine();
                System.out.print("Autor: ");
                String autor = sc.nextLine();
                System.out.print("Genero: ");
                String genero = sc.nextLine();

                if (titulo.equals("") || autor.equals("") || genero.equals("")) {
                    System.out.println("Error: Titulo, autor y genero son obligatorios.");
                    continue;
                }

                double precio = 0;
                try {
                    System.out.print("Precio (€): ");
                    precio = Double.parseDouble(sc.nextLine());
                    if (precio <= 0) {
                        System.out.println("Error: El precio debe ser mayor que 0.");
                        continue;
                    }
                } catch (Exception e) {
                    System.out.println("Error: Formato de precio no valido.");
                    continue;
                }

                int anyo = 0;
                try {
                    System.out.print("Año de publicacion (>= 1950): ");
                    anyo = Integer.parseInt(sc.nextLine());
                    if (anyo < 1950) {
                        System.out.println("Error: El año de publicacion no puede ser anterior a 1950.");
                        continue;
                    }
                } catch (Exception e) {
                    System.out.println("Error: Formato de año no valido.");
                    continue;
                }

                isbns[totalLibros] = isbn;
                titulos[totalLibros] = titulo;
                autores[totalLibros] = autor;
                generos[totalLibros] = genero;
                precios[totalLibros] = precio;
                anyos[totalLibros] = anyo;
                totalLibros++;

                try {
                    BufferedWriter escritorArchivo = new BufferedWriter(new FileWriter(nombreArchivo));
                    for (int i = 0; i < totalLibros; i++) {
                        escritorArchivo.write(isbns[i] + ";" + titulos[i] + ";" + autores[i] + ";" + generos[i] + ";" + precios[i] + ";" + anyos[i]);
                        escritorArchivo.newLine();
                    }
                    escritorArchivo.close();
                    System.out.println("Libro registrado y guardado correctamente.");
                } catch (Exception e) {
                    System.out.println("Error al guardar en el archivo.");
                }

            } else if (opcion == 2) {
                System.out.println();
                System.out.println("--- BUSCAR / MOSTRAR LIBROS ---");
                System.out.println("1. Mostrar todos los libros");
                System.out.println("2. Buscar por ISBN o Titulo");
                System.out.print("Elige una opcion (1-2): ");

                int subOpcion = 0;
                try {
                    subOpcion = Integer.parseInt(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("Error: Opcion no valida.");
                    continue;
                }

                if (subOpcion == 1) {
                    if (totalLibros == 0) {
                        System.out.println("El catalogo esta vacio.");
                    } else {
                        System.out.println("ISBN  |  TITULO  |  AUTOR  |  GENERO  |  PRECIO  |  AÑO");
                        System.out.println("--------------------------------------------------------------");
                        for (int i = 0; i < totalLibros; i++) {
                            System.out.println(isbns[i] + "  |  " + titulos[i] + "  |  " + autores[i] + "  |  " + generos[i] + "  |  " + precios[i] + " €  |  " + anyos[i]);
                        }
                        System.out.println("--------------------------------------------------------------------------------");
                    }
                } else if (subOpcion == 2) {
                    System.out.print("Introduce el ISBN o el Titulo a buscar: ");
                    String busqueda = sc.nextLine().toLowerCase();
                    boolean encontrado = false;

                    System.out.println("ISBN  |  TITULO  |  AUTOR  |  GENERO  |  PRECIO  |  AÑO");
                    System.out.println("-----------------------------------------------------------");
                    for (int i = 0; i < totalLibros; i++) {
                        if (isbns[i].toLowerCase().contains(busqueda) || titulos[i].toLowerCase().contains(busqueda)) {
                            System.out.println(isbns[i] + "  |  " + titulos[i] + "  |  " + autores[i] + "  |  " + generos[i] + "  |  " + precios[i] + " €  |  " + anyos[i]);
                            encontrado = true;
                        }
                    }
                    System.out.println("--------------------------------------------------------------------------------");

                    if (!encontrado) {
                        System.out.println("No se ha encontrado ningun libro con ese criterio.");
                    }
                } else {
                    System.out.println("Error: Opcion incorrecta.");
                }

            } else if (opcion == 3) {
                System.out.println();
                System.out.println("--- ACTUALIZAR UN LIBRO ---");
                System.out.print("Introduce el ISBN del libro a modificar: ");
                String isbnBuscar = sc.nextLine();

                int posicion = -1;
                for (int i = 0; i < totalLibros; i++) {
                    if (isbns[i].toLowerCase().equals(isbnBuscar.toLowerCase())) {
                        posicion = i;
                        break;
                    }
                }

                if (posicion == -1) {
                    System.out.println("Error: No se ha encontrado ningun libro con ese ISBN.");
                } else {
                    System.out.println("Libro encontrado: " + titulos[posicion] + " (" + autores[posicion] + ")");

                    System.out.print("Nuevo titulo: ");
                    String nuevoTitulo = sc.nextLine();
                    System.out.print("Nuevo autor: ");
                    String nuevoAutor = sc.nextLine();
                    System.out.print("Nuevo genero: ");
                    String nuevoGenero = sc.nextLine();

                    if (nuevoTitulo.equals("") || nuevoAutor.equals("") || nuevoGenero.equals("")) {
                        System.out.println("Error: Titulo, autor y genero son obligatorios.");
                        continue;
                    }

                    double nuevoPrecio = 0;
                    try {
                        System.out.print("Nuevo precio (€): ");
                        nuevoPrecio = Double.parseDouble(sc.nextLine());
                        if (nuevoPrecio <= 0) {
                            System.out.println("Error: El precio debe ser mayor que 0.");
                            continue;
                        }
                    } catch (Exception e) {
                        System.out.println("Error: Formato de precio no valido.");
                        continue;
                    }

                    int nuevoAnyo = 0;
                    try {
                        System.out.print("Nuevo año de publicacion (>= 1950): ");
                        nuevoAnyo = Integer.parseInt(sc.nextLine());
                        if (nuevoAnyo < 1950) {
                            System.out.println("Error: El año de publicacion no puede ser anterior a 1950.");
                            continue;
                        }
                    } catch (Exception e) {
                        System.out.println("Error: Formato de año no valido.");
                        continue;
                    }

                    titulos[posicion] = nuevoTitulo;
                    autores[posicion] = nuevoAutor;
                    generos[posicion] = nuevoGenero;
                    precios[posicion] = nuevoPrecio;
                    anyos[posicion] = nuevoAnyo;

                    try {
                        BufferedWriter escritorArchivo = new BufferedWriter(new FileWriter(nombreArchivo));
                        for (int i = 0; i < totalLibros; i++) {
                            escritorArchivo.write(isbns[i] + ";" + titulos[i] + ";" + autores[i] + ";" + generos[i] + ";" + precios[i] + ";" + anyos[i]);
                            escritorArchivo.newLine();
                        }
                        escritorArchivo.close();
                        System.out.println("Libro actualizado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error al guardar en el archivo.");
                    }
                }

            } else if (opcion == 4) {
                System.out.println();
                System.out.println("--- ELIMINAR UN LIBRO ---");
                System.out.print("Introduce el ISBN del libro a eliminar: ");
                String isbnEliminar = sc.nextLine();

                int posicion = -1;
                for (int i = 0; i < totalLibros; i++) {
                    if (isbns[i].toLowerCase().equals(isbnEliminar.toLowerCase())) {
                        posicion = i;
                        break;
                    }
                }

                if (posicion == -1) {
                    System.out.println("Error: No se ha encontrado ningun libro con ese ISBN.");
                } else {
                    for (int i = posicion; i < totalLibros - 1; i++) {
                        isbns[i] = isbns[i + 1];
                        titulos[i] = titulos[i + 1];
                        autores[i] = autores[i + 1];
                        generos[i] = generos[i + 1];
                        precios[i] = precios[i + 1];
                        anyos[i] = anyos[i + 1];
                    }
                    totalLibros--;

                    try {
                        BufferedWriter escritorArchivo = new BufferedWriter(new FileWriter(nombreArchivo));
                        for (int i = 0; i < totalLibros; i++) {
                            escritorArchivo.write(isbns[i] + ";" + titulos[i] + ";" + autores[i] + ";" + generos[i] + ";" + precios[i] + ";" + anyos[i]);
                            escritorArchivo.newLine();
                        }
                        escritorArchivo.close();
                        System.out.println("Libro eliminado correctamente.");
                    } catch (Exception e) {
                        System.out.println("Error al guardar en el archivo.");
                    }
                }

            } else if (opcion == 5) {
                try {
                    BufferedWriter escritorArchivo = new BufferedWriter(new FileWriter(nombreArchivo));
                    for (int i = 0; i < totalLibros; i++) {
                        escritorArchivo.write(isbns[i] + ";" + titulos[i] + ";" + autores[i] + ";" + generos[i] + ";" + precios[i] + ";" + anyos[i]);
                        escritorArchivo.newLine();
                    }
                    escritorArchivo.close();
                    System.out.println("Hasta pronto!");
                } catch (Exception e) {
                    System.out.println("Error al guardar en el archivo.");
                }

            } else {
                System.out.println("Error: Opcion incorrecta. Elige entre 1 y 5.");
            }
        }
    }
}
