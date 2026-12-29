package com.salati.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity implements Nav.Host {

    private FrameLayout content;
    private LinearLayout bottomNav;
    private String currentTab = Nav.TAB_HOME;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getWindow() != null) {
            getWindow().setStatusBarColor(Ui.COLOR_PRIMARY);
            getWindow().setNavigationBarColor(Ui.COLOR_PRIMARY);
        }

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Ui.COLOR_BG);

        content = new FrameLayout(this);
        root.addView(content, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        bottomNav = new LinearLayout(this);
        bottomNav.setOrientation(LinearLayout.HORIZONTAL);
        bottomNav.setBackgroundColor(Ui.COLOR_PRIMARY);
        root.addView(bottomNav, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, Ui.dp(this, 64)));

        setContentView(root);
        navigateTo(Nav.TAB_HOME);
    }

    @Override
    public void navigateTo(String id) {
        currentTab = id;
        rebuildBottomNav();
        content.removeAllViews();
        View v = buildTab(id);
        content.addView(v, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT));
    }

    private void rebuildBottomNav() {
        bottomNav.removeAllViews();
        String[] ids    = {Nav.TAB_HOME, Nav.TAB_FOCUS, Nav.TAB_WORSHIP, Nav.TAB_LIFE, Nav.TAB_MORE};
        String[] labels = {"الرئيسية", "تركيزي", "عبادتي", "حياتي", "المزيد"};

        for (int i = 0; i < ids.length; i++) {
            final String id = ids[i];
            TextView tab = new TextView(this);
            tab.setText(labels[i]);
            tab.setTextSize(13);
            tab.setGravity(Gravity.CENTER);
            boolean active = id.equals(currentTab);
            tab.setTextColor(active ? Ui.COLOR_ACCENT : Ui.COLOR_BG);
            if (active) tab.setBackgroundColor(0x22000000);
            tab.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { navigateTo(id); }
            });
            bottomNav.addView(tab, new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.MATCH_PARENT, 1f));
        }
    }

    private View buildTab(String id) {
        switch (id) {
            case Nav.TAB_FOCUS:   return buildFocus();
            case Nav.TAB_WORSHIP: return buildWorship();
            case Nav.TAB_LIFE:    return buildLife();
            case Nav.TAB_MORE:    return buildMore();
            case Nav.TAB_HOME:
            default:              return buildHome();
        }
    }

    private View buildHome() {
        ScrollView sv = new ScrollView(this);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setPadding(Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16));

        ll.addView(Ui.title(this, "طمأنينة"));

        TextView sub = Ui.muted(this, "الصلاة عماد الدين — نظّم يومك حولها");
        LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        subLp.topMargin = Ui.dp(this, 2);
        ll.addView(sub, subLp);

        LinearLayout prayerCard = Ui.titleCard(this, "مواقيت الصلاة",
                "قيد الإنشاء — قريباً");
        LinearLayout.LayoutParams pcLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        pcLp.topMargin = Ui.dp(this, 16);
        ll.addView(prayerCard, pcLp);

        LinearLayout tasksCard = Ui.titleCard(this, "مهام اليوم",
                "افتح «حياتي» لإضافة مهمة");
        LinearLayout.LayoutParams tcLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        tcLp.topMargin = Ui.dp(this, 12);
        ll.addView(tasksCard, tcLp);

        sv.addView(ll);
        return sv;
    }

    private View buildFocus() {
        ScrollView sv = new ScrollView(this);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setPadding(Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16));

        ll.addView(Ui.title(this, "تركيزي"));
        ll.addView(Ui.muted(this, "أوضاع التركيز والحظر — قريباً"));

        sv.addView(ll);
        return sv;
    }

    private View buildWorship() {
        ScrollView sv = new ScrollView(this);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setPadding(Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16));

        ll.addView(Ui.title(this, "عبادتي"));
        ll.addView(Ui.muted(this, "القرآن والأذكار والسبحة — قريباً"));

        sv.addView(ll);
        return sv;
    }

    private View buildLife() {
        ScrollView sv = new ScrollView(this);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setPadding(Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16));

        ll.addView(Ui.title(this, "حياتي"));
        ll.addView(Ui.muted(this, "المهام والجدول والامتحانات — قريباً"));

        sv.addView(ll);
        return sv;
    }

    private View buildMore() {
        ScrollView sv = new ScrollView(this);
        LinearLayout ll = new LinearLayout(this);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setPadding(Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16), Ui.dp(this, 16));

        ll.addView(Ui.title(this, "المزيد"));
        ll.addView(Ui.muted(this, "رفيق طمأنينة والإعدادات — قريباً"));

        int count = DatabaseHelper.get(this).countCompanionQA();
        TextView dbInfo = Ui.muted(this, "عدد إدخالات رفيق طمأنينة: " + count);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = Ui.dp(this, 12);
        ll.addView(dbInfo, lp);

        sv.addView(ll);
        return sv;
    }
}
