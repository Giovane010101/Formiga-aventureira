import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

public class Score extends Actor
{
    private int pontos;  // Armazena a pontuação

    public Score() {
        pontos = 0;
        atualizarImagem();  // Exibe a pontuação inicial
    }

    public void addPoints(int pontosParaAdicionar) {
        pontos += pontosParaAdicionar;  // Adiciona pontos
        atualizarImagem();  // Atualiza a exibição da pontuação
    }

    public int getPontos() {
        return pontos;  // Retorna a pontuação atual
    }

    private void atualizarImagem() {
        setImage(new GreenfootImage("Pontuação: " + pontos, 24, Color.WHITE, new Color(0, 0, 0, 0)));
    }
}
