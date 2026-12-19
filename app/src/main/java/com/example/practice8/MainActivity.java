
package com.example.practice8;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.practice8.databinding.ActivityMainBinding;

import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private String currentCategory;

    private final ActivityResultLauncher<String> exportLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.CreateDocument("text/plain"),
                    uri -> {
                        if (uri != null) {
                            writeMenuToFile(uri);
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        showTraining();

        binding.tabTraining.setOnClickListener(v -> showTraining());

        binding.tabTrainers.setOnClickListener(v -> showTrainers());

        binding.tabMembership.setOnClickListener(v -> showMembership());

        binding.btnShare.setOnClickListener(v -> shareData());

        binding.btnExport.setOnClickListener(v -> showExportDialog());

        binding.btnAbout.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AboutActivity.class
            );

            startActivity(intent);
        });
    }

    private void showTraining() {

        currentCategory = getString(R.string.category_training);

        binding.item1.setText(R.string.training_1);
        binding.item2.setText(R.string.training_2);
        binding.item3.setText(R.string.training_3);

        binding.info1.setText(R.string.time_1);
        binding.info2.setText(R.string.time_2);
        binding.info3.setText(R.string.time_3);

        binding.info3.setTextColor(
                getColor(R.color.sport_accent)
        );

        selectTab(1);
    }

    private void showTrainers() {

        currentCategory = getString(R.string.category_trainers);

        binding.item1.setText(R.string.trainer_1);
        binding.item2.setText(R.string.trainer_2);
        binding.item3.setText(R.string.trainer_3);

        binding.info1.setText(R.string.trainer_info_1);
        binding.info2.setText(R.string.trainer_info_2);
        binding.info3.setText(R.string.trainer_info_3);

        binding.info3.setTextColor(
                getColor(R.color.sport_accent)
        );

        selectTab(2);
    }

    private void showMembership() {

        currentCategory = getString(R.string.category_membership);

        binding.item1.setText(R.string.membership_1);
        binding.item2.setText(R.string.membership_2);
        binding.item3.setText(R.string.membership_3);

        binding.info1.setText(R.string.price_1);
        binding.info2.setText(R.string.price_2);
        binding.info3.setText(R.string.price_3);

        binding.info3.setTextColor(
                getColor(R.color.sport_sale)
        );

        selectTab(3);
    }

    private void selectTab(int tab) {

        binding.tabTraining.setBackgroundColor(
                getColor(R.color.sport_light)
        );

        binding.tabTrainers.setBackgroundColor(
                getColor(R.color.sport_light)
        );

        binding.tabMembership.setBackgroundColor(
                getColor(R.color.sport_light)
        );

        binding.tabTraining.setTextColor(
                getColor(R.color.sport_text)
        );

        binding.tabTrainers.setTextColor(
                getColor(R.color.sport_text)
        );

        binding.tabMembership.setTextColor(
                getColor(R.color.sport_text)
        );

        if (tab == 1) {

            binding.tabTraining.setBackgroundColor(
                    getColor(R.color.sport_primary)
            );

            binding.tabTraining.setTextColor(
                    getColor(R.color.white)
            );

        } else if (tab == 2) {

            binding.tabTrainers.setBackgroundColor(
                    getColor(R.color.sport_primary)
            );

            binding.tabTrainers.setTextColor(
                    getColor(R.color.white)
            );

        } else {

            binding.tabMembership.setBackgroundColor(
                    getColor(R.color.sport_primary)
            );

            binding.tabMembership.setTextColor(
                    getColor(R.color.white)
            );
        }
    }

    private String getClubData() {

        return getString(R.string.app_name) + "\n"
                + getString(
                R.string.export_category,
                currentCategory
        )
                + "\n"
                + binding.item1.getText() + " — "
                + binding.info1.getText() + "\n"
                + binding.item2.getText() + " — "
                + binding.info2.getText() + "\n"
                + binding.item3.getText() + " — "
                + binding.info3.getText() + "\n";
    }

    private void shareData() {

        Intent intent = new Intent(Intent.ACTION_SEND);

        intent.setType("text/plain");

        intent.putExtra(
                Intent.EXTRA_TEXT,
                getClubData()
        );

        startActivity(
                Intent.createChooser(
                        intent,
                        getString(R.string.btn_share)
                )
        );
    }

    private void showExportDialog() {

        new AlertDialog.Builder(this)

                .setTitle(R.string.dialog_export_title)

                .setMessage(R.string.dialog_export_message)

                .setNegativeButton(
                        android.R.string.cancel,
                        null
                )

                .setPositiveButton(
                        android.R.string.ok,
                        (dialog, which) -> exportLauncher.launch(
                                getString(R.string.export_filename)
                        )
                )

                .show();
    }

    private void writeMenuToFile(Uri uri) {

        String text = getString(
                R.string.export_theme,
                getString(R.string.theme_name)
        ) + getClubData();

        try (OutputStream out =
                     getContentResolver().openOutputStream(uri)) {

            if (out != null) {

                out.write(
                        text.getBytes(StandardCharsets.UTF_8)
                );

                Toast.makeText(
                        this,
                        R.string.export_success,
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                Toast.makeText(
                        this,
                        R.string.export_error,
                        Toast.LENGTH_SHORT
                ).show();
            }

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    R.string.export_error,
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
