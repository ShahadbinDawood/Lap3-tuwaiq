import java.lang.reflect.Array;
import java.util.Arrays;

public class User {
    private String userName ;
    private  String email ;
    private Media[] purchaseMediaList ;
    private Media[] shoppingCart ;

    public User() {
    }

    public User(String userName, String email, Media[] purchaseMediaList, Media[] shoppingCart) {
        this.userName = userName;
        this.email = email;
        this.purchaseMediaList = purchaseMediaList;
        this.shoppingCart = shoppingCart;
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail() {
        return email;
    }

    public Media[] getPurchaseMediaList() {
        return purchaseMediaList;
    }

    public Media[] getShoppingCart() {
        return shoppingCart;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPurchaseMediaList(Media[] purchaseMediaList) {
        this.purchaseMediaList = purchaseMediaList;
    }

    public void setShoppingCart(Media[] shoppingCart) {
        this.shoppingCart = shoppingCart;
    }
    public  void addToCart(Media media){
        Media[] temArr= Arrays.copyOf(shoppingCart,shoppingCart.length+1);;
        temArr[shoppingCart.length]=media;
        shoppingCart=temArr;
    }
    public void  removeFromCart(Media media){
            Media[] temArr=new Media[shoppingCart.length-1];
            for (int i = 0; i < shoppingCart.length; i++) {
                if (shoppingCart[i]==media){
                    continue;
                }
                temArr[i]=shoppingCart[i];
            }
            shoppingCart=temArr;
    }
    public void checkOut() {
        Media[] temArr = new Media[purchaseMediaList.length + shoppingCart.length];
        for (int i = 0; i < purchaseMediaList.length; i++) {
            temArr[i] = purchaseMediaList[i];
        }
        for (int i = 0; i < shoppingCart.length; i++) {
            temArr[purchaseMediaList.length + i] = shoppingCart[i];
            if (shoppingCart[i] instanceof Book) {
                ((Book) shoppingCart[i]).purchase(this);
            }
            purchaseMediaList = temArr;
            shoppingCart = new Media[0];


        }
    }
}
