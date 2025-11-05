package moviles.pablohiguero.ejerciciointents2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button btnSecond, btnThird;
    private RadioGroup radioGroup;
    private ImageView imgView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnSecond = findViewById(R.id.buttonFirst);
        btnThird = findViewById(R.id.buttonSecond);
        radioGroup = findViewById(R.id.radioGroup);
        imgView = findViewById(R.id.imageView);
        ((RadioButton) findViewById(R.id.rbtDragon)).setChecked(true);
        imgView.setImageResource(R.drawable.dragon);
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            String personaje = bundle.getString("personaje");
            if (personaje != null && !personaje.isEmpty()) {
                switch (personaje) {
                    case "Dragon":
                        radioGroup.check(R.id.rbtDragon);
                        imgView.setImageResource(R.drawable.dragon);
                        break;
                    case "Leprechaun":
                        radioGroup.check(R.id.rbtLeprechaun);
                        imgView.setImageResource(R.drawable.leprechaun);
                        break;
                    case "Vampire":
                        radioGroup.check(R.id.rbtVampire);
                        imgView.setImageResource(R.drawable.vampire);
                        break;
                    default:
                        radioGroup.check(R.id.rbtDragon);
                        imgView.setImageResource(R.drawable.dragon);
                        break;
                }
            }
        }
        btnSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = radioGroup.getCheckedRadioButtonId();
                RadioButton selectedRadio = findViewById(selectedId);
                String personaje = selectedRadio.getText().toString();
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("personaje", personaje);
                startActivity(intent);
            }
        });
        btnThird.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = radioGroup.getCheckedRadioButtonId();
                RadioButton selectedRadio = findViewById(selectedId);
                String personaje = selectedRadio.getText().toString();
                Intent intent = new Intent(MainActivity.this, ThirdActivity.class);
                intent.putExtra("personaje", personaje);
                startActivity(intent);
            }
        });
    }
}