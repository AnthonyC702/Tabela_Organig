package main1.pkg9;
import java.util.ArrayList;
import java.util.Scanner;

public class Main19 {

    
    public static void main(String[] args) {
       ArrayList<Tarefa> lista = new ArrayList<>();
       Scanner sc = new Scanner (System.in);
       
       int opcao;
       do{
           System.out.println("\n--- ORGANIZADOR DE TAREFAS---");
           System.out.println("1 - Adicionar tarefa");
           System.out.println("2 - Listar Tarefas");
           System.out.println("3 - Concluir");
           System.out.println("0 - Sair");
           opcao = sc.nextInt();
           sc.nextLine();
           
          if (opcao == 1){
              System.out.println("Digite o nome da Tarefa: ");
              String nome = sc.nextLine();
              
              System.out.println("Defina apropriedade(BAIXA, MÉDIA, ALTA): ");
              String propriedade = sc.nextLine();
              
              lista.add(new Tarefa(nome, propriedade));
              System.out.println("Tarefa adicionada! ");
          }
          else if (opcao == 2){
              System.out.println("\n--- SUAS TAREFAS---");
              for(Tarefa t: lista){
                  t.mostrartarefa();
              }
          }       
          else if (opcao == 3){
              System.out.println("Digite o número da Tarefa a concluir (0 até" + (lista.size()-1) + "):");
              int idx = sc.nextInt();
              if (idx >= 0 && idx < lista.size()){
                  lista.get(idx).concluir();
                  System.out.println("Tarefa concluida! ");
              } else {
                  System.out.println("Número inválido! ");
              }
          }
          else if(opcao != 0){
              System.out.println("Opção inválida, tente novamente! ");
          }
       
       } while (opcao != 0);
       
       sc.close();
        System.out.println("Programa encerrado! ");
    
    }
    
}
