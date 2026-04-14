import java.util.Arrays;

public class Store {
    private User[] user;
    private Media[] media;

    public Store() {
    }

    public Store(User[] user, Media[] media) {
        this.user = user;
        this.media = media;
    }

    public User[] getUser() {
        return user;
    }

    public Media[] getMedia() {
        return media;
    }

    public void setUser(User[] user) {
        this.user = user;
    }

    public void setMedia(Media[] media) {
        this.media = media;
    }
    public  void addUser(User user){
        User[] temArr= Arrays.copyOf(this.user, this.user.length+1);;
        temArr[this.user.length+1]=user;
        this.user=temArr;
    }

    public User[] displayUsers (){
        return user;
    }
    public void addMedia(Media media){
        Media[] temArr= Arrays.copyOf(this.media, this.media.length+1);
        temArr[this.media.length+1]=media;
        this.media=temArr;
    }
    public Media[] displayMedias() {
        return media;
    }
    public  Book serchBook(String title){
        for (Media m :media){
            if(m.getTitle().equals(title)){
                return (Book) m;
            }
        } System.out.println("there is nothing ");
        return null;

    }


}
