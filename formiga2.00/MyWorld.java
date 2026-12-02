import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class MyWorld extends World {
    private Cronometro cronometro;
    private int cupcakeTimer = 0;  // Contador para controlar o tempo de criação do cupcake
    private Score score;  // Objeto para exibir a pontuação
    private boolean jogoAtivo = false;  // Variável para controlar o estado do jogo (inativo no início)
    private boolean telaInicialAtiva = true; // Define se a tela inicial está ativa
    private Coracao[] coracoes;  // Array para armazenar os corações
    private Formiga formiga;  // Referência para a formiga
    private GreenfootSound musica;  // Música da tela inicial
    
    // Sons do cupcake
    private GreenfootSound somColeta;
    private GreenfootSound somPeido;

    public Cronometro getCronometro() {
        return cronometro;
    }

    public MyWorld() {    
        super(600, 400, 1); 
        
        // Define a imagem da tela inicial
        setBackground("formigaCapa.png");  

        // Música da tela inicial
        musica = new GreenfootSound("Formiguinha.mp3");
        musica.playLoop();

        // Carregar sons dos cupcakes
        somColeta = new GreenfootSound("comendo.mp3");
        somPeido = new GreenfootSound("estragou.mp3");
    }

    public void act() {
        if (telaInicialAtiva) {
            // Verifica se o jogador pressionou ENTER ou START no gamepad
            if (Greenfoot.isKeyDown("enter"))  {
                iniciarJogo();
            }
        } else if (jogoAtivo) {
            cupcakeTimer++;

            // Diminui o tempo do cronômetro a cada 1 segundo (aproximadamente 60 ciclos)
            if (Greenfoot.getRandomNumber(60) == 0) {
                cronometro.diminuirTempo();
                if (cronometro.getTempoRestante() <= 0) {
                    fimDeJogo();
                }
            }

            // Cria cupcakes a cada 3 segundos (180 ciclos)
            if (cupcakeTimer >= 180) {
                int x = Greenfoot.getRandomNumber(getWidth());
                int y = Greenfoot.getRandomNumber(getHeight());
                addObject(new Cupcake(somPeido, somColeta), x, y);
                cupcakeTimer = 0;
            }

            // Criação aleatória de bombas
            if (Greenfoot.getRandomNumber(300) < 1) {
                int x = Greenfoot.getRandomNumber(getWidth());
                int y = Greenfoot.getRandomNumber(getHeight());
                addObject(new Sal(), x, y);
            }
        }
    }

    private void iniciarJogo() {
        telaInicialAtiva = false;  // Desativa a tela inicial
        jogoAtivo = true;  // Ativa o jogo

        // Para a música da tela inicial
        musica.stop();

        // Muda o fundo para o jogo
        setBackground("chao.png");

        // Adiciona elementos do jogo
        score = new Score();
        addObject(score, 70, 30);

        formiga = new Formiga();
        addObject(formiga, 300, 200);

        coracoes = new Coracao[3];
        adicionarCoracoes();

        cronometro = new Cronometro(30);
        addObject(cronometro, getWidth() / 2, 20);
    }

    private void adicionarCoracoes() {
        // Adiciona os corações no canto superior direito
        for (int i = 0; i < coracoes.length; i++) {
            coracoes[i] = new Coracao();
            addObject(coracoes[i], getWidth() - 30 - (i * 30), 30);
        }
    }

    public void atualizarCoracoes(int coracoesRestantes) {
        if (coracoesRestantes >= 0 && coracoesRestantes < coracoes.length) {
            removeObject(coracoes[coracoesRestantes]);
        }
    }

    public void addPoints(int pontos) {
        score.addPoints(pontos);
    }

    public void fimDeJogo() {
        jogoAtivo = false;

        GreenfootImage fundoPreto = new GreenfootImage(getWidth(), getHeight());
        fundoPreto.setColor(Color.BLACK);
        fundoPreto.fill();
        setBackground(fundoPreto);

        removeObjects(getObjects(null));
        addObject(new Morte(), getWidth() / 2, getHeight() / 2);
        showText("Pontuação Final: " + score.getPontos(), getWidth() / 2, 30);
    }
}
