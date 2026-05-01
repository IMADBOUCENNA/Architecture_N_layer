package DAO;

import jakarta.ejb.Stateless;
import jakarta.persistence.*;
import ENTITY.Product;

@Stateless
public class ProductDAOImpl implements ProductDAO {

    @PersistenceContext(unitName = "MiniShopPU")
    private EntityManager em;

    @Override
    public Product findById(Long id) {
        Product p = em.find(Product.class, id);
        if (p == null) {
            throw new IllegalArgumentException("Produit non trouvé");
        }
        return p;
    }
}