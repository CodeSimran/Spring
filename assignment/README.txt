# Magical Arena
  This is a simple Java implementation of the Magical Arena game.


## Introduction 
   The Magical Arena is a turn-based battle game where two player engage in combat until one of them loses all their health points.

## Features 
   - Players have attributes such as health, strength and attack.
   - Players take turns attacking and defending using dice rolls.
   - Damage calculation is based on attack and defense rolls.
   - The game ends when one player's health reaches 0.

## Requirements
   - Java Development Kit ( JDK )
   - Eclipse IDE
   - JUnit 4

## Project Structure
   - src/main/java (Main.java) : Contains the main source code files.
   - src/test/java (PlayerTest.java and MagicalArenaTest.java) : Contains the test source code files.
   - pom.xml : Maven Project Configuration file.

## How to Build and Run
    -> To import the project into Eclipse:
    
   1.) Open Eclipse IDE.
   2.) Select "file" -> "Import" -> "Existing Maven Projects".
   3.) Browse to the project directory and select it.
   4.) Click "Finish".


## How to Run
   -- To run the game , follow these steps:
   -- Run  the 'Main.java'(src/main/java) file as a java application to start the game.
   -- Right click on Main.java class => Run as => select Java Application.


## How to Play
   1.) Two Players are created with initial attributes (health , strength and attack).
   2.) Player take turns attacking and defending.
   3.) Each player rolls as a 6-sided die for attack and defense.
   4.) Damage is calculated based on the dice rolls and player attributes.
   5.) The game continues until one player's health reaches 0.


## Unit Tests
   -- Unit tests are provided to ensure the correctness of the code, JUnit 4 and Hamcrest libraries are used for testing.


## Steps to do Unit Testing
   -- Right Click on Testing class Name => Run as => select Junit Test Case => It will show Unit Test Cases. 


