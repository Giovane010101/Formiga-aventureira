import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Cronometro here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cronometro extends Actor
{
     private int tempoRestante; // Tempo restante em segundos

    public Cronometro(int tempoInicial) {
        this.tempoRestante = tempoInicial;
        atualizarImagem(); // Atualiza a imagem inicial do cronômetro
    }

    public void diminuirTempo() {
        if (tempoRestante > 0) {
            tempoRestante--; // Reduz o tempo em 1 segundo
            atualizarImagem();
        }
    }

    public int getTempoRestante() {
        return tempoRestante;
    }

    private void atualizarImagem() {
        setImage(new GreenfootImage("Tempo: " + tempoRestante, 24, Color.WHITE, new Color(0, 0, 0, 0)));
    }
    public void aumentarTempo(int segundos) {
    tempoRestante += segundos;
    atualizarImagem(); // Atualiza a imagem com o novo tempo
}

}

