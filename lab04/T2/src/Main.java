import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    static Map<Voo, ArrayList<Reserva>> VooComReservas = new HashMap<>();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Digite Opção: ");
            String input = scanner.nextLine().toUpperCase();

            switch (input) {
                case "H":
                    System.out.println("-----------------------------------");
                    System.out.println("OPÇÕES:");
                    System.out.println("-----------------------------------");
                    System.out.println("R - ler ficheiro");
                    System.out.println("P - plano de reservas");
                    System.out.println("S - fazer reserva");
                    System.out.println("C - cancelar reserva");
                    System.out.println("Q - TERMINAR");
                    System.out.println("-----------------------------------");
                    break;
                
                case "R":
                    System.out.println("Digite o nome do ficheiro: ");
                    String filename = scanner.nextLine();
                    File file = new File(filename);

                    GuardarFileInfo(file);
                    break;
                
                case "P":
                    // mostra o plano de reservas num voo
                    System.out.println("Digite o flight_code");
                    String f_code = scanner.nextLine();
                    break;

                case "S":
                    System.out.println("Digite o flight_code classe numero de lugares");
                    String[] reservaInfo = scanner.nextLine().split(" ");
                    if (reservaInfo.length == 3) {
                        String flight_code = reservaInfo[0];
                        String classe = reservaInfo[1];
                        int lugares = Integer.parseInt(reservaInfo[2]);
                        FazerReserva(flight_code, classe, lugares);
                    } else {
                        System.out.println("Formato inválido! Deve ser: flight_code classe numero_lugares");
                    }
                    break;
                    

                case "C":
                    // cancela uma reserva
                    System.out.println("Digite o flight_code classe numero de lugares");
                    String cancelarR = scanner.nextLine();
                    break;
                    
                case "Q":
                    System.exit(0);
                    break;
            
                default:
                    System.out.println("Entrada inválida.");
                    break;
            }
        }
    }

    private static void GuardarFileInfo(File file) {
        try {
            Scanner fileScanner = new Scanner(file);
            Voo voo = null;
            int lugaresExecutivo = 0, lugaresTuristico = 0;
            boolean executivo = true;
            
            // le o ficheiro
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                //System.out.println(line);
                
                // se começar com ":" -> Aviao class
                if (line.startsWith(":")) {
                    String info[] = line.split(":");
                    if (info.length == 2) {
                        executivo = false;
                    } else if (info.length == 3) {
                        if (info[2].contains("x")) {
                            executivo = false; // Só Turística
                        } else {
                            executivo = true; // Executivo + Turística
                        }
                    }
                    
                    
                    // criar objeto aviao, e po-lo no voo
                    // codigo voo = modelo aviao
                    Aviao aviao;
                    if (executivo) {
                        aviao = new Aviao(info[1], info[2], info[3]);
                    } else {
                        aviao = new Aviao(info[1], "", info[2]);
                    }
                    voo = new Voo(info[1], aviao);
                    // hashmap voos com reservas
                    VooComReservas.put(voo, new ArrayList<>());

                    // calcular os lugares e dar PRINT
                    lugaresExecutivo = voo.calcularLugares("E");
                    lugaresTuristico = voo.calcularLugares("T");

                    if (executivo) {
                        System.out.println("Código de voo " + voo.getCode() + ". Lugares disponíveis: " 
                        + lugaresExecutivo + " lugares em classe Executiva; "
                        + lugaresTuristico + " lugares em classe Turística.");
                    } else {
                        System.out.println("Código de voo " + voo.getCode() + ". Lugares disponíveis: " 
                        + lugaresTuristico + " lugares em classe Turística.");
                        System.out.println("Classe Executiva não disponível neste voo.");
                    }                    

                    
                } else if (voo != null) {
                    String reserva[] = line.split(" ");
                    String classe = reserva[0];
                    int lugares = Integer.parseInt(reserva[1]);

                    // verificar se pode ter reserva
                    if ((classe.equals("E") && (!executivo || lugares > lugaresExecutivo)) || (classe.equals("T") && lugares > lugaresTuristico)) {
                        System.out.println("Não foi possível obter lugares para a reserva: " + classe + lugares);
                    } else {
                        if (classe.equals("E")) {
                            lugaresExecutivo -= lugares;
                        } else if (classe.equals("T")) {
                            lugaresTuristico -= lugares;
                        }
        
                        Reserva reservaObj = new Reserva(classe, lugares);
                        VooComReservas.get(voo).add(reservaObj);
                    }
                }
            }
            System.out.println(VooComReservas);
            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Ficheiro não encontrado.");
        }
    }

    private static void FazerReserva(String flight_code, String classe, int lugares) {
        for (Voo voo : VooComReservas.keySet()) {
            if (voo.getCode().equals(flight_code)) {
                int lugaresDisponiveis = voo.calcularLugares(classe);
                if (lugaresDisponiveis >= lugares) {
                    // Código sequencial para a reserva
                    int reservaNum = VooComReservas.get(voo).size() + 1;
                    String codigoReserva = flight_code + ":" + reservaNum;
    
                    // Criar objeto Reserva
                    Reserva reserva = new Reserva(classe, lugares);
                    VooComReservas.get(voo).add(reserva);
    
                    // Atribuir lugares automáticos (tipo 1A, 1B, 2A...)
                    StringBuilder lugaresAtribuidos = new StringBuilder();
                    char[] letras = {'A', 'B', 'C', 'D', 'E', 'F'};
                    int fila = 1;
    
                    for (int i = 0; i < lugares; i++) {
                        lugaresAtribuidos.append(fila).append(letras[i % letras.length]).append(" | ");
                        if ((i + 1) % letras.length == 0) {
                            fila++;
                        }
                    }
    
                    // Print da reserva feita
                    System.out.println(codigoReserva + " = " + lugaresAtribuidos.substring(0, lugaresAtribuidos.length() - 3));
                    return;
                } else {
                    System.out.println("Não há lugares disponíveis na classe " + classe);
                    return;
                }
            }
        }
        System.out.println("Voo não encontrado.");
    }
    
}
