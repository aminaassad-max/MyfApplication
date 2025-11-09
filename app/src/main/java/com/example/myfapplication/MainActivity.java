package com.example.myfapplication;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.service.voice.VoiceInteractionSession;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;



import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.example.myfapplication.R;


import com.google.android.material.appbar.MaterialToolbar;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public abstract class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    private DrawerLayout drawerLayout;

    // Déclaration des widgets
    EditText et;
    TextView tv;
    Button btnclear, btnef, btnopen, btnclose, btndiv, btntime, btnminus, btnplus, btnequal, btncoma;
    Button btn0, btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9;
    LinearLayout linearLayout;

    // Déclaration des composants du menu



    NavigationView navigationView;
    ActionBarDrawerToggle toogle;


    Toolbar toolbar;

    Intent intent;



    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        int id = menuItem.getItemId();

        if (id == R.id.nav_home) {
            // Ici tu peux rester sur l'activité principale

        } else if (id == R.id.nav_calc) {
            Intent intentCalc = new Intent(MainActivity.this, MainActivityCalc.class);
            startActivity(intentCalc);

        } else if (id == R.id.nav_dict) {
            Intent intentDict = new Intent(MainActivity.this, DictionaryActivity.class);
            startActivity(intentDict);

        } else if (id == R.id.nav_chat) {
            Intent intentChat = new Intent(MainActivity.this, ChatActivity.class);
            startActivity(intentChat);

        } else if (id == R.id.nav_login) {
            Intent intentLogin = new Intent(MainActivity.this, LoginActivity.class);
            startActivity(intentLogin);

        } else if (id == R.id.nav_profile) {
            Intent intentProfile = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intentProfile);

        } else if (id == R.id.nav_logout) {
            // Exemple : déconnexion
            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.nav_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this app!");
            startActivity(Intent.createChooser(shareIntent, "Share via"));

        } else if (id == R.id.nav_rate) {
            Toast.makeText(this, "Rate Us clicked", Toast.LENGTH_SHORT).show();

        } else {
            // Aucun item ne correspond
        }


        // Fermer le Drawer après le clic
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate ( savedInstanceState );
        EdgeToEdge.enable ( this );
        setContentView ( R.layout.activity_main );

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        toolbar = findViewById(R.id.topAppBar);
        et = findViewById ( R.id.et );
        tv = findViewById ( R.id.tv );
        ConstraintLayout layout = findViewById ( R.id.main );
        Menu menu= navigationView.getMenu();
        menu.findItem(R.id.nav_logout).setVisible(false);
        menu.findItem(R.id.nav_profile).setVisible(false);
        navigationView.bringToFront();
        toogle = new ActionBarDrawerToggle(this, drawerLayout,toolbar , R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toogle);
        toogle.syncState();
        navigationView.setNavigationItemSelectedListener(this);
        navigationView.setCheckedItem(R.id.nav_home);


        // --- Boutons
        btnclear = findViewById ( R.id.btnclear );
        btnef = findViewById ( R.id.btnef );
        btnopen = findViewById ( R.id.btnopen );
        btnclose = findViewById ( R.id.btnclose );
        btndiv = findViewById ( R.id.btndiv );
        btntime = findViewById ( R.id.btntime );
        btnminus = findViewById ( R.id.btnminus );
        btnplus = findViewById ( R.id.btnplus );
        btnequal = findViewById ( R.id.btnequal );
        btncoma = findViewById ( R.id.btncoma );

        btn0 = findViewById ( R.id.btn0 );
        btn1 = findViewById ( R.id.btn1 );
        btn2 = findViewById ( R.id.btn2 );
        btn3 = findViewById ( R.id.btn3 );
        btn4 = findViewById ( R.id.btn4 );
        btn5 = findViewById ( R.id.btn5 );
        btn6 = findViewById ( R.id.btn6 );
        btn7 = findViewById ( R.id.btn7 );
        btn8 = findViewById ( R.id.btn8 );
        btn9 = findViewById ( R.id.btn9 );

        // --- Ajout du texte au champ EditText
        View.OnClickListener listener = v -> {
            Button b = (Button) v;
            et.append ( b.getText ( ).toString ( ) );
        };

        btn0.setOnClickListener ( listener );
        btn1.setOnClickListener ( listener );
        btn2.setOnClickListener ( listener );
        btn3.setOnClickListener ( listener );
        btn4.setOnClickListener ( listener );
        btn5.setOnClickListener ( listener );
        btn6.setOnClickListener ( listener );
        btn7.setOnClickListener ( listener );
        btn8.setOnClickListener ( listener );
        btn9.setOnClickListener ( listener );

        btnplus.setOnClickListener ( listener );
        btnminus.setOnClickListener ( listener );
        btntime.setOnClickListener ( v -> et.append ( "*" ) ); // pour le moteur de calcul
        btndiv.setOnClickListener ( v -> et.append ( "/" ) );
        btncoma.setOnClickListener ( listener );
        btnopen.setOnClickListener ( listener );
        btnclose.setOnClickListener ( listener );

        // --- Effacer un seul caractère
        btnef.setOnClickListener ( v -> {
            String text = et.getText ( ).toString ( );
            if (!text.isEmpty ( )) et.setText ( text.substring ( 0, text.length ( ) - 1 ) );
        } );

        // --- Effacer tout
        btnclear.setOnClickListener ( v -> {
            et.setText ( "" );
            tv.setText ( "" );
        } );

        // --- Calculer le résultat
        btnequal.setOnClickListener ( v -> {
            String expression = et.getText ( ).toString ( );
            try {
                double result = evaluateExpression ( expression );
                tv.setText ( expression + " = " + result );
                et.setText ( String.valueOf ( result ) );
            } catch (Exception e) {
                Toast.makeText ( this, "Expression invalide", Toast.LENGTH_SHORT ).show ( );
            }
        } );
        // Dans onCreate()
        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Fermer le Drawer si ouvert
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    // Sinon, faire le retour classique
                    setEnabled(false); // désactive temporairement ce callback
                    VoiceInteractionSession onBackPressedDispatcher = null;
                    onBackPressedDispatcher.onBackPressed(); // déclenche le comportement par défaut
                }
            }
        };

