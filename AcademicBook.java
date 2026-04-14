public class AcademicBook extends Book{
private String subject ;

    public AcademicBook(String subject) {
        this.subject = subject;
    }

    public AcademicBook(int stock, Review[] review, String subject) {
        super(stock, review);
        this.subject = subject;
    }

    public AcademicBook(String title, String auteur, String ISBN, double price, int stock, Review[] review, String subject) {
        super(title, auteur, ISBN, price, stock, review);
        this.subject = subject;
    }

    public AcademicBook() {
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
    public String getMediaType(){
        if(isBestSeller()){
            return "Bestselling AcademicBook";
        }else return "AcademicBook";
    }
    public String toString (){
        return super.toString()+"has a stock of "+ getStock() +" and "+ getReview().length+" reviews the subject is :"+subject;
    }
}
