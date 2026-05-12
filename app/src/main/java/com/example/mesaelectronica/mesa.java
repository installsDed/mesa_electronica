package com.example.mesaelectronica;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.zgkxzx.modbus4And.requset.ModbusParam;
import com.zgkxzx.modbus4And.requset.ModbusReq;
import com.zgkxzx.modbus4And.requset.OnRequestBack;

public class mesa extends AppCompatActivity{
    Button arriba, abajo;
    TextView estado;
    @SuppressLint("UseSwitchCompatOrMaterialCode")
    Switch osciloscopio, multimetro, generador, fuente;
    ModbusReq Conexion = null;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mesa);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        arriba=findViewById(R.id.botonArriba);
        abajo=findViewById(R.id.botonAbajo);
        estado=findViewById(R.id.textEstado);
        osciloscopio=findViewById(R.id.switchOS);
        multimetro=findViewById(R.id.switchMUL);
        generador=findViewById(R.id.switchGEN);
        fuente=findViewById(R.id.switchFUEN);


        //Crear conexión Modbus con la IP del ESP32
        Conexion.getInstance().setParam(new ModbusParam()
                        .setHost("172.20.228.3")
                        .setPort(502)
                        .setEncapsulated(false)
                        .setKeepAlive(true)
                        .setTimeout(2000)
                        .setRetries(2))
                .init(new OnRequestBack<String>() {
                    @Override
                    public void onSuccess(String s) {

                        Log.d("Acceso correcto", "onSuccess " + s);
                        estado.setText("Conectado");//Crear texto conectado

                    }

                    @Override
                    public void onFailed(String msg) {
                        Log.d("Acceso errado", "onFailed " + msg);
                        estado.setText(String.format("Error...%s", msg)); //Eror en etiqueta
                    }
                });
        //inicia verificacion
        //osciloscopio.setChecked(true);
        ModbusReq.getInstance().readCoil(new OnRequestBack<boolean[]>() {
            @Override
            public void onSuccess(boolean[] booleans) {
                if(booleans[0]==true){
                    Toast.makeText(getApplicationContext(), "estado",Toast.LENGTH_SHORT).show();
                    osciloscopio.setChecked(true);
                }else if(booleans[1]==true){
                    multimetro.setChecked(true);
                }else if(booleans[2]==true){
                    generador.setChecked(true);
                } else if (booleans[3]==true) {
                   fuente.setChecked(true);
                }
            }

            @Override
            public void onFailed(String s) {
                Log.e("READ","LEctura fail"+s);
            }
        },1,88,4);
        arriba.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                    @Override
                    public void onSuccess(String s) {
                        //Log.e(TAG, "Escritura exitosa " + s);
                        //Texto.setText("Estado: led encendido");
                    }

                    @Override
                    public void onFailed(String msg) {
                        // Log.e(TAG, "Escritura con error " + msg);
                        //Texto.setText("error ");
                    }
                },1,92,true);
            }
        });
        abajo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                    @Override
                    public void onSuccess(String s) {
                        //Log.e(TAG, "Escritura exitosa " + s);
                        //Texto.setText("Estado: led encendido");
                    }

                    @Override
                    public void onFailed(String msg) {
                        // Log.e(TAG, "Escritura con error " + msg);
                        //Texto.setText("error ");
                    }
                },1,93,true);
            }
        });
        //inicio de switches


        osciloscopio.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if(isChecked){
                    //Toast.makeText(getApplicationContext(), "on",Toast.LENGTH_SHORT).show();
                    ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                        @Override
                        public void onSuccess(String s) {
                            //Log.e(TAG, "Escritura exitosa " + s);
                            //Texto.setText("Estado: led encendido");
                        }

                        @Override
                        public void onFailed(String msg) {
                            // Log.e(TAG, "Escritura con error " + msg);
                            //Texto.setText("error ");
                        }
                    },1,88,true);
                }else{
                    //Toast.makeText(getApplicationContext(), "off",Toast.LENGTH_SHORT).show();
                    ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                        @Override
                        public void onSuccess(String s) {
                            //Log.e(TAG, "Escritura exitosa " + s);
                            //Texto.setText("Estado: led encendido");
                        }

                        @Override
                        public void onFailed(String msg) {
                            // Log.e(TAG, "Escritura con error " + msg);
                            //Texto.setText("error ");
                        }
                    },1,88,false);
                }
            }
        });
        multimetro.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if(isChecked){
                    //on
                    ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                        @Override
                        public void onSuccess(String s) {
                            //Log.e(TAG, "Escritura exitosa " + s);
                            //Texto.setText("Estado: led encendido");
                        }

                        @Override
                        public void onFailed(String msg) {
                            // Log.e(TAG, "Escritura con error " + msg);
                            //Texto.setText("error ");
                        }
                    },1,89,true);
                }else{
                    //on
                    ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                        @Override
                        public void onSuccess(String s) {
                            //Log.e(TAG, "Escritura exitosa " + s);
                            //Texto.setText("Estado: led encendido");
                        }

                        @Override
                        public void onFailed(String msg) {
                            // Log.e(TAG, "Escritura con error " + msg);
                            //Texto.setText("error ");
                        }
                    },1,89,false);
                }
            }
        });
        generador.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if(isChecked){
                    ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                        @Override
                        public void onSuccess(String s) {
                            //Log.e(TAG, "Escritura exitosa " + s);
                            //Texto.setText("Estado: led encendido");
                        }

                        @Override
                        public void onFailed(String msg) {
                            // Log.e(TAG, "Escritura con error " + msg);
                            //Texto.setText("error ");
                        }
                    },1,90,true);
                }else{
                    ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                        @Override
                        public void onSuccess(String s) {
                            //Log.e(TAG, "Escritura exitosa " + s);
                            //Texto.setText("Estado: led encendido");
                        }

                        @Override
                        public void onFailed(String msg) {
                            // Log.e(TAG, "Escritura con error " + msg);
                            //Texto.setText("error ");
                        }
                    },1,90,false);
                }
            }
        });

        fuente.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
                if(isChecked){
                    ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                        @Override
                        public void onSuccess(String s) {
                            //Log.e(TAG, "Escritura exitosa " + s);
                            //Texto.setText("Estado: led encendido");
                        }

                        @Override
                        public void onFailed(String msg) {
                            // Log.e(TAG, "Escritura con error " + msg);
                            //Texto.setText("error ");
                        }
                    },1,91,true);
                }else{
                    ModbusReq.getInstance().writeCoil(new OnRequestBack<String>() {
                        @Override
                        public void onSuccess(String s) {
                            //Log.e(TAG, "Escritura exitosa " + s);
                            //Texto.setText("Estado: led encendido");
                        }

                        @Override
                        public void onFailed(String msg) {
                            // Log.e(TAG, "Escritura con error " + msg);
                            //Texto.setText("error ");
                        }
                    },1,91,false);
                }
            }
        });
        //termina constructor
    }




}

