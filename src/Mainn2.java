class Product{
    String name;
    double price;
    int qty;

    double CalculateTotal(){
        return price*qty;
    }
}


public class Mainn2 {
    public static void main(String[] args) {
        Product p1 = new Product();
        p1.name="Dove";
        p1.price=39;
        p1.qty =5;

        double totalAmount=p1.price*p1.qty;
        System.out.println("------------------------");
        System.out.println("Product Name: "+p1.name);
        System.out.println("Product Price: "+p1.price);
        System.out.println("Product Qty: "+p1.qty);
        System.out.println("Net Amount: "+totalAmount);
        System.out.println("------------------------");

        System.out.println(p1.CalculateTotal());
    }
}
