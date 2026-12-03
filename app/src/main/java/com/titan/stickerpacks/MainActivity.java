
package com.titan.stickerpacks;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    int background = Color.rgb(15, 18, 30);
    int purple = Color.rgb(130, 75, 220);
    int white = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        main.setGravity(Gravity.CENTER);
        main.setPadding(25, 35, 25, 35);
        main.setBackgroundColor(background);
        main.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView title = new TextView(this);
        title.setText("تايتن لحزم الملصقات");
        title.setTextSize(27);
        title.setTextColor(white);
        title.setTypeface(null, Typeface.BOLD);
        title.setGravity(Gravity.CENTER);

        TextView subtitle = new TextView(this);
        subtitle.setText("أنشئ حزم ملصقاتك وأضفها إلى واتساب");
        subtitle.setTextSize(15);
        subtitle.setTextColor(Color.LTGRAY);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 12, 0, 35);

        main.addView(title);
        main.addView(subtitle);

        addButton(main, "＋ إنشاء حزمة جديدة");
        addButton(main, "▣ حزم ملصقاتي");
        addButton(main, "✦ إضافة حزمة إلى واتساب");

        TextView footer = new TextView(this);
        footer.setText("TITAN BOT");
        footer.setTextColor(purple);
        footer.setTextSize(14);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, 55, 0, 0);

        main.addView(footer);

        setContentView(main);
    }

    private void addButton(LinearLayout layout, String text) {
        TextView button = new TextView(this);
        button.setText(text);
        button.setTextSize(17);
        button.setTextColor(white);
        button.setGravity(Gravity.CENTER);
        button.setPadding(15, 20, 15, 20);
        button.setBackgroundColor(purple);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );

        params.setMargins(0, 10, 0, 10);
        layout.addView(button, params);
    }
}
