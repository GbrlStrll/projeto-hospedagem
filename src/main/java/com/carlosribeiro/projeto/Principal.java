package com.carlosribeiro.projeto;

import com.carlosribeiro.projeto.dao.*;
import com.carlosribeiro.projeto.model.*;
import com.carlosribeiro.projeto.util.FabricaDeObjetos;
import corejava.Console;

import java.io.*;
import java.util.Map;

public class Principal {

    private static PrincipalCliente principalCliente = FabricaDeObjetos.getInstance(PrincipalCliente.class);

    private static PrincipalAcomodacao principalAcomodacao = FabricaDeObjetos.getInstance(PrincipalAcomodacao.class);

    private static PrincipalHospedagem principalHospedagem = FabricaDeObjetos.getInstance(PrincipalHospedagem.class);

    private static PrincipalProduto principalProduto = FabricaDeObjetos.getInstance(PrincipalProduto.class);

    private static PrincipalConsumo principalConsumo = FabricaDeObjetos.getInstance(PrincipalConsumo.class);

    private static PrincipalFatura principalFatura = FabricaDeObjetos.getInstance(PrincipalFatura.class);

    public static void main(String[] args) {

        recuperarDados();

        boolean continua = true;
        while (continua) {
            System.out.println('\n' + "========================================================");
            System.out.println('\n' + "O que você deseja fazer?");
            System.out.println('\n' + "1. Tratar Clientes");
            System.out.println("2. Tratar Acomodações");
            System.out.println("3. Tratar Hospedagens");
            System.out.println("4. Tratar Produtos");
            System.out.println("5. Tratar Consumos");
            System.out.println("6. Tratar Faturas");
            System.out.println("7. Sair");

            int opcao = Console.readInt('\n' + "Digite um número entre 1 e 7:");

            System.out.println();

            switch (opcao) {
                case 1 -> {
                    principalCliente.principal();
                }
                case 2 -> {
                    principalAcomodacao.principal();
                }
                case 3 -> {
                    principalHospedagem.principal();
                }
                case 4 -> {
                    principalProduto.principal();
                }
                case 5 -> {
                    principalConsumo.principal();
                }
                case 6 -> {
                    principalFatura.principal();
                }
                case 7 -> {
                    salvarDados();
                    continua = false;
                }

                default -> System.out.println('\n' + "Opção inválida!");
            }
        }
    }

    private static void recuperarDados() {
        ClienteDao clienteDao = FabricaDeObjetos.getInstance(ClienteDao.class);
        AcomodacaoDao acomodacaoDao = FabricaDeObjetos.getInstance(AcomodacaoDao.class);
        HospedagemDao hospedagemDao = FabricaDeObjetos.getInstance(HospedagemDao.class);
        ProdutoDao produtoDao = FabricaDeObjetos.getInstance(ProdutoDao.class);
        ConsumoDao consumoDao = FabricaDeObjetos.getInstance(ConsumoDao.class);
        FaturaDao faturaDao = FabricaDeObjetos.getInstance(FaturaDao.class);

        try {

            FileInputStream fis = new FileInputStream("dados.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);

            Map<Integer, Cliente> mapDeClientes = (Map<Integer, Cliente>) ois.readObject();
            int contadorCliente = ois.readInt();
            clienteDao.setMap(mapDeClientes);
            clienteDao.setContador(contadorCliente);

            Map<Integer, Acomodacao> mapDeAcomodacoes = (Map<Integer, Acomodacao>) ois.readObject();
            int contadorAcomodacao = ois.readInt();
            acomodacaoDao.setMap(mapDeAcomodacoes);
            acomodacaoDao.setContador(contadorAcomodacao);

            Map<Integer, Hospedagem> mapDeHospedagens = (Map<Integer, Hospedagem>) ois.readObject();
            int contadorHospedagem = ois.readInt();
            hospedagemDao.setMap(mapDeHospedagens);
            hospedagemDao.setContador(contadorHospedagem);

            Map<Integer, Produto> mapDeProdutos = (Map<Integer, Produto>) ois.readObject();
            int contadorProduto = ois.readInt();
            produtoDao.setMap(mapDeProdutos);
            produtoDao.setContador(contadorProduto);

            Map<Integer, Consumo> mapDeConsumos = (Map<Integer, Consumo>) ois.readObject();
            int contadorConsumo = ois.readInt();
            consumoDao.setMap(mapDeConsumos);
            consumoDao.setContador(contadorConsumo);

            Map<Integer, Fatura> mapDeFaturas = (Map<Integer, Fatura>) ois.readObject();
            int contadorFatura = ois.readInt();
            faturaDao.setMap(mapDeFaturas);
            faturaDao.setContador(contadorFatura);
            ois.close();
        } catch (FileNotFoundException e) {
            System.out.println("Arquivo dados.dat não encontrado. Será criado.");
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private static void salvarDados() {
        ClienteDao clienteDao = FabricaDeObjetos.getInstance(ClienteDao.class);
        Map<Integer, Cliente> mapDeClientes = clienteDao.getMap();
        int contadorCliente = clienteDao.getContador();

        AcomodacaoDao acomodacaoDao = FabricaDeObjetos.getInstance(AcomodacaoDao.class);
        Map<Integer, Acomodacao> mapDeAcomodacoes = acomodacaoDao.getMap();
        int contadorAcomodacao = acomodacaoDao.getContador();

        HospedagemDao hospedagemDao = FabricaDeObjetos.getInstance(HospedagemDao.class);
        Map<Integer, Hospedagem> mapDeHospedagens = hospedagemDao.getMap();
        int contadorHospedagem = hospedagemDao.getContador();

        ProdutoDao produtoDao = FabricaDeObjetos.getInstance(ProdutoDao.class);
        Map<Integer, Produto> mapDeProdutos = produtoDao.getMap();
        int contadorProduto = produtoDao.getContador();

        ConsumoDao consumoDao = FabricaDeObjetos.getInstance(ConsumoDao.class);
        Map<Integer, Consumo> mapDeConsumos = consumoDao.getMap();
        int contadorConsumo = consumoDao.getContador();

        FaturaDao faturaDao = FabricaDeObjetos.getInstance(FaturaDao.class);
        Map<Integer, Fatura> mapDeFaturas = faturaDao.getMap();
        int contadorFatura = faturaDao.getContador();

        try {
            FileOutputStream fos = new FileOutputStream("dados.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(mapDeClientes);
            oos.writeInt(contadorCliente);
            oos.writeObject(mapDeAcomodacoes);
            oos.writeInt(contadorAcomodacao);
            oos.writeObject(mapDeHospedagens);
            oos.writeInt(contadorHospedagem);
            oos.writeObject(mapDeProdutos);
            oos.writeInt(contadorProduto);
            oos.writeObject(mapDeConsumos);
            oos.writeInt(contadorConsumo);
            oos.writeObject(mapDeFaturas);
            oos.writeInt(contadorFatura);
            oos.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}