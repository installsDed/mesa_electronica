package com.example.mesaelectronica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class inicio extends AppCompatActivity {
    String[] numM= {"2","3","4","5","6","7","8"};
    String password="";
    AutoCompleteTextView autoCompleteTextView;
    ArrayAdapter<String> arrayAdapter;
    EditText pass;
    Button uno,dos,tres,cuatro,cinco,seis,siete,ocho,nueve,cero,ok,del;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_inicio);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        /*
        autoCompleteTextView = findViewById(R.id.mesas);
        arrayAdapter = new ArrayAdapter<String>(this, R.layout.list_item, numM);

        autoCompleteTextView.setAdapter(arrayAdapter);
        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String item= adapterView.getItemAtPosition(i).toString();
            }
        });
        */
        uno=findViewById(R.id.uno);
        dos=findViewById(R.id.dos);
        tres=findViewById(R.id.tres);
        cuatro=findViewById(R.id.cuatro);
        cinco=findViewById(R.id.cinco);
        seis=findViewById(R.id.seis);
        siete=findViewById(R.id.siete);
        ocho=findViewById(R.id.ocho);
        nueve=findViewById(R.id.nueve);
        cero=findViewById(R.id.cero);
        ok=findViewById(R.id.ok);
        del=findViewById(R.id.del);
        pass=findViewById(R.id.password);

        uno.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="1";
                pass.setText(password);
            }
        });
        dos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="2";
                pass.setText(password);
            }
        });
        tres.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="3";
                pass.setText(password);
            }
        });
        cuatro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="4";
                pass.setText(password);
            }
        });
        cinco.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="5";
                pass.setText(password);
            }
        });
        seis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="6";
                pass.setText(password);
            }
        });
        siete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="7";
                pass.setText(password);
            }
        });
        ocho.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="8";
                pass.setText(password);
            }
        });
        nueve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="9";
                pass.setText(password);
            }
        });
        cero.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                password+="0";
                pass.setText(password);
            }
        });

        ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(password.equals("1234")){
                    //correcto
                    Intent intent = new Intent(inicio.this, alerta.class);
                    startActivity(intent);
                }else{
                    Toast.makeText(inicio.this,"Contraseña Incorrecta",Toast.LENGTH_LONG).show();
                    pass.setText(null);
                    password="";
                }
            }
        });
        del.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pass.setText(null);
                password="";
            }
        });
    }
}