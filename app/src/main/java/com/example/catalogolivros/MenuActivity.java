package com.example.catalogolivros;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        findViewById(R.id.btnLivros).setOnClickListener(v ->
                startActivity(new Intent(this, LivrosActivity.class)));

        findViewById(R.id.btnCarrinho).setOnClickListener(v ->
                startActivity(new Intent(this, CarrinhoActivity.class)));

        findViewById(R.id.btnContato).setOnClickListener(v ->
                startActivity(new Intent(this, ContatoActivity.class)));

        findViewById(R.id.btnSobre).setOnClickListener(v ->
                startActivity(new Intent(this, SobreActivity.class)));
    }
}