package com.example.assignment1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {
    EditText edt;
    MaterialButton btnbrac1,btnbrac2,btnmc,btnmp,btnmn,btnmr,btnsecond,btnx2,btnx3,btnxy,btnex,btntenx,btnonesqrtx,btntwosqrtx,btnysqrtx,btnln,btnlogten,btnx,btnsin,
            btncos,btntan,btne,btnEE,btnrand,btnsinh,btncosh,btntanh,btnrad,btnpi,btnac,btnpn,btnprcnt,btndiv,btn0,btn1,btn2,btn3,btn4,btn5,btn6,
            btn7,btn8,btn9,btndot,btnmul,btnsub,btnadd,btnequ,btncancel;
    Float val1,val2;
    Boolean addition,subtraction,multiplication,division,pow;
    double memory = 0;
    boolean secondMode = false;
    Boolean isPower = false, isRoot = false;
    boolean radMode = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edt = findViewById(R.id.edittxt);
        btnbrac1 = findViewById(R.id.brac1);
        btnbrac2 = findViewById(R.id.brac2);
        btnmc = findViewById(R.id.mc);
        btnmp = findViewById(R.id.mpos);
        btnmn = findViewById(R.id.mneg);
        btnmr = findViewById(R.id.mr);
        btnsecond = findViewById(R.id.second);
        btnx2 = findViewById(R.id.xpower2);
        btnx3 = findViewById(R.id.xpower3);
        btnxy = findViewById(R.id.xpowery);
        btnex = findViewById(R.id.epowerx);
        btntenx = findViewById(R.id.tenpowerx);
        btnonesqrtx = findViewById(R.id.xdiv);
        btntwosqrtx = findViewById(R.id.xroot);
        btnysqrtx = findViewById(R.id.xrooty);
        btnln = findViewById(R.id.log);
        btnlogten = findViewById(R.id.log10);
        btnx = findViewById(R.id.xexpal);
        btnsin = findViewById(R.id.sin);
        btncos = findViewById(R.id.cos);
        btntan = findViewById(R.id.tan);
        btne = findViewById(R.id.e);
        btnEE = findViewById(R.id.EE);
        btnrand = findViewById(R.id.rand);
        btnsinh = findViewById(R.id.sinh);
        btncosh = findViewById(R.id.cosh);
        btntanh = findViewById(R.id.tanh);
        btnrad = findViewById(R.id.rad);
        btnpi = findViewById(R.id.pi);
        btnac = findViewById(R.id.ac);
        btnpn = findViewById(R.id.sign);
        btnprcnt = findViewById(R.id.prcnt);
        btndiv = findViewById(R.id.div);
        btnsub = findViewById(R.id.sub);
        btnadd = findViewById(R.id.add);
        btnmul = findViewById(R.id.mul);
        btndot = findViewById(R.id.dot);
        btnequ = findViewById(R.id.equalto);
        btncancel=findViewById(R.id.backspace);
        btn0 = findViewById(R.id.zero);
        btn1 = findViewById(R.id.one);
        btn2 = findViewById(R.id.two);
        btn3 = findViewById(R.id.three);
        btn4 = findViewById(R.id.four);
        btn5 = findViewById(R.id.five);
        btn6 = findViewById(R.id.six);
        btn7 = findViewById(R.id.seven);
        btn8 = findViewById(R.id.eight);
        btn9 = findViewById(R.id.nine);



        btnac.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText("");
            }
        });
        btn0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "0");
            }
        });

        btndot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + ".");
            }
        });

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "1");
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "2");
            }
        });

        btn3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "3");
            }
        });

        btn4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "4");
            }
        });

        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "5");
            }
        });

        btn6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "6");
            }
        });

        btn7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "7");
            }
        });

        btn8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "8");
            }
        });

        btn9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "9");
            }
        });



        btnbrac1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + "(");
            }
        });

        btnbrac2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText() + ")");
            }
        });

        btnpi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText().toString()+ Math.PI);
            }
        });

        btne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText().toString()+Math.E);
            }
        });
        btncancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edt.length() > 0) {
                    edt.getText().delete(edt.length() - 1, edt.length());
                }
            }
        });
        btnadd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addition = subtraction = multiplication = division = isPower = isRoot = false;
                if (edt.getText().toString().isEmpty()) edt.setText("0");
                val1=Float.parseFloat(edt.getText()+"");
                addition=true;
                edt.setText("");
            }
        });
        btnsub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addition = subtraction = multiplication = division = isPower = isRoot = false;
                if (edt.getText().toString().isEmpty()) edt.setText("0");
                val1=Float.parseFloat(edt.getText()+"");
                subtraction=true;
                edt.setText("");
            }
        });

        btnmul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addition = subtraction = multiplication = division = isPower = isRoot = false;
                if (edt.getText().toString().isEmpty()) edt.setText("0");
                val1=Float.parseFloat(edt.getText()+"");
                multiplication=true;
                edt.setText("");
            }
        });

        btndiv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                addition = subtraction = multiplication = division = isPower = isRoot = false;
                if (edt.getText().toString().isEmpty()) edt.setText("0");
                val1=Float.parseFloat(edt.getText()+"");
                division=true;
                edt.setText("");
            }
        });


        btnx2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.pow(val, 2)));
            }
        });

        btnx3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.pow(val, 3)));
            }
        });

        btnonesqrtx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(1 / val));
            }
        });

        btntwosqrtx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.sqrt(val)));
            }
        });

        btnxy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                val1 = Float.parseFloat(edt.getText().toString());
                isPower = true;
                edt.setText("");
            }
        });

        btnysqrtx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                val1 = Float.parseFloat(edt.getText().toString());
                isRoot = true;
                edt.setText("");
            }
        });

        btnex.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.exp(val)));
            }
        });

        btntenx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.pow(10, val)));
            }
        });

        btnln.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.log(val)));
            }
        });

        btnlogten.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.log10(val)));
            }
        });


        btnsin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                if (secondMode)
                    edt.setText(String.valueOf(Math.toDegrees(Math.asin(val))));
                else
                    edt.setText(String.valueOf(Math.sin(Math.toRadians(val))));
            }
        });

        btncos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                if (secondMode)
                    edt.setText(String.valueOf(Math.toDegrees(Math.acos(val))));
                else
                    edt.setText(String.valueOf(Math.cos(Math.toRadians(val))));
            }
        });

        btntan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                if (secondMode)
                    edt.setText(String.valueOf(Math.toDegrees(Math.atan(val))));
                else
                    edt.setText(String.valueOf(Math.tan(Math.toRadians(val))));
            }
        });



        btnsinh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.sinh(val)));            }
        });

        btncosh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.cosh(val)));            }
        });

        btntanh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(Math.tanh(val)));            }
        });

        btnrand.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(String.valueOf(Math.random()));            }
        });

        btnEE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(edt.getText().toString() + "E");
            }
        });

        btnmc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                memory=0;
            }
        });

        btnmp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                memory += Double.parseDouble(edt.getText().toString());
            }
        });

        btnmn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                memory -= Double.parseDouble(edt.getText().toString());
            }
        });

        btnmr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edt.setText(String.valueOf(memory));
            }
        });

        btnsecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                secondMode = !secondMode;
                if (secondMode) {
                    btnsin.setText("sin⁻¹");
                    btncos.setText("cos⁻¹");
                    btntan.setText("tan⁻¹");
                    btnx2.setText("x³");
                } else {
                    btnsin.setText("sin");
                    btncos.setText("cos");
                    btntan.setText("tan");
                    btnx2.setText("x²");
                }
            }
        });

        btnrad.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                radMode = !radMode;
            }
        });


        btnpn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(-val));
            }
        });

        btnprcnt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (edt.getText().toString().isEmpty()) {
                    edt.setError("Enter a number first");
                    return;
                }

                double val = Double.parseDouble(edt.getText().toString());
                edt.setText(String.valueOf(val / 100));
            }
        });









        btnequ.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = edt.getText().toString();

                if (text.isEmpty()) {
                    edt.setError("Please enter a number");
                    return;
                }

                val2 = Float.parseFloat(text);

                if (addition) {
                    edt.setText(val1 + val2 + "");
                    addition = false;
                } else if (subtraction) {
                    edt.setText(val1 - val2 + "");
                    subtraction = false;
                } else if (multiplication) {
                    edt.setText(val1 * val2 + "");
                    multiplication = false;
                } else if (division) {
                    if (val2 == 0) {
                        edt.setError("Cannot divide by zero");
                        return;
                    }
                    edt.setText(val1 / val2 + "");
                    division = false;
                } else if (isPower) {
                    edt.setText(String.valueOf(Math.pow(val1, val2)));
                    isPower = false;
                } else if (isRoot) {
                    edt.setText(String.valueOf(Math.pow(val1, 1 / val2)));
                    isRoot = false;
                }
            }
        });







    }
}