package Atividades;

public class Atividade8 {

	public static void main(String[] args) {
		int bateria = 100;
		int minutos = 0;

		while (bateria > 0) {
			minutos++;
			bateria -= 7;
			if (bateria < 0)
				bateria = 0;
			System.out.println("Minuto " + minutos + ": Bateria em " + bateria + "%");
		}

		System.out.println("A bateria acabou após " + minutos + " minutos de uso do TikTok");
	}
}
