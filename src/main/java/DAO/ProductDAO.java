package DAO;

import ENTITY.Product;

public interface ProductDAO {
    Product findById(Long id);
}