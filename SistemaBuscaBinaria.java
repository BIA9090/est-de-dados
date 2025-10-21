import java.util.Scanner;

class Estudante {
    int matricula;
    String nome;

    public Estudante(int matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }
}

public class SistemaBuscaBinaria {

    // ---------- QUICK SORT ----------
    public static void quickSort(Estudante[] alunos, int inicio, int fim) {
        if (inicio < fim) {
            int pivoIndex = particionar(alunos, inicio, fim);
            quickSort(alunos, inicio, pivoIndex - 1);
            quickSort(alunos, pivoIndex + 1, fim);
        }
    }

    private static int particionar(Estudante[] alunos, int inicio, int fim) {
        int pivo = alunos[fim].matricula;
        int i = inicio - 1;

        for (int j = inicio; j < fim; j++) {
            if (alunos[j].matricula <= pivo) {
                i++;
                Estudante temp = alunos[i];
                alunos[i] = alunos[j];
                alunos[j] = temp;
            }
        }

        Estudante temp = alunos[i + 1];
        alunos[i + 1] = alunos[fim];
        alunos[fim] = temp;

        return i + 1;
    }

    // ---------- BUSCA BINÁRIA ITERATIVA ----------
    public static int buscaBinariaIterativa(Estudante[] alunos, int matricula) {
        int inicio = 0, fim = alunos.length - 1;
        int comparacoes = 0;

        while (inicio <= fim) {
            comparacoes++;
            int meio = (inicio + fim) / 2;

            if (alunos[meio].matricula == matricula) {
                System.out.println("Comparações (Iterativa): " + comparacoes);
                return meio;
            } else if (alunos[meio].matricula < matricula) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        System.out.println("Comparações (Iterativa): " + comparacoes);
        System.out.println("Matrícula não encontrada. Inserir na posição: " + inicio);
        return -1;
    }

    // ---------- BUSCA BINÁRIA RECURSIVA ----------
    public static int comparacoesRec = 0;

    public static int buscaBinariaRecursiva(Estudante[] alunos, int inicio, int fim, int matricula) {
        if (inicio > fim) {
            System.out.println("Comparações (Recursiva): " + comparacoesRec);
            System.out.println("Matrícula não encontrada. Inserir na posição: " + inicio);
            return -1;
        }

        comparacoesRec++;
        int meio = (inicio + fim) / 2;

        if (alunos[meio].matricula == matricula) {
            System.out.println("Comparações (Recursiva): " + comparacoesRec);
            return meio;
        } else if (alunos[meio].matricula < matricula) {
            return buscaBinariaRecursiva(alunos, meio + 1, fim, matricula);
        } else {
            return buscaBinariaRecursiva(alunos, inicio, meio - 1, matricula);
        }
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Estudante[] alunos = {
            new Estudante(102, "Ana"),
            new Estudante(150, "Carlos"),
            new Estudante(99, "Bruna"),
            new Estudante(120, "Diego"),
            new Estudante(110, "Fernanda")
        };

        System.out.println("Ordenando alunos por matrícula...");
        quickSort(alunos, 0, alunos.length - 1);

        System.out.println("\nAlunos ordenados:");
        for (Estudante e : alunos)
            System.out.println(e.matricula + " - " + e.nome);

        System.out.print("\nDigite a matrícula para buscar: ");
        int mat = sc.nextInt();

        // Busca Iterativa
        int posIter = buscaBinariaIterativa(alunos, mat);
        if (posIter != -1)
            System.out.println("Aluno encontrado (Iterativa): " + alunos[posIter].nome);

        // Busca Recursiva
        comparacoesRec = 0;
        int posRec = buscaBinariaRecursiva(alunos, 0, alunos.length - 1, mat);
        if (posRec != -1)
            System.out.println("Aluno encontrado (Recursiva): " + alunos[posRec].nome);

        sc.close();
    }
}
