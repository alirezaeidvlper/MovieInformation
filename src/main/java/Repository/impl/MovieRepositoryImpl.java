package Repository.impl;

import Repository.MovieRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.EntityTransaction;
import models.Movie;
import util.EntityManagerProvider;

import java.util.List;
import java.util.Optional;

public class MovieRepositoryImpl implements MovieRepository {

    private final EntityManagerProvider emp;

    public MovieRepositoryImpl(EntityManagerProvider emp) {
        this.emp = emp;
    }

    @Override
    public void save(Movie movie) {

        EntityManager entityManager = emp.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.persist(movie);
            transaction.commit();

        } catch (Exception e) {
            transaction.rollback();
        } finally {
            entityManager.close();
        }
    }

    @Override
    public void update(Movie movie) {
        EntityManager entityManager = emp.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();
        try {
            transaction.begin();
            Optional<Movie> foundedMovie = findById(movie.getId());
            if (foundedMovie.isPresent()) {
                entityManager.merge(movie);
                transaction.commit();
            } else
                throw new EntityNotFoundException();
        } catch (Exception e) {
            transaction.rollback();
        } finally {
            entityManager.close();
        }
    }

    @Override
    public void updateTitleById(Long id, String title) {

    }

    @Override
    public void updateRatingById(Long id, Integer rating) {

    }

    @Override
    public void removeById(Long id) {
        EntityManager entityManager = emp.getEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            Movie movie = entityManager.find(Movie.class, id);
            if (movie != null) {
                transaction.begin();
                entityManager.remove(movie);
                transaction.commit();
            } else
                throw new EntityNotFoundException();

        } catch (Exception e) {
            transaction.rollback();

        } finally {
            entityManager.close();

        }
    }


    @Override
    public Optional<Movie> findById(Long id) {
        try {

            return Optional.ofNullable(emp.getEntityManager().find(Movie.class, id));

        } catch (Exception e) {
            return Optional.empty();
        }
    }


    @Override
    public List<Movie> findAll() {
        List<Movie> selectMFromMovieM = EntityManagerProvider.getEntityManager()
                .createQuery("select m from Movie m ", Movie.class).getResultList();

        return selectMFromMovieM;

    }
}
