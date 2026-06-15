import com.sun.jna.Library;
import com.sun.jna.Native;
import java.util.Scanner;
import java.util.Locale;

public class Main {

    static {
        Locale.setDefault(Locale.US);
    }

    // Interface JNA para a DLL da impressora
    public interface ImpressoraDLL extends Library {
        ImpressoraDLL INSTANCE = (ImpressoraDLL) Native.load(
                "C:\\Users\\henrique\\Downloads\\Java-Aluno Graduacao (1)\\Java-Aluno Graduacao\\E1_Impressora01.dll",
                ImpressoraDLL.class
        );

        int AbreConexaoImpressora(int tipo, String modelo, String conexao, int param);
        int FechaConexaoImpressora();
        int ImpressaoTexto(String dados, int posicao, int estilo, int tamanho);
        int Corte(int avanco);
        int ImpressaoQRCode(String dados, int tamanho, int nivelCorrecao);
        int ImpressaoCodigoBarras(int tipo, String dados, int altura, int largida, int HRI);
        int AvancaPapel(int linhas);
        int StatusImpressora(int param);
        int AbreGavetaElgin();
        int AbreGaveta(int pino, int ti, int tf);
        int SinalSonoro(int qtd, int tempoInicio, int tempoFim);
        int ModoPagina();
        int LimpaBufferModoPagina();
        int ImprimeModoPagina();
        int ModoPadrao();
        int PosicaoImpressaoHorizontal(int posicao);
        int PosicaoImpressaoVertical(int posicao);
        int ImprimeXMLSAT(String dados, int param);
        int ImprimeXMLCancelamentoSAT(String dados, String assQRCode, int param);
    }

    private static final Scanner scanner = new Scanner(System.in);
    private static boolean conexaoAberta = false;
    private static int tipo;
    private static String modelo;
    private static String conexaoStr;
    private static int parametro;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n*************************************************");
            System.out.println("*************** MENU IMPRESSORA *****************");
            System.out.println("*************************************************");
            System.out.println("1  - Configurar Conexão");
            System.out.println("2  - Abrir Conexão");
            System.out.println("3  - Impressão de Texto");
            System.out.println("4  - Impressão de QR Code");
            System.out.println("5  - Impressão de Código de Barras");
            System.out.println("6  - Impressão XML SAT");
            System.out.println("7  - Impressão XML Cancelamento SAT");
            System.out.println("8  - Abrir Gaveta Elgin");
            System.out.println("9  - Abrir Gaveta");
            System.out.println("10 - Sinal Sonoro");
            System.out.println("0  - Fechar Conexão e Sair");
            System.out.print("\nDigite a opção desejada: ");

            String escolha = scanner.nextLine();

            if (escolha.equals("0")) {
                fecharConexao();
                System.out.println("Fechando aplicação...");
                break;
            }

