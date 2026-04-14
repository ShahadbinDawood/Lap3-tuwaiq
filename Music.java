import java.util.ArrayList;
import java.util.Arrays;

public class Music extends Media{
    private String artist;

    public Music() {
    }

    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public Music(String artist) {
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
    public  void listen(User user){
        Media[] PurchaseMediaList= user.getPurchaseMediaList();
        Media[] tmp = Arrays.copyOf(PurchaseMediaList , PurchaseMediaList.length+1);
        tmp[PurchaseMediaList.length]=this;
        user.setPurchaseMediaList(tmp);
    }
    public ArrayList<Music> generatePlayList(ArrayList<Music> musicCatalog){
        ArrayList<Music> rec = new ArrayList<Music>();
        for (Music m:musicCatalog) {
            if (m.getAuteur().equals(this.getAuteur())||m.getArtist().equals(this.getArtist()))
            {
                rec.add(m);
            }
        }
        return rec;
    }
    public String getMediaType(){
        if(getPrice()>=10){
            return "Premium Music";
        }else return "Music";
    }
    public String toString (){
        return getTitle()+" the Artist is "+artist+" Price :"+getPrice();
    }

}
