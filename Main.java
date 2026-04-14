
public class Main {
    public static void main(String[] args) {
        Review[] reviews1 ={new Review("momo",5,"good"),new Review("ahmed",2,"ok"),new Review("soso",4,"ok")};
        Review[] reviews2 ={new Review("momo",5,"good"),new Review("ahmed",3,"ok"),new Review("soso",5,"ok")};
        Review[] reviews3 ={new Review("momo",7,"good"),new Review("ahmed",5,"ok"),new Review("soso",2,"bad")};

        Book book = new Book("go","lolo","1234",34,4,reviews1);
        Novel novel = new Novel("BOO","mohammed","1267",120,7,reviews2,"horror");
        AcademicBook academicBook= new AcademicBook("MATH math","mohammed","1767",220,2,reviews3,"Math");
        Music music = new Music("let go ", "gigi ","2356",6,"momo");
        Movie movie=new Movie("frozen","josh","1567",30,140);

        Store store = new Store();

        Media [] media= {book, novel,academicBook,music,movie};
        store.setMedia(media);
        Media [] mediaUser1 ={book,novel};
        Media [] shopingCartUser1 ={music};
        User user1 = new User("mohamed","mohammed@gmail.com",mediaUser1,shopingCartUser1);
        user1.addToCart(academicBook);
        for (Media m :user1.getShoppingCart()) {
            System.out.println(m.toString());
        }
        System.out.println("-----------");
        user1.removeFromCart(academicBook);
        for (Media m :user1.getShoppingCart()) {
            System.out.println(m.toString());
        }
        user1.checkOut();
        System.out.println("-----------");
        for (Media m :user1.getPurchaseMediaList()){
            System.out.println(m.toString());
        }
        System.out.println("-----------");
        book.addReview(new Review("sara",8," goodish"));
        System.out.println(book.getTitle()+"  rating is "+book.getAverageRating());
        System.out.println("-----------");
        System.out.println(novel.getTitle()+"  rating is "+novel.getAverageRating());
        System.out.println("-----------");
        System.out.println(academicBook.getTitle()+"  rating is "+academicBook.getAverageRating());


    }
}