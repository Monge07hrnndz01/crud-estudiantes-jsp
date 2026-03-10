
package controlador;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.estudiante;
import modelo.estudianteDAO;
import java.util.List;

@WebServlet(name = "controlador", urlPatterns = {"/controlador"})
public class controlador extends HttpServlet {
    estudianteDAO dao = new estudianteDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        switch (accion) {
            case "listar":
                // Listar todos los estudiantes
                List<estudiante> lista = dao.listar();
                request.setAttribute("lista", lista);
                request.getRequestDispatcher("listar.jsp").forward(request, response);
                break;

            case "nuevo":
                
                request.getRequestDispatcher("nuevo.jsp").forward(request, response);
                break;

            case "editar":
                
                int idEditar = Integer.parseInt(request.getParameter("id"));
                estudiante e = dao.buscarPorId(idEditar);
                request.setAttribute("estudiante", e);
                request.getRequestDispatcher("editar.jsp").forward(request, response);
                break;

            case "eliminar":
              
                int id = Integer.parseInt(request.getParameter("id"));
                dao.eliminar(id);
                response.sendRedirect("controlador?accion=listar&msg=Registro+eliminado+correctamente");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String accion = request.getParameter("accion");

        if ("agregar".equals(accion)) {
            
            String nombre = request.getParameter("nombre");
            String carrera = request.getParameter("carrera");
            String edadStr = request.getParameter("edad");
            String imagen = request.getParameter("imagen");

            if (nombre == null || nombre.isEmpty() ||
                carrera == null || carrera.isEmpty() ||
                imagen == null || imagen.isEmpty()) {
                response.sendRedirect("controlador?accion=nuevo&msg=Campos+obligatorios");
                return;
            }

            int edad;
            try {
                edad = Integer.parseInt(edadStr);
            } catch (NumberFormatException ex) {
                response.sendRedirect("controlador?accion=nuevo&msg=Edad+invalida");
                return;
            }

            estudiante e = new estudiante();
            e.setNombre(nombre);
            e.setCarrera(carrera);
            e.setEdad(edad);
            e.setImagen(imagen);

            dao.agregar(e);
            response.sendRedirect("controlador?accion=listar&msg=Registro+agregado+correctamente");

        } else if ("actualizar".equals(accion)) {

            String nombre = request.getParameter("nombre");
            String carrera = request.getParameter("carrera");
            String edadStr = request.getParameter("edad");
            String imagen = request.getParameter("imagen");

            if (nombre == null || nombre.isEmpty() ||
                carrera == null || carrera.isEmpty() ||
                imagen == null || imagen.isEmpty()) {
                response.sendRedirect("controlador?accion=editar&id=" + request.getParameter("id") + "&msg=Campos+obligatorios");
                return;
            }

            int edad;
            try {
                edad = Integer.parseInt(edadStr);
            } catch (NumberFormatException ex) {
                response.sendRedirect("controlador?accion=editar&id=" + request.getParameter("id") + "&msg=Edad+invalida");
                return;
            }

            estudiante e = new estudiante();
            e.setId(Integer.parseInt(request.getParameter("id")));
            e.setNombre(nombre);
            e.setCarrera(carrera);
            e.setEdad(edad);
            e.setImagen(imagen);

            dao.actualizar(e);
            response.sendRedirect("controlador?accion=listar&msg=Registro+actualizado+correctamente");
        }
    }
}