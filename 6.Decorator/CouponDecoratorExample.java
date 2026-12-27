// <<Int>>                       <abs class>
// Product  <----- has-a ------   Decorator
// cost()  <----- is-a -------          ▲
//   ▲                                  │
//   │                                  │
//   │                                  │
// implements                          extends
//   │                            ┌─────┴─────┐
//   │                            │           │
// BaseProduct                   dec1       dec2



// 1. Abstract Decorator class will have a reference of interface(Product) named as baseProduct + constructor which also takes the base interface as an input
// 2. Concrete Decorators will have constructor which takes the base interface as the input and does super(interface)  +  cost calculation me use baseProduct.cost() + 100 like that 


interface Product{
    int cost();
 }
 
 class BaseProduct implements Product{
     public int cost(){
         return 100;
     } 
 }
 
 abstract class CouponDecorator implements Product{
     Product baseProduct;                  // baseProduct comes from here the abstract decorator
 
     CouponDecorator(Product product){
         baseProduct = product;
     }
 }
 
 
 class Coupon1 extends CouponDecorator{
 
     public Coupon1(Product product){
         super(product);
     }
 
     public int cost(){
         return baseProduct.cost() - 100; // baseProduct.cost() ko use kiya he 
     }
 
 }
 
 class Coupon2 extends CouponDecorator{
 
     public Coupon2(Product product){
         super(product);
     }
 
     public int cost(){
         return baseProduct.cost() - 60; // baseProduct.cost() ko use kiya he 
     }
 }
 
 
 public class CouponDecoratorExample{
     public static void main(String[] args) {
         Product product = new Coupon2 ((new Coupon1(new BaseProduct())));
         System.out.println(product.cost());
     }
 }