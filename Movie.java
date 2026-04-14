import java.util.ArrayList;
import java.util.Arrays;

public class Movie extends Media{
private int duration ;

    public Movie() {
    }

    public Movie(int duration) {
        this.duration = duration;
    }

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
    public void watch(User user){
        Media[] PurchaseMediaList= user.getPurchaseMediaList();
        Media[] tmp = Arrays.copyOf(PurchaseMediaList , PurchaseMediaList.length+1);
        tmp[PurchaseMediaList.length]=this;
        user.setPurchaseMediaList(tmp);


    }
    public ArrayList<Movie> recommendSimilarMovies(ArrayList<Movie> movieCatalog){
        ArrayList<Movie> rec = new ArrayList<Movie>();
        for (Movie m:movieCatalog) {
            if (m.getAuteur().equals(this.getAuteur()))
            {
                rec.add(m);
            }
        }
        return rec;
    }
    public  String getMediaType(){
        if (duration>=120){
            return "Long Movie";
        }else  return  "Movie";
    }
    public String toString (){
        return getTitle()+"directed  by "+getAuteur()+" Price :"+getPrice()+" the duration of the movie is "+duration;
    }
}
