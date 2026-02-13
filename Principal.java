package Principal;

import Controlador.Cejercicioclase01_b;
import Controlador.Cejercicioclase02;

public class Principal {

	public static void main(String[] args) {

		//Cejercicioclase01_b controlador;
		Cejercicioclase02 controlador;
		try {

			//controlador = new Cejercicioclase01_b();
			controlador = new Cejercicioclase02();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
