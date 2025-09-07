package org.jsp.hibernatetemplatehomework.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;


@Entity
public class FoodOrder {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   @Column(nullable = false)
   private String food_item;
   @Column(nullable = false)
   private double cost;
   @Column(nullable = false)
   private int ordered_time;
   @Column(nullable = false)
   private int delivery_time;
   @Column(nullable = false)
   private String address;
   
}
