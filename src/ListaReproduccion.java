public class ListaReproduccion {

    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;

    public ListaReproduccion() {
        cabeza = null;
        cola = null;
        actual = null;
    }

    // Agregar al inicio
    public void agregarInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        }
    }

    // Agregar al final
    public void agregarFinal(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
    }

    // Insertar despues de un ID
    public void insertarDespues(int id, Cancion cancion) {
        Nodo auxiliar = cabeza;

        while (auxiliar != null && auxiliar.cancion.getId() != id) {
            auxiliar = auxiliar.siguiente;
        }

        if (auxiliar == null) {
            System.out.println("Cancion no encontrada.");
            return;
        }

        Nodo nuevo = new Nodo(cancion);
        nuevo.siguiente = auxiliar.siguiente;
        auxiliar.siguiente = nuevo;

        if (auxiliar == cola) {
            cola = nuevo;
        }

        System.out.println("Cancion insertada correctamente.");
    }

    // Mostrar playlist
    public void mostrarPlaylist() {
        Nodo auxiliar = cabeza;

        if (cabeza == null) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        while (auxiliar != null) {
            auxiliar.cancion.mostrarCancion();
            System.out.println("------------------");
            auxiliar = auxiliar.siguiente;
        }
    }

    // Buscar por titulo
    public void buscarTitulo(String titulo) {
        Nodo auxiliar = cabeza;
        int posicion = 1;
        boolean encontrado = false;

        while (auxiliar != null) {
            if (auxiliar.cancion.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Posicion: " + posicion);
                auxiliar.cancion.mostrarCancion();
                encontrado = true;
            }

            auxiliar = auxiliar.siguiente;
            posicion++;
        }

        if (!encontrado) {
            System.out.println("Cancion no encontrada.");
        }
    }

    // Buscar por artista
    public void buscarArtista(String artista) {
        Nodo auxiliar = cabeza;
        int posicion = 1;
        boolean encontrado = false;

        while (auxiliar != null) {
            if (auxiliar.cancion.getArtista().equalsIgnoreCase(artista)) {
                System.out.println("Posicion: " + posicion);
                auxiliar.cancion.mostrarCancion();
                encontrado = true;
            }

            auxiliar = auxiliar.siguiente;
            posicion++;
        }

        if (!encontrado) {
            System.out.println("Artista no encontrado.");
        }
    }

    // Eliminar por ID
    public void eliminar(int id) {
        if (cabeza == null) {
            System.out.println("La playlist esta vacia.");
            return;
        }

        if (cabeza.cancion.getId() == id) {
            if (actual == cabeza) {
                actual = null;
            }

            cabeza = cabeza.siguiente;

            if (cabeza == null) {
                cola = null;
            }

            System.out.println("Cancion eliminada.");
            return;
        }

        Nodo auxiliar = cabeza;

        while (auxiliar.siguiente != null &&
                auxiliar.siguiente.cancion.getId() != id) {
            auxiliar = auxiliar.siguiente;
        }

        if (auxiliar.siguiente == null) {
            System.out.println("Cancion no encontrada.");
            return;
        }

        Nodo eliminada = auxiliar.siguiente;

        if (actual == eliminada) {
            actual = null;
        }

        auxiliar.siguiente = eliminada.siguiente;

        if (eliminada == cola) {
            cola = auxiliar;
        }

        System.out.println("Cancion eliminada.");
    }

    // Siguiente cancion
    public void siguienteCancion() {
        if (cabeza == null) {
            System.out.println("No hay canciones.");
            return;
        }

        if (actual == null || actual.siguiente == null) {
            actual = cabeza;
        } else {
            actual = actual.siguiente;
        }

        System.out.println("Reproduciendo:");
        actual.cancion.mostrarCancion();
    }

    // Duracion total
    public void duracionTotal() {
        Nodo auxiliar = cabeza;
        int total = 0;

        while (auxiliar != null) {
            total += auxiliar.cancion.getDuracionSegundos();
            auxiliar = auxiliar.siguiente;
        }

        int minutos = total / 60;
        int segundos = total % 60;

        System.out.println("Duracion total: " + minutos +
                " minutos y " + segundos + " segundos.");
    }
}