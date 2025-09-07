package com.example.loginmvc_paulo.datamodel;

public class UsuarioDataModel {

    public static final String TABELA = "usuarios";

    public static final String ID = "id";

    public static final String NOME = "nome";

    public static final String EMAIL = "email";

    public static final String SENHA = "senha";

    public static String criarTabela(){
        return "CREATE TABLE " + TABELA + " (" +
                ID + " INTEGER PRIMARY KEY AUTOINCREAMENT, " +
                NOME + " TEXT, " +
                EMAIL + " TEXT, " +
                SENHA + "TEXT) ";

    }
}
