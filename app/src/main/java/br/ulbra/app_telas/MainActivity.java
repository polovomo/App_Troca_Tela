package br.ulbra.app_telas;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.EdgeToEdge;

public class MainActivity extends AppCompatActivity {

    Button btnIrTelaDois, btnIrTelaPrincipal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        CarregarTelaPrincipal();  // inicia na tela principal
    }

    public void CarregarTelaPrincipal() {
        setContentView(R.layout.tela_principal);

        btnIrTelaDois = findViewById(R.id.btnIrTelaDois);
        btnIrTelaDois.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CarregarTela2();
            }
        });
    }

    public void CarregarTela2() {
        setContentView(R.layout.tela_dois);

        btnIrTelaPrincipal = findViewById(R.id.btnIrTelaPrincipal);
        btnIrTelaPrincipal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CarregarTelaPrincipal();
            }
        });
    }
}
