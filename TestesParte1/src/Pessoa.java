import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Pessoa {

    public static void main(String[] args) {
        List<String> nomesComSexo = lista();
        listaLambda(nomesComSexo);
        
    }

    public static List<String> lista() {
        Scanner s = new Scanner(System.in);
        System.out.println("Digite Nome-Sexo separados por vírgula (ex: Maria-F,João-M): ");

        String resposta = s.nextLine();
        String[] vetStr = resposta.split(",");

        List<String> nomes = new ArrayList<>();

        for (String nome : vetStr) {
            nomes.add(nome);
        }
        s.close();
        return nomes;
    }

    public static List<String> listaLambda(List<String> lista) {
        List<String> mulheres = lista.stream()
                .filter(nomesComSexo -> nomesComSexo.contains("-F"))
                .collect(Collectors.toList());

        return mulheres;
    }
}
