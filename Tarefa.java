package main1.pkg9;


public class Tarefa {
    String nome;
    String propriedade;
    boolean concluida;

    public Tarefa(String nome, String propriedade) {
        this.nome = nome;
        this.propriedade = propriedade;
        this.concluida = false;   
    }

   //Metodo para concluir a tarefa
    void concluir() {
        this.concluida = true;
    }

   void mostrartarefa(){
       System.out.println("Tarefa:" + nome + "| propriedade:" + propriedade + " | cocluida: " + (concluida? "Sim" : "não"));
   }
}