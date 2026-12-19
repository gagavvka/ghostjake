package com.ghostjake.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private final int BG = Color.rgb(12, 12, 16);
    private final int PANEL = Color.rgb(25, 24, 31);
    private final int RED = Color.rgb(235, 45, 62);
    private LinearLayout content;
    private TextView pageTitle;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(18), dp(18), dp(12));
        root.setBackgroundColor(BG);

        TextView logo = new TextView(this);
        logo.setText("GHOSTJ AKE");
        logo.setTextColor(RED);
        logo.setTextSize(25);
        logo.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo, new LinearLayout.LayoutParams(-1, dp(48)));

        TextView sub = new TextView(this);
        sub.setText("STANDOFF 2  •  COMPANION APP");
        sub.setTextColor(Color.LTGRAY);
        sub.setTextSize(10);
        sub.setGravity(Gravity.CENTER);
        root.addView(sub, new LinearLayout.LayoutParams(-1, dp(25)));

        LinearLayout nav = new LinearLayout(this);
        nav.setOrientation(LinearLayout.HORIZONTAL);
        String[] tabs = {"HOME", "SKINS", "TRAIN", "SETTINGS"};
        for (String t : tabs) {
            Button btn = new Button(this);
            btn.setText(t);
            btn.setTextSize(9);
            btn.setTextColor(Color.WHITE);
            btn.setAllCaps(false);
            btn.setBackground(tint(PANEL, 12));
            LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, dp(46), 1);
            p.setMargins(dp(2), dp(8), dp(2), dp(10));
            nav.addView(btn, p);
            btn.setOnClickListener(v -> showPage(t));
        }
        root.addView(nav);

        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
        showPage("HOME");
    }

    private void showPage(String page) {
        content.removeAllViews();
        if (page.equals("HOME")) {
            header("WELCOME TO GHOSTJAKE");
            card("YOUR COMPANION", "A clean mobile hub for your Standoff 2 collection and practice.");
            card("SKIN MANAGER", "Browse your favorite looks, save loadout ideas and organize wishlists.");
            card("TRAINING", "Use the practice tools to track drills and improve consistency.");
            card("STATUS", "Build 1.0  •  Android  •  Offline");
        } else if (page.equals("SKINS")) {
            header("SKIN MANAGER");
            card("MY COLLECTION", "Add your favorite weapon skins to a personal wishlist.");
            card("LOADOUT IDEAS", "Create themed combinations and keep notes for each setup.");
            card("PREVIEW", "Visual collection organizer only. It does not change in-game inventory or grant items.");
            addButton("ADD TO WISHLIST", () -> inputDialog());
        } else if (page.equals("TRAIN")) {
            header("AIM TRAINER");
            card("REACTION DRILL", "Practice reaction timing outside the game.");
            card("DAILY ROUTINE", "• 5 min tracking practice\n• 5 min flick practice\n• 5 min accuracy review");
            card("FAIR PLAY", "No game injection, auto-aim, wallhack or gameplay modification.");
        } else {
            header("SETTINGS");
            card("LOOK & FEEL", "Theme: Black / Red\nAccent: Crimson\nVersion: 1.0");
            card("SENSITIVITY NOTES", "Save your preferred sensitivity values here. Changes are notes only and are not applied to the game.");
            card("ABOUT", "GHOSTJAKE is an independent companion app and is not affiliated with Standoff 2.");
        }
    }

    private void header(String s) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextColor(Color.WHITE); t.setTextSize(19);
        t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        t.setPadding(0, dp(10), 0, dp(14));
        content.addView(t);
    }
    private void card(String title, String body) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(14), dp(16), dp(14));
        box.setBackground(tint(PANEL, 16));
        TextView h = new TextView(this);
        h.setText(title); h.setTextColor(RED); h.setTextSize(13);
        h.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        box.addView(h);
        TextView b = new TextView(this);
        b.setText(body); b.setTextColor(Color.rgb(218,218,224)); b.setTextSize(13);
        b.setPadding(0, dp(8), 0, 0);
        box.addView(b);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 0, 0, dp(12));
        content.addView(box, p);
    }
    private void addButton(String label, Runnable action) {
        Button b = new Button(this); b.setText(label); b.setTextColor(Color.WHITE);
        b.setBackground(tint(RED, 14));
        content.addView(b, new LinearLayout.LayoutParams(-1, dp(52)));
        b.setOnClickListener(v -> action.run());
    }
    private void inputDialog() {
        EditText e = new EditText(this);
        e.setHint("Например: AKR — любимый скин");
        new android.app.AlertDialog.Builder(this)
            .setTitle("Добавить в список")
            .setView(e)
            .setNegativeButton("Отмена", null)
            .setPositiveButton("Сохранить", (d, w) -> {
                String s = e.getText().toString().trim();
                if (!s.isEmpty()) card("WISHLIST ITEM", s);
            }).show();
    }
    private GradientDrawable tint(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius)); return d;
    }
    private int dp(int x) { return (int)(x * getResources().getDisplayMetrics().density + 0.5f); }
}
