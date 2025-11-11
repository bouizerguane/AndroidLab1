package ma.ens.lab1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private int compteur;
    private Button btn_toast;
    private EditText txt_count;
    private Button btn_count;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn_toast = findViewById(R.id.btn_toast);
        btn_count = findViewById(R.id.btn_count);
        txt_count = findViewById(R.id.txt_count);

        btn_toast.setOnClickListener(v -> {
            Toast.makeText(MainActivity.this, "Toast", Toast.LENGTH_LONG).show();
        });

        btn_count.setOnClickListener(v -> {
            compteur = Integer.parseInt(txt_count.getText().toString());
            compteur ++;
            txt_count.setText(String.valueOf(compteur));
        });


    }
}