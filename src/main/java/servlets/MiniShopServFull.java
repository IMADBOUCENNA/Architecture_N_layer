package servlets;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.ejb.EJB;
import EJB.MiniShopEJB;
import EJB.MiniShopFull;
import java.util.List;

@WebServlet(name = "MiniShopServFull", urlPatterns = {"/MiniShopServFull"})
public class MiniShopServFull extends HttpServlet {

    @EJB
    private MiniShopEJB miniShopEJB;

    @EJB
    private MiniShopFull cartEJB;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String productParam = request.getParameter("product");

        Double price = null;
        String error = null;
        Double total = null;

        if (productParam == null || productParam.isEmpty()) {
            error = "Aucun produit sélectionné.";
        } else {
            try {
                Long productId = Long.parseLong(productParam);

                price = miniShopEJB.getPrice(productId);
                cartEJB.addProduct("ID=" + productId, price);

                total = cartEJB.getTotal();
                List<String> products = cartEJB.getProducts();

                request.setAttribute("products", products);
                request.setAttribute("product", productId);

            } catch (Exception e) {
                error = e.getMessage();
            }
        }

        request.setAttribute("price", price);
        request.setAttribute("error", error);
        request.setAttribute("total", total);

        request.getRequestDispatcher("newjsp.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}