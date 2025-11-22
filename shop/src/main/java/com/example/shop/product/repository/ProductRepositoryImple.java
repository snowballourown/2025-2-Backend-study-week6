package com.example.shop.product.repository;

import com.example.shop.product.Product;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ProductRepositoryImple implements ProductRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Product findById(Long Id) {
        return em.find(Product.class, Id);
    }
    @Override
    public List<Product> findAll() {
        return em.createQuery("SELECT p FROM Product p", Product.class)
                .getResultList();
    }
    @Override
    public void save(Product product) {
        if (product.getId() == null) {
            em.persist(product);
        } else {
            em.merge(product);
        }
    }

    @Override
    public Product findByName(String name) {
        List<Product> result = em.createQuery(
                "SELECT m FROM Product m where m.name = :name", Product.class).setParameter("name", name).getResultList();

        return result.isEmpty() ? null : result.get(0);}


    @Override
    public void deleteById(Long id) {
        Product product = em.find(Product.class, id);
        if (product == null) {
            throw new EntityNotFoundException("상품을 찾을 수 없습니다. id=" + id);
        }
        em.remove(product);
    }
}
