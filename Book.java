import java.util.Arrays;

public class Book extends Media{
    private int stock ;
    private Review[] review;

    public Book() {
    }

    public Book(int stock, Review[] review) {
        this.stock = stock;
        this.review = review;
    }

    public Book(String title, String auteur, String ISBN, double price, int stock, Review[] review) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.review = review;
    }

    public int getStock() {
        return stock;
    }

    public Review[] getReview() {
        return review;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setReview(Review[] review) {
        this.review = review;
    }
    public void addReview(Review r){
        Review[] tmpArr = Arrays.copyOf(review ,review.length+1);
        tmpArr[review.length]=r;
        review=tmpArr;
    }
    public double getAverageRating(){
         double sum=0 ;
        for (int i = 0; i < review.length; i++) {
            sum=+review[i].getRating();
        }
        return sum/review.length;

    }
    public void purchase(User user){
        Media[] PurchaseMediaList= user.getPurchaseMediaList();
        Media[] tmp = Arrays.copyOf(PurchaseMediaList , PurchaseMediaList.length+1);
        tmp[PurchaseMediaList.length]=this;
        user.setPurchaseMediaList(tmp);
        stock--;
    }
    public  boolean isBestSeller(){
    if(getAverageRating()>=4.5){
        return true;
    }else return false ;

    }
    public void  restock(int quantity){
        stock+=quantity;
        System.out.println(getTitle()+" has been restock!");

    }
    public String getMediaType(){
        if(isBestSeller()){
            return "Bestselling Book";
        }else return "Book";
    }
    public String toString (){
        return super.toString()+"has a stock of "+stock+" and "+review.length+" reviews";
    }
}
