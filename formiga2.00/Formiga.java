import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class formigar here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Formiga extends Actor
{
    private int coracoes = 3;  // Número inicial de corações
    public void act()
    {
        
    
        if (Greenfoot.isKeyDown("down")) {
            move(-5);
        }
        if (Greenfoot.isKeyDown("up")) {
            move(5);
        }
        if (Greenfoot.isKeyDown("left")) {
            turn(-5);
        }
        if (Greenfoot.isKeyDown("right")) {
            turn(5);
        }
        if (Greenfoot.isKeyDown("s")) {
            move(-5);
        }
        if (Greenfoot.isKeyDown("w")) {
            move(5);
        }
        if (Greenfoot.isKeyDown("a")) {
            turn(-5);
        }
        if (Greenfoot.isKeyDown("d")) {
            turn(5);
        }

        // Verifica se a formiga está tocando o cupcake
        if (isTouching(Cupcake.class)) {
            removeTouching(Cupcake.class);  // Remove o cupcake da tela
            ((MyWorld) getWorld()).addPoints(3);  // Adiciona 3 pontos no mundo
             // Aumenta o tempo em 10 segundos no cronômetro
    ((MyWorld) getWorld()).getCronometro().aumentarTempo(5);
        }
        
        // Verifica se a formiga está tocando no Sal
        if (isTouching(Sal.class)) {
            removeTouching(Sal.class);  // Remove o Sal
            perderCoracao();  // Perde um coração
        }
        
    }

    private void perderCoracao() {
        coracoes--;  // Reduz um coração
        
        // Atualiza os corações no mundo
        ((MyWorld) getWorld()).atualizarCoracoes(3 - coracoes);

        if (coracoes <= 0) {
            ((MyWorld) getWorld()).fimDeJogo();  // Termina o jogo se corações acabarem
        
        }
    }
}

