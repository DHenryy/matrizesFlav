import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];

        // preencher
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Digite um número: ");
                matriz[i][j] = sc.nextInt();
            }
        }

        // exibir
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}

exercicio2 {
	int negativos = 0;

for (int i = 0; i < 5; i++) {
    for (int j = 0; j < 5; j++) {
        if (matriz[i][j] < 0) {
            negativos++;
        }
    }
}
}

exercicio3 {
	resultado[i][j] = m1[i][j] + m2[i][j];
}

exercicio4 {
	for (int i = 0; i < 4; i++) {
    System.out.println(matriz[i][i]);
}
}

exercicio5 {
	transposta[j][i] = matriz[i][j];
}

exercicio6 {
	for (int i = 0; i < 2; i++) {
    for (int j = 0; j < 2; j++) {
        for (int k = 0; k < 3; k++) {
            resultado[i][j] += A[i][k] * B[k][j];
        }
    }
}
}

exercicio7 {
	boolean simetrica = true;

for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 3; j++) {
        if (matriz[i][j] != matriz[j][i]) {
            simetrica = false;
        }
    }
}
}

exercicio8 {
	linha {
		for (int i = 0; i < 3; i++) {
    double soma = 0;
    for (int j = 0; j < 4; j++) {
        soma += matriz[i][j];
    }
    System.out.println("Média linha " + i + ": " + soma / 4);
}
	}
	coluna {
	for (int j = 0; j < 4; j++) {
	double soma = 0;
	for (int i = 0; i < 3; i++) {
		soma += matriz[i][j];
	}
	System.out.println("Média coluna " + j + ": " + soma / 3);
	}
	}
}

desafio {
	import java.util.Scanner;

public class JogoDaVelha {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[][] tabuleiro = new char[3][3];
        char jogador = 'X';
        int jogadas = 0;
        boolean venceu = false;

        // Inicializar tabuleiro
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabuleiro[i][j] = ' ';
            }
        }

        // Loop do jogo
        while (!venceu && jogadas < 9) {

            exibirTabuleiro(tabuleiro);

            System.out.println("Jogador " + jogador + ", digite linha (0-2): ");
            int linha = sc.nextInt();

            System.out.println("Digite coluna (0-2): ");
            int coluna = sc.nextInt();

            // Verificar se posição está livre
            if (tabuleiro[linha][coluna] == ' ') {
                tabuleiro[linha][coluna] = jogador;
                jogadas++;

                // Verifica vitória
                if (verificarVitoria(tabuleiro)) {
                    venceu = true;
                } else {
                    // Alterna jogador
                    jogador = (jogador == 'X') ? 'O' : 'X';
                }

            } else {
                System.out.println("⚠️ Posição já ocupada! Tente novamente.");
            }
        }

        exibirTabuleiro(tabuleiro);

        if (venceu) {
            System.out.println("🎉 Jogador " + jogador + " venceu!");
        } else {
            System.out.println("🤝 Deu velha (empate)!");
        }

        sc.close();
    }

    // Função para exibir o tabuleiro
    public static void exibirTabuleiro(char[][] tab) {
        System.out.println("\nTabuleiro:");
        for (int i = 0; i < 3; i++) {
            System.out.print(" ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tab[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    // Função para verificar vitória
    public static boolean verificarVitoria(char[][] tab) {

        // Linhas
        for (int i = 0; i < 3; i++) {
            if (tab[i][0] == tab[i][1] &&
                tab[i][1] == tab[i][2] &&
                tab[i][0] != ' ') {
                return true;
            }
        }

        // Colunas
        for (int j = 0; j < 3; j++) {
            if (tab[0][j] == tab[1][j] &&
                tab[1][j] == tab[2][j] &&
                tab[0][j] != ' ') {
                return true;
            }
        }

        // Diagonal principal
        if (tab[0][0] == tab[1][1] &&
            tab[1][1] == tab[2][2] &&
            tab[0][0] != ' ') {
            return true;
        }

        // Diagonal secundária
        if (tab[0][2] == tab[1][1] &&
            tab[1][1] == tab[2][0] &&
            tab[0][2] != ' ') {
            return true;
        }

        return false;
    }
}
        }
