package de.hda.fbi.db2.stud.impl;

import de.hda.fbi.db2.api.Lab02EntityManager;
import de.hda.fbi.db2.stud.entity.Category;
import de.hda.fbi.db2.stud.entity.Question;

import javax.persistence.*;
import javax.persistence.metamodel.Type;

public class Lab02Impl extends Lab02EntityManager {

    @Override
    public void persistData() {

        EntityTransaction tx = null;

            tx = getEntityManager().getTransaction();
            tx.begin();

            //persists our Categories and Questions from our lab01Data Class
            lab01Data.getCategories().forEach(c-> getEntityManager().persist(c));
            lab01Data.getQuestions().forEach(q->getEntityManager().persist(q));

            tx.commit();
            getEntityManager().close();

    }

    @Override
    public EntityManager getEntityManager() {
        //Erzeugen eine EntityManagerFactory mit unserer PU vom Docker Container
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("docker-local-postgresPU");
        EntityManager em = emf.createEntityManager();

        return em;
    }
}
