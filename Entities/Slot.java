package Entities;

public class Slot {
    private String code;
    private Product product;
    private int quantity;
    public Slot(String code, Product product, int quantity){
        this.code = code;
        this.product = product;
        this.quantity = quantity;
    }

    public String getCode(){
        return code;
    }

    public Product getProduct(){
        return product;
    }

    public void setProduct(Product product){
        this.product = product;
    }

    public int getQuantity(){
        return quantity;
    }

    public void setQuantity(int quantity){
        this.quantity = quantity;
    }

    public void decreaseQuantity(){
        if (quantity > 0) {
            quantity--;
        }
    }
}
