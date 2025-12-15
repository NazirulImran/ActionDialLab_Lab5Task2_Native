package s72574.lab5.actiondiallab;

import android.os.Bundle;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Button btnDial;
    //add button for calling police, ambulance or fire department
    Button btnPolice, btnAmbulance, btnFire;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etPhone = findViewById(R.id.etPhone);
        btnDial = findViewById(R.id.btnDial);
        btnPolice = findViewById(R.id.btnPolice);
        btnAmbulance = findViewById(R.id.btnAmbulance);
        btnFire = findViewById(R.id.btnFire);

        //read the input from the user
        btnDial.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phoneNumber = etPhone.getText().toString().trim();
                if (phoneNumber.isEmpty()) { //if the phone number field is empty, show a toast message
                    Toast.makeText(MainActivity.this,     //--> default code
                            "Please enter a phone number", //--> default code
                            Toast.LENGTH_SHORT).show(); //--> default code
                    return;
                    //phoneNumber = "999"; --> Task 1 code (this code is to set the phone number as 999 if the phone number field is empty)
                } dialNumber(phoneNumber); // this is to dial the number (open the call app, dial it there)

//                //check if number start with "0..." and add "+60" (Task 2)
                if (phoneNumber.startsWith("0")){
                    phoneNumber = "+60" + phoneNumber.substring(1); //remove the first 0 and replace with +60
                }


            }
        });

        btnPolice.setOnClickListener(v -> dialNumber("999")); //set the phone number for PDRM as 999
        btnAmbulance.setOnClickListener(v -> dialNumber("991")); //set the phone number for Ambulance as 991
        btnFire.setOnClickListener(v -> dialNumber("994")); //set the phone number for Fire Departmetn (BOMBA) as 994
    }

    private void dialNumber(String phoneNumber) {
        if (phoneNumber.isEmpty()) return;
        Intent dialIntent = new Intent(Intent.ACTION_DIAL);
        dialIntent.setData(Uri.parse("tel:" + phoneNumber)); //if phone number field is not empty, dial it in call app

        startActivity(dialIntent);

    }


}
