package com.espe.dao;

import com.espe.model.Telefono;
import com.espe.model.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class TelefonoDAO {

    public void guardar(Telefono telefono) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            em.persist(telefono);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public List<Telefono> listar() {
        EntityManager em = JPAUtil.getEntityManager();
        List<Telefono> telefonos = em.createQuery("SELECT c FROM Telefono c", Telefono.class).getResultList();
        em.close();
        return telefonos;
    }

    public Telefono buscarPorId(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        Telefono telefono = em.find(Telefono.class, id);
        em.close();
        return telefono;
    }

    public void actualizar(Telefono telefono) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            em.merge(telefono);
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public void eliminar(int id) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            et.begin();
            Telefono telefono = em.find(Telefono.class, id);
            if (telefono != null) {
                em.remove(telefono);
            }
            et.commit();
        } catch (Exception e) {
            if (et.isActive()) et.rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
}
