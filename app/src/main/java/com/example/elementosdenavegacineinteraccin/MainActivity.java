package com.example.elementosdenavegacineinteraccin;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button button;
    CheckBox checkBox;
    public EditText editTextText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        button = findViewById(R.id.button);
        checkBox = findViewById(R.id.checkBox);
        editTextText = findViewById(R.id.editTextText);
        button.setOnClickListener(v-> mostrar());
    }
    public void mostrar(){

        String direccion = editTextText.getText().toString();

        if (direccion.isEmpty()) {
            editTextText.setError("Ingresar nombre");
            return;
        }

        if (!direccion.startsWith("http://") && !direccion.startsWith("https://")) {
            direccion = "https://" + direccion;
        }

        if (checkBox.isChecked()){
            new AlertDialog.Builder(this)
                .setTitle("Validación")
                .setMessage("La casilla esta activada")
                .setPositiveButton("OK", null)
                .show();
        }else{
            new AlertDialog.Builder(this)
                .setTitle("Validación")
                .setMessage("La casilla esta desactivada")
                .setPositiveButton("OK", null)
                .show();
            }
        // Intent intent = new Intent(this, MainActivity2.class);
        // intent.putExtra("direccion", direccion);
        // startActivity(intent);

        new android.os.Handler().postDelayed(() -> {
            Intent intent = new Intent(this, MainActivity2.class);
            intent.putExtra("direccion", editTextText.getText().toString());
            startActivity(intent);
        }, 2000);

        }

}