// Ajouter le callback au dispatcher
        getOnBackPressedDispatcher().addCallback(this, callback);

    }

    // --- Fonction pour évaluer l’expression avec parenthèses
    // Remplacer l'ancienne méthode evaluateExpression par celle-ci
    private double evaluateExpression(String expr) throws Exception {
        if (expr == null || expr.trim().isEmpty()) throw new Exception("Empty");

        // Normalisations : × ÷ -> * / ; virgule -> point ; enlever espaces
        expr = expr.replace('×', '*').replace('÷', '/').replace(',', '.').replace(" ", "");

        // Tokenisation (nombres, opérateurs, parenthèses)
        List<String> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        String lastToken = null;

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if ((c >= '0' && c <= '9') || c == '.') {
                number.append(c);
                lastToken = "NUMBER";
                continue;
            }

            // flush number if present
            if (number.length() > 0) {
                tokens.add(number.toString());
                number.setLength(0);
            }

            if (c == '+' || c == '*' || c == '/' ) {
                tokens.add(Character.toString(c));
                lastToken = Character.toString(c);
            } else if (c == '-') {
                // gérer le moins unaire : si début ou après opérateur ou '(' => c'est unaire
                if (lastToken == null || lastToken.equals("(") || lastToken.equals("+")
                        || lastToken.equals("-") || lastToken.equals("*") || lastToken.equals("/")) {
                    // unary minus -> insert 0 avant
                    tokens.add("0");
                }
                tokens.add("-");
                lastToken = "-";
            } else if (c == '(' || c == ')') {
                tokens.add(Character.toString(c));
                lastToken = Character.toString(c);
            } else {
                throw new Exception("Caractère invalide: " + c);
            }
        }
        if (number.length() > 0) tokens.add(number.toString());

        // Shunting-yard -> convertir tokens infix en RPN
        List<String> output = new ArrayList<>();
        Stack<String> ops = new Stack<>();

        Map<String, Integer> prec = new HashMap<>();
        prec.put("+", 1);
        prec.put("-", 1);
        prec.put("*", 2);
        prec.put("/", 2);

        for (String tok : tokens) {
            if (tok.matches("\\d+(\\.\\d+)?")) {
                output.add(tok);
            } else if (prec.containsKey(tok)) {
                while (!ops.isEmpty() && prec.containsKey(ops.peek()) &&
                        prec.get(ops.peek()) >= prec.get(tok)) {
                    output.add(ops.pop());
                }
                ops.push(tok);
            } else if (tok.equals("(")) {
                ops.push(tok);
            } else if (tok.equals(")")) {
                boolean foundLeft = false;
                while (!ops.isEmpty()) {
                    String op = ops.pop();
                    if (op.equals("(")) { foundLeft = true; break; }
                    output.add(op);
                }
                if (!foundLeft) throw new Exception("Parenthèse fermante sans ouvrante");
            } else {
                throw new Exception("Token invalide: " + tok);
            }
        }
        while (!ops.isEmpty()) {
            String op = ops.pop();
            if (op.equals("(") || op.equals(")")) throw new Exception("Parenthèse sans correspondance");
            output.add(op);
        }

        // Évaluer RPN
        Stack<Double> stack = new Stack<>();
        for (String tok : output) {
            if (tok.matches("\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(tok));
            } else if (prec.containsKey(tok)) {
                if (stack.size() < 2) throw new Exception("Expression incomplète");
                double b = stack.pop();
                double a = stack.pop();
                double res;
                switch (tok) {
                    case "+": res = a + b; break;
                    case "-": res = a - b; break;
                    case "*": res = a * b; break;
                    case "/":
                        if (b == 0) throw new Exception("Division par zéro");
                        res = a / b; break;
                    default: throw new Exception("Opérateur inconnu: " + tok);
                }
                stack.push(res);
            } else {
                throw new Exception("RPN token invalide: " + tok);
            }
        }

        if (stack.size() != 1) throw new Exception("Expression invalide");
        return stack.pop();
    }


    // --- Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.calc_standard) {
            Snackbar.make(linearLayout, "Mode Standard", Snackbar.LENGTH_LONG)
                    .setAction("Annuler", new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            Snackbar.make(linearLayout, "Opération annulée", Snackbar.LENGTH_LONG)
                                    .setTextColor(Color.RED)
                                    .setBackgroundTint(Color.YELLOW)
                                    .show();
                        }
                    })
                    .setActionTextColor(Color.RED)
                    .setTextColor(Color.GREEN)
                    .show();
            return true;

        } else if (id == R.id.calc_scientifique) {
            Snackbar.make(linearLayout, "Mode Scientifique", Snackbar.LENGTH_LONG).show();
            return true;

        } else if (id == R.id.calc_graphique) {
            Snackbar.make(linearLayout, "Mode Graphique", Snackbar.LENGTH_LONG).show();
            return true;

        } else if (id == R.id.calc_programmeur) {
            Snackbar.make(linearLayout, "Mode Programmeur", Snackbar.LENGTH_LONG).show();
            return true;

        } else if (id == R.id.calc_devise) {
            Snackbar.make(linearLayout, "Conversion Devise", Snackbar.LENGTH_LONG).show();
            return true;

        } else if (id == R.id.calc_volume) {
            Snackbar.make(linearLayout, "Conversion Volume", Snackbar.LENGTH_LONG).show();
            return true;

        } else if (id == R.id.calc_longueur) {
            Snackbar.make(linearLayout, "Conversion Longueur", Snackbar.LENGTH_LONG).show();
            return true;

        } else if (id == R.id.calc_poidsetmasse) {
            Snackbar.make(linearLayout, "Conversion Poids et Masse", Snackbar.LENGTH_LONG).show();
            return true;

        } else if (id == R.id.calc_temperature) {
            Snackbar.make(linearLayout, "Conversion Température", Snackbar.LENGTH_LONG).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }


}