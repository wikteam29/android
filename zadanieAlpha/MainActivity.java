package com.example.alphazadanie;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private final int BASE_COLOR = Color.parseColor("#121212");
    private final int PANEL_BG = Color.parseColor("#3F51B5");
    private final int PANEL_TEXT = Color.parseColor("#FFFFFF");
    private SeekBar seekAlpha;
    private TextView tvInfo;
    private TextView textZmieniany;
    private View kwadrat;
    private TextView tvSquareInfo;
    private Button buttonMinus;
    private Button buttonPlus;
    private int squarePercent = 100;
    private LinearLayout panel;
    private TextView panelText;
    private SeekBar seekPanel;
    private TextView tvPanelInfo;
    private RadioGroup radioGroup;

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

        seekAlpha = findViewById(R.id.seekAlpha);
        textZmieniany = findViewById(R.id.textZmieniany);
        tvInfo = findViewById(R.id.tvInfo);
        applyAlpha(100);

        seekAlpha.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                applyAlpha(progress);
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        kwadrat = findViewById(R.id.kwadrat);
        tvSquareInfo = findViewById(R.id.tvSquareInfo);
        buttonMinus = findViewById(R.id.buttonMinus);
        buttonPlus = findViewById(R.id.buttonPlus);
        applySquareAlpha();

        buttonMinus.setOnClickListener(v -> {
            squarePercent -= 10;
            applySquareAlpha();
        });

        buttonPlus.setOnClickListener(v -> {
            squarePercent += 10;
            applySquareAlpha();
        });

        panel = findViewById(R.id.panel);
        panelText = findViewById(R.id.panelText);
        seekPanel = findViewById(R.id.seekPanel);
        tvPanelInfo = findViewById(R.id.tvPanelInfo);
        radioGroup = findViewById(R.id.radioGroup);
        applyPanelAlpha(100);

        seekPanel.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                applyPanelAlpha(progress);
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) { }

            @Override public void onStopTrackingTouch(SeekBar seekBar) { }
        });

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> applyPanelAlpha(seekPanel.getProgress()));
    }

    private void applyAlpha(int percent) {
        int alpha = 255 * percent / 100;
        tvInfo.setText("Przezroczystość tekstu: " + percent + "%");
        textZmieniany.setTextColor(ColorUtils.setAlphaComponent(BASE_COLOR, alpha));
    }

    private void applySquareAlpha() {
        kwadrat.setAlpha(squarePercent / 100f);
        tvSquareInfo.setText("Przezroczystość kwadratu: " + squarePercent + "%");
        buttonMinus.setEnabled(squarePercent > 0);
        buttonPlus.setEnabled(squarePercent < 100);
    }

    private void applyPanelAlpha(int percent) {
        int alpha = 255 * percent / 100;

        panel.setAlpha(1f);
        panel.setBackgroundColor(PANEL_BG);
        panelText.setTextColor(PANEL_TEXT);

        int checked = radioGroup.getCheckedRadioButtonId();
        if (checked == R.id.radioBg) {
            panel.setBackgroundColor(ColorUtils.setAlphaComponent(PANEL_BG, alpha));
        } else if (checked == R.id.radioText) {
            panelText.setTextColor(ColorUtils.setAlphaComponent(PANEL_TEXT, alpha));
        } else {
            panel.setAlpha(percent / 100f);
        }

        tvPanelInfo.setText("Przezroczystość: " + percent + "%");
    }
}
