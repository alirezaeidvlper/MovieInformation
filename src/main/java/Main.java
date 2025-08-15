import Repository.MovieRepository;
import Repository.impl.MovieRepositoryImpl;
import models.Movie;
import util.EntityManagerProvider;

public class Main {
    public static void main(String[] args) {
        MovieRepository movieRepository = new MovieRepositoryImpl(new EntityManagerProvider());
        Movie movie = new Movie("mordeganMotaharrek", "jafaar", "komediVahshat ", 1996, 10.0);
//        movieRepository.save(movie);

        Movie newMovie = new Movie(1L, "mordeganMotaharrek", "AliRezaei", "komediVahshat ", 1996, 10.0);

//        movieRepository.update(newMovie);


        System.out.println("*****************************************************");

//        List<Movie> all = movieRepository.findAll();
//        System.out.println(all.toString());

        movieRepository.removeById(1L);


    }
}
