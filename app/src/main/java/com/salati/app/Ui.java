package com.salati.app;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class Ui {

    public static final int COLOR_PRIMARY = 0xFF102C26;
    public static final int COLOR_ACCENT  = 0xFFC6A66B;
    public static final int COLOR_BG      = 0xFFF4F1E8;
    public static final int COLOR_SURFACE = 0xFF17211E;
    public static final int COLOR_TEXT    = 0xFF102C26;
    public static final int COLOR_MUTED   = 0xFF6B7A75;
    public static final int COLOR_CARD    = 0xFFFFFFFF;
    public static final int COLOR_DANGER  = 0xFFB3261E;
    public static final int COLOR_OK      = 0xFF2E7D32;

    public static int dp(Context c, float v) {
        return (int) (v * c.getResources().getDisplayMetrics().density + 0.5f);
    }

    public static GradientDrawable rounded(int color, float radiusDp, Context c) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(c, radiusDp));
        return g;
    }

    public static GradientDrawable rounded(int color, float radiusDp,
                                           int strokeColor, float strokeWidthDp, Context c) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(dp(c, radiusDp));
        g.setStroke(dp(c, strokeWidthDp), strokeColor);
        return g;
    }

    public static TextView title(Context c, String s) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
        t.setTextColor(COLOR_TEXT);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        return t;
    }

    public static TextView body(Context c, String s) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        t.setTextColor(COLOR_TEXT);
        t.setLineSpacing(dp(c, 4), 1f);
        return t;
    }

    public static TextView muted(Context c, String s) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        t.setTextColor(COLOR_MUTED);
        return t;
    }

    public static LinearLayout card(Context c) {
        LinearLayout card = new LinearLayout(c);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(c, 16), dp(c, 16), dp(c, 16), dp(c, 16));
        card.setBackground(rounded(COLOR_CARD, 16, c));
        card.setElevation(dp(c, 2));
        return card;
    }

    public static LinearLayout titleCard(Context c, String title, String subtitle) {
        LinearLayout card = card(c);
        card.addView(title(c, title));
        if (subtitle != null && !subtitle.isEmpty()) {
            TextView sub = muted(c, subtitle);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.topMargin = dp(c, 4);
            card.addView(sub, lp);
        }
        return card;
    }

    public static TextView sectionTitle(Context c, String s) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        t.setTextColor(COLOR_ACCENT);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setGravity(Gravity.START);
        return t;
    }

    public static void toast(Context c, String s) {
        Toast.makeText(c, s, Toast.LENGTH_SHORT).show();
    }

    private Ui() {}
}
