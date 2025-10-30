package controller;

import dao.*;
import model.*;
import java.sql.Date;
import java.sql.Time;
import java.util.Scanner;

public class SistemaController {
    private final UserDAO userDAO = new UserDAO();
    private final SalaDAO salaDAO = new SalaDAO();
    private final ReservaDAO reservaDAO = new ReservaDAO();

    public void iniciar() {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU DE RESERVAS ===");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Cadastrar sala");
            System.out.println("3 - Fazer reserva");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    userDAO.cadastrar(new User(nome, email));
                }
                case 2 -> {
                    System.out.print("Número da sala: ");
                    int numero = sc.nextInt();
                    salaDAO.cadastrar(new Sala(numero));
                }
                case 3 -> {
                    System.out.print("Data (AAAA-MM-DD): ");
                    Date data = Date.valueOf(sc.next());
                    System.out.print("Hora início (HH:MM:SS): ");
                    Time inicio = Time.valueOf(sc.next());
                    System.out.print("Hora fim (HH:MM:SS): ");
                    Time fim = Time.valueOf(sc.next());
                    System.out.print("ID da sala: ");
                    int salaId = sc.nextInt();
                    System.out.print("ID do usuário: ");
                    int userId = sc.nextInt();

                    reservaDAO.cadastrar(new Reserva(data, inicio, fim, salaId, userId));
                }
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }
}


