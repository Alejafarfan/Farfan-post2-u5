package com.ejemplo.servlet;

import com.ejemplo.model.Producto;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@WebServlet(urlPatterns = "/catalogo", loadOnStartup = 1)
public class CatalogoServlet extends HttpServlet {

    private List<Producto> catalogo;

    @Override
    public void init() {
        catalogo = new ArrayList<>(Arrays.asList(
                new Producto(1, "Laptop Dell",      "Computadores", 2500000, 5),
                new Producto(2, "Mouse Logitech",   "Perifericos",  85000,  20),
                new Producto(3, "Teclado Mecanico", "Perifericos",  220000, 10),
                new Producto(4, "Monitor 24",       "Computadores", 650000,  8),
                new Producto(5, "Audifonos Sony",   "Audio",        180000, 15),
                new Producto(6, "Webcam HD",        "Perifericos",  95000,  12)
        ));
        getServletContext().setAttribute("catalogoServlet", this);
    }

    // Metodo público para que CarritoServlet pueda acceder al catálogo
    public List<Producto> getCatalogo() { return catalogo; }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String busqueda = req.getParameter("q");
        String categoria = req.getParameter("cat");

        List<Producto> resultado = catalogo.stream()
                .filter(p -> busqueda == null || busqueda.isBlank() ||
                        p.getNombre().toLowerCase().contains(busqueda.toLowerCase()))
                .filter(p -> categoria == null || categoria.isBlank() ||
                        p.getCategoria().equals(categoria))
                .collect(Collectors.toList());

        // Extraer categorías únicas para el filtro
        List<String> categorias = catalogo.stream()
                .map(Producto::getCategoria)
                .distinct().sorted()
                .collect(Collectors.toList());

        req.setAttribute("productos", resultado);
        req.setAttribute("categorias", categorias);
        req.setAttribute("busqueda", busqueda);
        req.setAttribute("catActual", categoria);
        req.getRequestDispatcher("/WEB-INF/views/catalogo.jsp")
                .forward(req, resp);
    }
}
