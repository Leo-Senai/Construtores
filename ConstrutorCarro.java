package Construtores;

public class ConstrutorCarro {
public static void main(String[] args) {
	
	Carro carro1= new Carro("Eth2342e");
	Carro carro2= new Carro(222233);
	Carro carro3= new Carro("Eth2342", 22223);

     System.out.println(carro1.getPlaca());
	System.out.println(carro2.getNumChassi());
	System.out.println(carro3.getPlaca()  + " e "+  carro3.getNumChassi());
	}


}

