package EJB;

import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import DAO.ProductDAO;
import ENTITY.Product;

@Stateless
public class MiniShopEJB {

    @EJB
    private ProductDAO productDAO;

    public double getPrice(Long productId) {
        Product p = productDAO.findById(productId);
        return p.getPurchaseCost();
    }
}