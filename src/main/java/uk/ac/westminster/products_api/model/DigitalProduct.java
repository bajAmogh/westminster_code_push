package uk.ac.westminster.products_api.model;

public class DigitalProduct extends Product implements Discountable {

    private String downloadUrl;
    private double fileSizeMB;
    private double discountedPrice;

    public DigitalProduct (Long id, String name, double price, String downloadUrl, double fileSizeMB){
        super(id, name, price);
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    public DigitalProduct(){}

    public String getDownloadUrl(){
        return downloadUrl;
    }

    public double getFileSizeMB(){
        return fileSizeMB;
    }

    @Override
    public String getSummary(){
        return "Product: "+ getName() + " Price: "+ getPrice() + " Download URL: "+ downloadUrl;
    }

    @Override
    public void applyDiscount(double rate) {
        discountedPrice = getPrice()*(1-rate);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
