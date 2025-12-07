import iPhone.AparelhoTelefonico;
import iPhone.NavegadorInternet;
import iPhone.ReprodutorMusical;

public class IphoneDeAlguem {
    public static void main(String[] args) {

        AparelhoTelefonico meuIphone = new AparelhoTelefonico();
        meuIphone.ligar("986983948");
        meuIphone.atender();
        meuIphone.iniciarCorreioVoz();

        NavegadorInternet meuNavegador = new NavegadorInternet();
        meuNavegador.exibirPagina("www.exemplo.com");
        meuNavegador.adicionarNovaAba();
        meuNavegador.atualizarPagina();

        ReprodutorMusical meuReprodutor = new ReprodutorMusical();
        meuReprodutor.tocar();
        meuReprodutor.selecionarMusica("Minha Música Favorita");
        meuReprodutor.pausar();

    }
};

