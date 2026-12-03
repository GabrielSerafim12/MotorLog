package Model;

import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter; // Importa a classe DateTimeFormatter para formatar datas
import java.time.format.DateTimeParseException; // Importa a classe DateTimeParseException para tratar erros de parsing de datas
import java.time.format.ResolverStyle; // Importa a classe ResolverStyle para definir o estilo de resolução de datas
import java.time.Period; // Importa a classe Period para calcular a diferença entre datas

public class Motorista {

    // Lista de motoristas cadastrados

    public static ArrayList<Motorista> listaMotoristas = new ArrayList<Motorista>();
    
    // Atributos 

    private String aNome;
    private String aCpf;
    private LocalDate aDataNascimento;
    private String aEndereco;
    private String aTelefone;
    private String aCNH;
    private String aSenha;

    // Construtores

    public Motorista(String pNome, String pCpf, LocalDate pDataNascimento, 
                        String pEndereco, String pTelefone, String pCNH,
                                                                String pSenha) {
                                                                    
        this.aNome = pNome;
        setCpf(pCpf); // Verifica se o CPF tem 11 números e depois atribui
        this.aDataNascimento = pDataNascimento; // Atribui o LocalDate diretamente
        this.aEndereco = pEndereco;
        setTelefone(pTelefone); // Verifica se o telefone tem 11 números e depois atribui
        setCNH(pCNH); // Verifica se a CNH tem 11 números e depois atribui
        setSenha(pSenha); // Verifica se a senha tem 6 números e depois atribui
    }

    // Método para cadastrar um motorista

    public static void cadastrarMotorista() {
        try (Scanner sc = new Scanner(System.in)) {
            cadastrarMotorista(sc);
        }
    }

    // Usa o Scanner recebido do menu, sem fechar System.in.
    public static void cadastrarMotorista(Scanner sc) {

            System.out.println("Digite o primeiro e segundo nome do motorista: ");
            String nome = sc.nextLine();

            String cpf;
            do {
                System.out.println("Digite o CPF do motorista (11 números): ");
                cpf = sc.nextLine();

                if (!validarNumeros(cpf, 11)) {
                    System.out.println("CPF inválido. Digite novamente.");
                }
            } while (!validarNumeros(cpf, 11));

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT); // Formato de data com dia, mês e ano (4 dígitos)

            LocalDate data = null;

            while (data == null) {
                System.out.println("Digite a data de nascimento do motorista (dd/MM/uuuu): ");
                String dataNascimento = sc.nextLine();

                try { // Tenta converter a string para LocalDate usando o formato especificado.

                    LocalDate dataTentativa = LocalDate.parse(dataNascimento, formato); 
                    LocalDate dataAtual = LocalDate.now(); // Data atual

                    if (dataTentativa.isAfter(dataAtual)) { 
                        // Verifica se a data de nascimento é no futuro
                        System.out.println("Data de nascimento não pode ser no futuro. Digite novamente.");

                    } else if (Period.between(dataTentativa, dataAtual).getYears() < 18) { 
                        // Period.between calcula o intervalo entre as duas datas
                        // Verifica se o motorista tem pelo menos 18 anos
                        System.out.println("Motorista deve ter pelo menos 18 anos. Digite novamente.");

                    } else {
                        // Se a data for válida e o motorista tiver pelo menos 18 anos, atribui a data à variável "data".
                        data = dataTentativa;
                    }

                } catch (DateTimeParseException e) {
                     // Se ocorrer um erro ao tentar converter a string para LocalDate, significa que a data digitada não está no formato correto ou é inválida.
                    System.out.println("Data inválida. Digite novamente.");
                }
            }

            System.out.println("Digite o endereço do motorista: ");
            String endereco = sc.nextLine();

            String telefone;
            do {
                System.out.println("Digite o telefone do motorista (DDD + 9 números): ");
                telefone = sc.nextLine();

                if (!validarNumeros(telefone, 11)) {
                    System.out.println("Telefone inválido. Digite novamente.");
                }
            } while (!validarNumeros(telefone, 11)); // Loop para garantir que o telefone tenha exatamente 11 números

            String cnh;
            do {
                System.out.println("Digite a CNH do motorista (Nº de registro (11 números))): ");
                cnh = sc.nextLine();

                if (!validarNumeros(cnh, 11)) { 
                    System.out.println("CNH inválida. Digite novamente.");
                }
            } while (!validarNumeros(cnh, 11)); // Loop para garantir que a CNH tenha exatamente 11 números

            String senha;
            do {
                System.out.println("Crie uma senha para o motorista (6 números): ");
                senha = sc.nextLine();

                if (!validarNumeros(senha, 6)) {
                    System.out.println("Senha inválida. Digite novamente.");
                }
            } while (!validarNumeros(senha, 6)); // Loop para garantir que a senha tenha exatamente 6 números

            Motorista novoMotorista = new Motorista(nome, cpf, data, endereco, telefone, cnh, senha);
            listaMotoristas.add(novoMotorista);

            System.out.println("Motorista cadastrado com sucesso!");
    }

    // Método para validar se uma string contém apenas números e tem o tamanho especificado

    public static boolean validarNumeros(String valor, int tamanho) {
        if(valor == null || valor.length() != tamanho) {
            return false;
        }

        for(int i = 0; i < valor.length(); i++) {
            if(!Character.isDigit(valor.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // Get & Set

     public String getNome() {
        return aNome;
    }
    public void setNome(String pNome) {
        this.aNome = pNome;
    }

    public String getCpf() {
        return aCpf;
    }
    public void setCpf(String pCpf) {

        if (!validarNumeros(pCpf, 11)) {
            throw new IllegalArgumentException("O CPF deve conter exatamente 11 números.");
        }

        this.aCpf = pCpf;
    }

    public LocalDate getDataNascimento() {
        return aDataNascimento;
    }
    public void setDataNascimento(LocalDate pDataNascimento) {
        this.aDataNascimento = pDataNascimento;
    }

    public String getEndereco() {
        return aEndereco;
    }
    public void setEndereco(String pEndereco) {
        this.aEndereco = pEndereco;
    }

    public String getTelefone() {
        return aTelefone;
    }
    public void setTelefone(String pTelefone) {

        if (!validarNumeros(pTelefone, 11)) {
            throw new IllegalArgumentException("O telefone deve conter o DDD e 9 números.");
        }

        this.aTelefone = pTelefone;
    }

    public String getCNH() {
        return aCNH;
    }
    public void setCNH(String pCNH) {
        
        if (!validarNumeros(pCNH, 11)) {
            throw new IllegalArgumentException("A CNH deve conter exatamente 11 números.");
        }

        this.aCNH = pCNH;
    }

    public String getSenha() {
        return aSenha;
    }
    public void setSenha(String pSenha) {

        if (!validarNumeros(pSenha, 6)) {
            throw new IllegalArgumentException("A senha deve conter exatamente 6 números.");
        }

        this.aSenha = pSenha;
    }
}