            switch (escolha) {
                case "1" -> configurarConexao();
                case "2" -> abrirConexao();
                case "3" -> {
                    impressaoTexto();
                    ImpressoraDLL.INSTANCE.Corte(5);
                }
                case "4" -> {
                    impressaoQRCode();
                    ImpressoraDLL.INSTANCE.Corte(5);
                }
                case "5" -> {
                    impressaoCodigoBarras();
                    ImpressoraDLL.INSTANCE.Corte(5);
                }
                case "6" -> {
                    impressaoXMLSAT();
                    ImpressoraDLL.INSTANCE.Corte(5);
                }
                case "7" -> {
                    imprimeXMLCancelamentoSAT();
                    ImpressoraDLL.INSTANCE.Corte(5);
                }
                case "8" -> abreGavetaElgin();
                case "9" -> abreGaveta();
                case "10" -> sinalSonoro();
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    // ==================== MÉTODOS ====================

    private static void configurarConexao() {
        System.out.print("Digite o tipo (ex: 1): ");
        tipo = Integer.parseInt(scanner.nextLine());

        System.out.print("Digite o modelo: ");
        modelo = scanner.nextLine();

        System.out.print("Digite a conexão: ");
        conexaoStr = scanner.nextLine();

        System.out.print("Digite o parâmetro: ");
        parametro = Integer.parseInt(scanner.nextLine());

        System.out.println("Configuração salva com sucesso!");
    }

    private static void abrirConexao() {
        if (!conexaoAberta) {
            int retorno = ImpressoraDLL.INSTANCE.AbreConexaoImpressora(tipo, modelo, conexaoStr, parametro);
            if (retorno == 0) {
                conexaoAberta = true;
                System.out.println("Conexão aberta com sucesso!");
            } else {
                System.out.println("Erro ao abrir conexão. Código: " + retorno);
            }
        } else {
            System.out.println("Conexão já está aberta.");
        }
    }

    private static void fecharConexao() {
        if (conexaoAberta) {
            int retorno = ImpressoraDLL.INSTANCE.FechaConexaoImpressora();
            if (retorno == 0) {
                conexaoAberta = false;
                System.out.println("Conexão fechada com sucesso!");
            } else {
                System.out.println("Erro ao fechar conexão. Código: " + retorno);
            }
        } else {
            System.out.println("Conexão já está fechada.");
        }
    }

    private static void impressaoTexto() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão primeiro!");
            return;
        }
        System.out.print("Digite o texto para imprimir: ");
        String texto = scanner.nextLine();
        int resultado = ImpressoraDLL.INSTANCE.ImpressaoTexto(texto, 1, 4, 0);
        System.out.println("Retorno: " + resultado);
    }

    private static void impressaoQRCode() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão primeiro!");
            return;
        }
        int resultado = ImpressoraDLL.INSTANCE.ImpressaoQRCode("Teste de Impressao", 6, 4);
        System.out.println(resultado == 0 ? "QR Code impresso com sucesso!" : "Erro: " + resultado);
    }

    private static void impressaoCodigoBarras() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão primeiro!");
            return;
        }
        int resultado = ImpressoraDLL.INSTANCE.ImpressaoCodigoBarras(8, "{A012345678912", 100, 2, 3);
        System.out.println(resultado == 0 ? "Código de barras impresso!" : "Erro: " + resultado);
    }

    private static void impressaoXMLSAT() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão primeiro!");
            return;
        }
        String dados = "path=C:\\Users\\gomes_joyce\\Downloads\\Java-Aluno Graduacao (1)\\Java-Aluno Graduacao\\XMLSAT.xml";
        int resultado = ImpressoraDLL.INSTANCE.ImprimeXMLSAT(dados, 0);
        System.out.println(resultado == 0 ? "XML SAT impresso!" : "Erro: " + resultado);
    }

    private static void imprimeXMLCancelamentoSAT() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão primeiro!");
            return;
        }
        String dados = "path=C:\\Users\\gomes_joyce\\Downloads\\Java-Aluno Graduacao (1)\\Java-Aluno Graduacao\\CANC_SAT.xml";
        String qrCode = "Q5DLkpdRijIRGY6YSSNsTWK1TztHL1vD0V1Jc4spo/CEUqICEb9SFy82ym8EhBRZjbh3btsZhF+sjHqEMR159i4agru9x6KsepK/q0E2e5xlU5cv3m1woYfgHyOkWDNcSdMsS6bBh2Bpq6s89yJ9Q6qh/J8YHi306ce9Tqb/drKvN2XdE5noRSS32TAWuaQEVd7u+TrvXlOQsE3fHR1D5f1saUwQLPSdIv01NF6Ny7jZwjCwv1uNDgGZONJdlTJ6p0ccqnZvuE70aHOI09elpjEO6Cd+orI7XHHrFCwhFhAcbalc+ZfO5b/+vkyAHS6CYVFCDtYR9Hi5qgdk31v23w==";
        int resultado = ImpressoraDLL.INSTANCE.ImprimeXMLCancelamentoSAT(dados, qrCode, 0);
        System.out.println(resultado == 0 ? "Cancelamento impresso!" : "Erro: " + resultado);
    }

    private static void abreGavetaElgin() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão primeiro!");
            return;
        }
        int resultado = ImpressoraDLL.INSTANCE.AbreGavetaElgin();
        System.out.println(resultado == 0 ? "Gaveta Elgin aberta!" : "Erro: " + resultado);
    }

    private static void abreGaveta() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão primeiro!");
            return;
        }
        int resultado = ImpressoraDLL.INSTANCE.AbreGaveta(1, 5, 10);
        System.out.println(resultado == 0 ? "Gaveta aberta com sucesso!" : "Erro: " + resultado);
    }

    private static void sinalSonoro() {
        if (!conexaoAberta) {
            System.out.println("Abra a conexão primeiro!");
            return;
        }
        int resultado = ImpressoraDLL.INSTANCE.SinalSonoro(4, 5, 5);
        System.out.println("Sinal sonoro executado. Retorno: " + resultado);
    }
}