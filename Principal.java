import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Principal {

    // Formatador de data: dd/MM/yyyy
    public static final DateTimeFormatter FORMATADOR_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Formatador de número no padrão brasileiro
    public static final NumberFormat FORMATADOR_MOEDA = NumberFormat.getNumberInstance(new Locale("pt", "BR"));

    public static void main(String[] args) {

        // Configura 2 casas decimais
        FORMATADOR_MOEDA.setMinimumFractionDigits(2);
        FORMATADOR_MOEDA.setMaximumFractionDigits(2);

        // 3.1 – Inserir todos os funcionários
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 9), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

        // 3.2 – Remover o funcionário “João” da lista
        funcionarios.removeIf(funcionario -> funcionario.getNome().equals("João"));

        // 3.3 – Imprimir todos os funcionários
        System.out.println("=========== 3.3 - LISTA DE FUNCIONÁRIOS ===========");
        imprimirFuncionarios(funcionarios);

        // 3.4 – Aplicar 10% de aumento
        for (Funcionario funcionario : funcionarios) {
            BigDecimal aumento = funcionario.getSalario().multiply(new BigDecimal("0.10"));
            BigDecimal novoSalario = funcionario.getSalario().add(aumento);
            funcionario.setSalario(novoSalario);
        }

        System.out.println("\n=========== 3.4 - FUNCIONÁRIOS COM 10% DE AUMENTO ===========");
        imprimirFuncionarios(funcionarios);

        // 3.5 – Agrupar por função em um MAP
        Map<String, List<Funcionario>> funcionariosPorFuncao = new HashMap<>();

        for (Funcionario funcionario : funcionarios) {
            String funcao = funcionario.getFuncao();

            if (!funcionariosPorFuncao.containsKey(funcao)) {
                funcionariosPorFuncao.put(funcao, new ArrayList<>());
            }

            funcionariosPorFuncao.get(funcao).add(funcionario);
        }

        // 3.6 – Imprimir os funcionários agrupados por função
        System.out.println("\n=========== 3.6 - FUNCIONÁRIOS AGRUPADOS POR FUNÇÃO ===========");
        for (String funcao : funcionariosPorFuncao.keySet()) {
            System.out.println("\nFunção: " + funcao);
            imprimirFuncionarios(funcionariosPorFuncao.get(funcao));
        }

        // 3.8 – Aniversariantes dos meses 10 e 12
        System.out.println("\n=========== 3.8 - ANIVERSARIANTES DOS MESES 10 E 12 ===========");
        for (Funcionario funcionario : funcionarios) {
            int mes = funcionario.getDataNascimento().getMonthValue();
            if (mes == 10 || mes == 12) {
                imprimirFuncionario(funcionario);
            }
        }

        // 3.9 – Funcionário com maior idade
        Funcionario maisVelho = funcionarios.get(0);

        for (Funcionario funcionario : funcionarios) {
            if (funcionario.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
                maisVelho = funcionario;
            }
        }

        int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();

        System.out.println("\n=========== 3.9 - FUNCIONÁRIO COM MAIOR IDADE ===========");
        System.out.println("Nome: " + maisVelho.getNome() + " | Idade: " + idade + " anos");

        // 3.10 – Lista em ordem alfabética
        funcionarios.sort(Comparator.comparing(Funcionario::getNome));

        System.out.println("\n=========== 3.10 - FUNCIONÁRIOS EM ORDEM ALFABÉTICA ===========");
        imprimirFuncionarios(funcionarios);

        // 3.11 – Total dos salários
        BigDecimal totalSalarios = BigDecimal.ZERO;

        for (Funcionario funcionario : funcionarios) {
            totalSalarios = totalSalarios.add(funcionario.getSalario());
        }

        System.out.println("\n=========== 3.11 - TOTAL DOS SALÁRIOS ===========");
        System.out.println("Total dos salários: R$ " + formatarNumero(totalSalarios));

        // 3.12 – Quantos salários mínimos cada funcionário ganha
        BigDecimal salarioMinimo = new BigDecimal("1212.00");

        System.out.println("\n=========== 3.12 - QUANTIDADE DE SALÁRIOS MÍNIMOS ===========");
        for (Funcionario funcionario : funcionarios) {
            BigDecimal quantidadeSalariosMinimos = funcionario.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);

            System.out.println(funcionario.getNome() + " ganha " + formatarNumero(quantidadeSalariosMinimos) + " salários mínimos");
        }
    }

    // Método para imprimir uma lista de funcionários
    public static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        for (Funcionario funcionario : funcionarios) {
            imprimirFuncionario(funcionario);
        }
    }

    // Método para imprimir um funcionário
    public static void imprimirFuncionario(Funcionario funcionario) {
        System.out.println(
                "Nome: " + funcionario.getNome()
                        + " | Data Nascimento: " + funcionario.getDataNascimento().format(FORMATADOR_DATA)
                        + " | Salário: R$ " + formatarNumero(funcionario.getSalario())
                        + " | Função: " + funcionario.getFuncao()
        );
    }

    // Método para formatar números no padrão brasileiro
    public static String formatarNumero(BigDecimal valor) {
        return FORMATADOR_MOEDA.format(valor);
    }
}