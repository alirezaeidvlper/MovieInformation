package Repository;

import models.Movie;

import java.util.List;
import java.util.Optional;


public interface MovieRepository {

    void save(Movie movie);

    void update(Movie movie);

    void updateTitleById(Long id, String title);

    void updateRatingById(Long id, Integer rating);

    void removeById(Long id);

    Optional<Movie> findById(Long id);

    List<Movie> findAll();
}
