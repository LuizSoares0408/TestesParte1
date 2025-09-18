import java.util.Arrays;
import java.util.List;

import org.junit.Assert;
import org.junit.Test;

public class Teste {
	
	@Test
	public void deveRetornarSomenteMulheres() {
		List<String> listaDeTeste = Arrays.asList("Maria-F", "João-M", "Ana-F", "Pedro-M", "Fernanda-F");

		List<String> listaFiltrada = Pessoa.listaLambda(listaDeTeste);
		
		List<String> listaEsperada = Arrays.asList("Maria-F", "Ana-F", "Fernanda-F");
		
		Assert.assertEquals(listaEsperada, listaFiltrada);
	}
}
