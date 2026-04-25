package projet.fst.ma.app;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import projet.fst.ma.app.classes.Etudiant;
import projet.fst.ma.app.service.EtudiantService;

public class MainActivity extends AppCompatActivity {

    private EditText nomm;
    private EditText prenoom;
    private EditText identifianttt;
    private TextView Resss;

    // Méthode pour vider les champs après l’ajout
    private void clear() {
        nomm.setText("");
        prenoom.setText("");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        final EtudiantService etu_ser = new EtudiantService(this);

        nomm = findViewById(R.id.nom);
        prenoom = findViewById(R.id.prenom);
        Button add = findViewById(R.id.bn);

        identifianttt = findViewById(R.id.id);
        
        // Note: I'm keeping the IDs from the XML (R.id.load, R.id.delete) 
        // as they must match the activity_main.xml file exactly.
        Button rechercherrr = findViewById(R.id.load);
        Button supprimerrr = findViewById(R.id.delete);
        Resss = findViewById(R.id.res);

        add.setOnClickListener(v -> {
            etu_ser.create(new Etudiant(nomm.getText().toString(), prenoom.getText().toString()));
            clear();

            for (Etudiant etu : etu_ser.findAll()) {
                Log.d(String.valueOf(etu.getId()), etu.getNom() + " " + etu.getPrenom());
            }

            Toast.makeText(MainActivity.this, "Étudiant ajouté", Toast.LENGTH_SHORT).show();
        });

        rechercherrr.setOnClickListener(viewerrr -> {
            String txt = identifianttt.getText().toString().trim();
            if (txt.isEmpty()) {
                Resss.setText("");
                Toast.makeText(MainActivity.this, "Saisir un id", Toast.LENGTH_SHORT).show();
                return;
            }

            Etudiant etuu = etu_ser.findById(Integer.parseInt(txt));
            if (etuu == null) {
                Resss.setText("");
                Toast.makeText(MainActivity.this, "Étudiant introuvable", Toast.LENGTH_SHORT).show();
                return;
            }

            Resss.setText(String.format("%s %s", etuu.getNom(), etuu.getPrenom()));
        });

        supprimerrr.setOnClickListener(viewerrrr -> {
            String txt = identifianttt.getText().toString().trim();
            if (txt.isEmpty()) {
                Toast.makeText(MainActivity.this, "Saisir un id", Toast.LENGTH_SHORT).show();
                return;
            }

            Etudiant etuu = etu_ser.findById(Integer.parseInt(txt));
            if (etuu == null) {
                Toast.makeText(MainActivity.this, "Aucun étudiant à supprimer", Toast.LENGTH_SHORT).show();
                return;
            }

            etu_ser.delete(etuu);
            Resss.setText("");
            Toast.makeText(MainActivity.this, "Étudiant supprimé", Toast.LENGTH_SHORT).show();
        });
    }
}
