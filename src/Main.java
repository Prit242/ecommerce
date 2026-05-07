import java.util.ArrayList;
import java.util.Scanner;
class product{
    int id;
    String name;
    int price;
    int quantity;
    public product(int id, String name, int price,int quantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
class shoppingcart {
    ArrayList<String> products = new ArrayList<>();
    public void add(String name){
        products.add(name);
    }
    public void dis(){
        System.out.println(products);
    }
}
class order extends shoppingcart{
    int totalprice;
    public void total(product[] items){
        totalprice = 0;
        for(int i=0; i<items.length; i++){
            totalprice += items[i].price * items[i].quantity;
        }
        System.out.println("Total Price: " + totalprice);
    }
    String[] code={"erp","discount10"};
    public void discount(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Discount Code");
        String cd = sc.next();
        boolean validCode = false;
        for(String i : code){
            if(cd.equals(i)){
                totalprice = totalprice - (totalprice * 10 / 100);
                System.out.println("Discount Applied. New Total Price: " + totalprice);
                validCode = true;
                break;
            }
        }
        if(!validCode){
            System.out.println("Invalid Discount Code");
        }
    }
}
class paymentprocessor{
    public void paymentway(){
        System.out.println("Select Payment Method: 1. Credit Card 2. Phone Pay 3. Crypto");
        Scanner sc=new Scanner(System.in);
        int w = sc.nextInt();
        if(w == 1){
            System.out.println("Credit Card");
        }
        else if(w == 2){
            System.out.println("Phone Pay");
        }
        else if(w == 3){
            System.out.println("Crypto");
        }
        else{
            System.out.println("Invalid Payment Method");
        }
    }
}
class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of products");
        int r = sc.nextInt();
        product pa[] = new product[r];
        for(int i=0; i<r; i++){
            System.out.println("Enter Product ID");
            int id = sc.nextInt();
            System.out.println("Enter Product Name");
            String name = sc.next();
            System.out.println("Enter Product Price");
            int price = sc.nextInt();
            System.out.println("Enter Product Quantity");
            int quantity = sc.nextInt();
            pa[i] = new product(id, name, price, quantity);
        }
        for(int i=0; i<r; i++){
            System.out.println("Product ID: " + pa[i].id);
            System.out.println("Product Name: " + pa[i].name);
            System.out.println("Product Price: " + pa[i].price);
            System.out.println("Product Quantity: " + pa[i].quantity);
        }
        shoppingcart cart = new shoppingcart();
        for(int i=0; i<r; i++){
            cart.add(pa[i].name);
        }
        cart.dis();
        order o1 = new order();
        o1.total(pa);
        o1.discount();
        paymentprocessor pp = new paymentprocessor();
        pp.paymentway();
    }
}
