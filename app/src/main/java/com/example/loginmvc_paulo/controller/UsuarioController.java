package com.example.loginmvc_paulo.controller;

import android.content.ContentValues;
import android.content.Context;

import com.example.loginmvc_paulo.datasource.AppDataBase;
import com.example.loginmvc_paulo.model.Usuario;
import com.example.loginmvc_paulo.datamodel.UsuarioDataModel;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class UsuarioController {

    public class UsuarioController extends AppDataBase implements iCrud<Usuario> {

        ContentValues dadosDoObjeto;

        public UsuarioController(Context context){
            super(context);
        }

        @Override
        public boolean incluir(Usuario obj){
            dadosDoObjeto = new ContentValues();
            dadosDoObjeto.put(UsuarioDataModel.NOME, obj.getUserName() );
            dadosDoObjeto.put(UsuarioDataModel.EMAIL, obj.getUserEmail() );
            dadosDoObjeto.put(UsuarioDataModel.SENHA, obj.getUserPassword() );

            return insert(UsuarioDataModel.TABELA,dadosDoObjeto);

            //pagina 74
        }

        @Override
        public boolean alterar(Object obj){ return false;}

        @Override
        public boolean deletar(Object obj){ return false;}

        @Override
        public List Listar(){return Collection.emptyList();}



    }
}
