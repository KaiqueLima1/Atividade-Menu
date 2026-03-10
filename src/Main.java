import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int op;

        do {
            System.out.println("\nMenu");
            System.out.println("1 Robo");
            System.out.println("2 Pizza");
            System.out.println("3 Personagem");
            System.out.println("4 Semaforo");
            System.out.println("5 Conta");
            System.out.println("6 Experimentos");
            System.out.println("7 Foguete");
            System.out.println("8 Pessoa");
            System.out.println("9 Contador");
            System.out.println("10 Bomba");
            System.out.println("0 Sair");

            op = sc.nextInt();

            switch (op) {
                case 1:
                    testeRobo();
                    break;
                case 2:
                    testePizza();
                    break;
                case 3:
                    testePersonagem();
                    break;
                case 4:
                    testeSemaforo();
                    break;
                case 5:
                    testeConta();
                    break;
                case 6:
                    testeExperimento();
                    break;
                case 7:
                    testeFoguete();
                    break;
                case 8:
                    testePessoa();
                    break;
                case 9:
                    testeContador();
                    break;
                case 10:
                    testeBomba();
                    break;
            }

        } while (op != 0);
    }

    // Atividade 1
    static class Robo {
        String nome;
        int energia = 100;
        boolean ligado = false;

        void ligar() {
            ligado = true;
        }

        void desligar() {
            ligado = false;
        }

        void andar() {
            energia -= 10;
        }

        void virarEsquerda() {
            energia -= 5;
        }

        void virarDireita() {
            energia -= 5;
        }
    }

    static void testeRobo() {

        Robo r = new Robo();
        r.nome = "Robo";
        int op;

        r.ligar();

        while (r.ligado) {

            System.out.println("Energia: " + r.energia);
            System.out.println("1 Andar");
            System.out.println("2 Esquerda");
            System.out.println("3 Direita");
            System.out.println("4 Desligar");

            op = sc.nextInt();

            switch (op) {
                case 1:
                    r.andar();
                    break;
                case 2:
                    r.virarEsquerda();
                    break;
                case 3:
                    r.virarDireita();
                    break;
                case 4:
                    r.desligar();
                    break;
            }

            if (r.energia <= 0) {
                System.out.println("Sem energia");
                r.desligar();
            }
        }
    }

    // Atividade 2
    static class Pizza {
        String sabor;
        double preco;
    }

    static class Pedido {
        double total = 0;
        int quantidade = 0;

        void adicionarPizza(int op) {

            Pizza p = new Pizza();

            switch (op) {
                case 1:
                    p.sabor = "Calabresa";
                    p.preco = 30;
                    break;
                case 2:
                    p.sabor = "Frango";
                    p.preco = 35;
                    break;
                case 3:
                    p.sabor = "Queijo";
                    p.preco = 25;
                    break;
            }

            total += p.preco;
            quantidade++;
        }

        void mostrarResumo() {
            System.out.println("Quantidade: " + quantidade);
            System.out.println("Total: " + total);
        }
    }

    static void testePizza() {

        Pedido ped = new Pedido();

        for (int i = 0; i < 5; i++) {
            System.out.println("1 Calabresa 2 Frango 3 Queijo");
            int op = sc.nextInt();
            ped.adicionarPizza(op);
        }

        ped.mostrarResumo();
    }

    // Atividade 3
    static class Personagem {
        String nome = "Heroi";
        int vida = 100;
        int energia = 50;

        void atacar() {
            energia -= 10;
        }

        void defender() {
            energia -= 5;
        }

        void descansar() {
            energia += 10;
        }

        void mostrarStatus() {
            System.out.println("Vida: " + vida);
            System.out.println("Energia: " + energia);
        }
    }

    static void testePersonagem() {

        Personagem p = new Personagem();
        int op;

        while (p.vida > 0) {

            p.mostrarStatus();
            System.out.println("1 Atacar");
            System.out.println("2 Defender");
            System.out.println("3 Descansar");

            op = sc.nextInt();

            switch (op) {
                case 1:
                    p.atacar();
                    break;
                case 2:
                    p.defender();
                    break;
                case 3:
                    p.descansar();
                    break;
            }

            p.vida -= 5;
        }
    }

    // Atividade 4
    static class Semaforo {
        String estado = "VERDE";

        void mudarEstado() {

            switch (estado) {
                case "VERDE":
                    estado = "AMARELO";
                    break;
                case "AMARELO":
                    estado = "VERMELHO";
                    break;
                case "VERMELHO":
                    estado = "VERDE";
                    break;
            }
        }

        void mostrarEstado() {
            System.out.println("Estado: " + estado);
        }
    }

    static void testeSemaforo() {

        Semaforo s = new Semaforo();

        for (int i = 0; i < 10; i++) {
            s.mostrarEstado();
            s.mudarEstado();
        }
    }

    // Atividade 5
    static class ContaBancaria {
        String titular = "Cliente";
        double saldo = 1000;

        void depositar(double v) {
            saldo += v;
        }

        void sacar(double v) {
            saldo -= v;
        }

        void verSaldo() {
            System.out.println("Saldo: " + saldo);
        }

        void reclamar() {
            System.out.println("Reclamacao feita");
        }
    }

    static void testeConta() {

        ContaBancaria c = new ContaBancaria();
        int op;

        do {
            System.out.println("1 Depositar");
            System.out.println("2 Sacar");
            System.out.println("3 Ver saldo");
            System.out.println("4 Reclamar");
            System.out.println("0 Sair");

            op = sc.nextInt();

            switch (op) {
                case 1:
                    System.out.println("Valor:");
                    c.depositar(sc.nextDouble());
                    break;
                case 2:
                    System.out.println("Valor:");
                    c.sacar(sc.nextDouble());
                    break;
                case 3:
                    c.verSaldo();
                    break;
                case 4:
                    c.reclamar();
                    break;
            }

        } while (op != 0);
    }

    // Atividade 6
    static class Experimento {
        int numero;
        String resultado;

        void analisar() {

            if (numero % 5 == 0)
                resultado = "Instavel";
            else if (numero % 2 == 0)
                resultado = "Estavel";
            else
                resultado = "Normal";

            System.out.println(numero + " - " + resultado);
        }
    }

    static void testeExperimento() {

        for (int i = 1; i <= 10; i++) {
            Experimento e = new Experimento();
            e.numero = i;
            e.analisar();
        }
    }

    // Atividade 7
    static class Foguete {
        int combustivel;
        boolean climaBom;

        void lancar() {

            if (combustivel > 50 && climaBom)
                System.out.println("Lancou");
            else
                System.out.println("Nao lancou");
        }
    }

    static void testeFoguete() {

        Foguete f = new Foguete();

        System.out.println("Combustivel:");
        f.combustivel = sc.nextInt();

        System.out.println("Clima bom? true ou false");
        f.climaBom = sc.nextBoolean();

        f.lancar();
    }

    // Atividade 8
    static class Pessoa {
        String nome = "Fulano";
        String profissao;

        void escolherDestino(int op) {

            switch (op) {
                case 1:
                    profissao = "Programador";
                    break;
                case 2:
                    profissao = "Medico";
                    break;
                case 3:
                    profissao = "Professor";
                    break;
            }

            System.out.println("Profissao: " + profissao);
        }
    }

    static void testePessoa() {

        Pessoa p = new Pessoa();

        System.out.println("Escolha profissao:");
        System.out.println("1 Programador");
        System.out.println("2 Medico");
        System.out.println("3 Professor");

        int op = sc.nextInt();

        p.escolherDestino(op);
    }


    // Atividade 9
    static class Contador {
        int inicio;
        int fim;

        void contar() {

            for (int i = inicio; i <= fim; i++) {
                if (i % 7 == 0)
                    continue;

                System.out.println(i);
            }
        }
    }

    static void testeContador() {

        Contador c = new Contador();

        System.out.println("Inicio:");
        c.inicio = sc.nextInt();

        System.out.println("Fim:");
        c.fim = sc.nextInt();

        c.contar();
    }

    // Atividade 10
    static class Bomba {
        int tempo;
        boolean armada = false;

        void iniciar() {

            armada = true;

            while (tempo > 0 && armada) {

                System.out.println("Tempo: " + tempo);
                tempo--;

                System.out.println("Codigo para desarmar:");
                int cod = sc.nextInt();

                if (cod == 1234)
                    desarmar();
            }

            if (armada)
                System.out.println("BOOM");
            else
                System.out.println("Desarmada");
        }

        void desarmar() {
            armada = false;
        }
    }

    static void testeBomba() {

        Bomba b = new Bomba();
        b.tempo = 5;
        b.iniciar();
    }
}
