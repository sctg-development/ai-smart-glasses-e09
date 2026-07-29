package com.watchfun.base;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.j;
import defpackage.mh8;
import defpackage.p84;
import defpackage.qfh;
import defpackage.sd7;
import defpackage.sp0;
import defpackage.us0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseActivity<T extends qfh> extends AppCompatActivity implements us0 {
    private static boolean theme = false;
    private static sd7 themeDelegate;
    protected T binding;
    private sp0 mBaseLifecycle;
    protected String mFrom;

    public static void setThemeDelegate(sd7 sd7Var, boolean z) {
        themeDelegate = sd7Var;
        theme = z;
    }

    @Override // defpackage.us0
    public void addNetDisposable(p84 p84Var) {
        this.mBaseLifecycle.addNetDisposable(p84Var);
    }

    public String getPageName() {
        return getClass().getName();
    }

    public abstract T getViewBinding();

    @Override // defpackage.us0
    public j getViewLifecycle() {
        return getLifecycle();
    }

    public void initData() {
    }

    public void initFrom() {
    }

    public void initVariables() {
    }

    public void initView() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        sd7 sd7Var = themeDelegate;
        if (sd7Var != null) {
            sd7Var.initTheme(this);
            themeDelegate.setStatusBarDark(this, theme, false, false);
        }
        requestWindowFeature(1);
        mh8.setLanguage(this);
        super.onCreate(bundle);
        T t = (T) getViewBinding();
        this.binding = t;
        if (t != null) {
            setContentView(t.getRoot());
        }
        this.mBaseLifecycle = new sp0();
        getLifecycle().addObserver(this.mBaseLifecycle);
        initVariables();
        initView(bundle);
        initView();
        initData();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    public void showDialogFragment(DialogFragment dialogFragment) {
        showDialogFragment(dialogFragment, dialogFragment.getTag() != null ? dialogFragment.getTag() : dialogFragment.getClass().getSimpleName());
    }

    public void initView(Bundle bundle) {
    }

    public void showDialogFragment(DialogFragment dialogFragment, String str) {
        dialogFragment.show(getSupportFragmentManager(), str);
    }
}
