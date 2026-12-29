package enums;

public enum Laptop {
    MacBook(2000), Dell(500), HP(700), Lenovo;

    private int price;

    private Laptop(){
        price = 500;
    }

    private Laptop(int price){
        this.price = price;
    }

    public int getPrice(){
        return price;
    }

    public void setPrice(int price){
        this.price = price;
    }
}
