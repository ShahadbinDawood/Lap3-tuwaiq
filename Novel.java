public class Novel extends Book{
    public String genre;

    public Novel(String title, String auteur, String ISBN, double price, int stock, Review[] review, String genre) {
        super(title, auteur, ISBN, price, stock, review);
        this.genre = genre;
    }

    public Novel(int stock, Review[] review, String genre) {
        super(stock, review);
        this.genre = genre;
    }

    public Novel(String genre) {
        this.genre = genre;
    }

    public Novel() {
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
    public String getMediaType(){
        if(isBestSeller()){
            return "Bestselling Novel";
        }else return "Novel";
    }
    public String toString (){
        return super.toString()+"has a stock of "+ getStock() +" and "+ getReview().length+" reviews the genre is :"+genre;
    }
}
