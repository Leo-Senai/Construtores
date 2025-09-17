package Construtores;

public class ConstrutorConsulta {
	public static void main(String[] args) {
		Consulta consulta1 = new Consulta(" 22/04 ");
		Consulta consulta2 = new Consulta(" 22/04 " + " João ");
		Consulta consulta3 = new Consulta(" 22/04 " + " João " + " Dr.Almi r");

		System.out.println(consulta1.getData());
		System.out.println(consulta2.getData() + consulta2.getNomePcnte());
		System.out.println(consulta3.getData()  + consulta3.getNomePcnte() +  consulta3.getNomeDents());
	}
}
