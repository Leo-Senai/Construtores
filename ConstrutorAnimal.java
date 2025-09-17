package Construtores;

public class ConstrutorAnimal {
public static void main(String[] args) {
	Animal animal1= new Animal(120);
	Animal animal2= new Animal("Branco");
	Animal animal3= new Animal( 120 + " Branco");
	
	

     System.out.println(animal1.getTamanho());
	System.out.println(animal2.getCor());
	System.out.println(animal3.getTamanho() + animal3.getCor());
	}
}

