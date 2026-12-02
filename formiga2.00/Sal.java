import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bomba here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Sal extends Actor
{
     private long startTime;  // Armazena o tempo de criação do cupcake em milissegundos

    public Sal() {
        startTime = System.currentTimeMillis();
    }

    public void act() {
        // Verifica se já passaram 3 segundos (3000 milissegundos)
        if (System.currentTimeMillis() - startTime >= 3000) {
            getWorld().removeObject(this);  // Remove o cupcake após 3 segundos
        }
    }
}
