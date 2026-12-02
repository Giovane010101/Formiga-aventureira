import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Cupcake extends Actor {
    private long startTime;  // Armazena o tempo de criação do cupcake em milissegundos
    private boolean trocouImagem = false;  // Indica se a imagem já foi trocada
    private GreenfootSound somPeido;  // Som ao não pegar o cupcake
    private GreenfootSound somColeta;  // Som ao pegar o cupcake
    private boolean tocado = false;  // Indica se o cupcake foi tocado pela formiga

    public Cupcake(GreenfootSound somPeido, GreenfootSound somColeta) {
        this.somPeido = somPeido;
        this.somColeta = somColeta;
        startTime = System.currentTimeMillis();
        setImage("cupcake.png");  // Define a imagem inicial do cupcake
    }

    public void act() {
    long elapsedTime = System.currentTimeMillis() - startTime; // Tempo decorrido em milissegundos

    // Verifica se o cupcake foi tocado pela formiga
    if (isTouching(Formiga.class) && !tocado) {
        somColeta.play();  // Toca o som de coleta
        tocado = true;  // Garante que o som seja tocado apenas uma vez

        Greenfoot.delay(5);  // Pausa o jogo por 5 ciclos para o som terminar (ajuste conforme necessário)
        ((MyWorld) getWorld()).addPoints(3);  // Adiciona pontos
        getWorld().removeObject(this);  // Remove o cupcake
        return;
    }

    // Troca a imagem para "podre.png" quando faltarem 2 segundos (tempo total - 2000 ms)
    if (!trocouImagem && elapsedTime >= 1000) {
        setImage("podre.png");
        trocouImagem = true;
    }

    // Remove o cupcake após 3 segundos (3000 milissegundos)
    if (elapsedTime >= 3000 && !tocado) {
        somPeido.play();  // Toca o som de falha ao não pegar o cupcake
        getWorld().removeObject(this);
    }
}

}
