package com.example.demo;
public class Main{
public static void main(String args[]){
NotificationService notification = new EmailService();//change here
OrderService order = new OrderService(notification);
order.placeOrder();
}
}
