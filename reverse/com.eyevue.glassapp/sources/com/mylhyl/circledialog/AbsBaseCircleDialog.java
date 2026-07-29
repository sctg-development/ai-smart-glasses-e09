package com.mylhyl.circledialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import defpackage.it5;
import defpackage.l1b;
import defpackage.m92;
import defpackage.ox1;
import defpackage.px1;
import defpackage.ztf;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbsBaseCircleDialog extends DialogFragment {
    public static final String Y = "circle:baseGravity";
    public static final String Z = "circle:baseTouchOut";
    public static final String g1 = "circle:baseCanceledBack";
    public static final String h1 = "circle:baseWidth";
    public static final String i1 = "circle:baseMaxHeight";
    public static final String j1 = "circle:basePadding";
    public static final String k1 = "circle:baseAnimStyle";
    public static final String l1 = "circle:baseDimEnabled";
    public static final String m1 = "circle:baseBackgroundColor";
    public static final String n1 = "circle:baseRadius";
    public static final String o1 = "circle:baseAlpha";
    public static final String p1 = "circle:baseX";
    public static final String q1 = "circle:baseY";
    public int C;
    public int N;
    public int Q;
    public int X;
    public ztf a;
    public float f;
    public int[] m;
    public int b = 17;
    public boolean c = true;
    public boolean d = true;
    public float e = ox1.D;
    public boolean F = true;
    public int H = 0;
    public int L = ox1.a;
    public float M = ox1.C;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            int height = AbsBaseCircleDialog.this.getView().getHeight();
            int screenHeight = (int) (AbsBaseCircleDialog.this.a.getScreenHeight() * AbsBaseCircleDialog.this.f);
            if (height > screenHeight) {
                AbsBaseCircleDialog.this.getView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                AbsBaseCircleDialog.this.getView().setLayoutParams(new FrameLayout.LayoutParams(-1, screenHeight));
            }
        }
    }

    private void setDialogGravity(Dialog dialog) {
        Window window = dialog.getWindow();
        window.setBackgroundDrawableResource(android.R.color.transparent);
        WindowManager.LayoutParams attributes = window.getAttributes();
        int screenWidth = this.a.getScreenWidth();
        float f = this.e;
        if (f <= 0.0f || f > 1.0f) {
            attributes.width = (int) f;
        } else {
            attributes.width = (int) (screenWidth * f);
        }
        attributes.gravity = this.b;
        attributes.x = this.N;
        attributes.y = this.Q;
        int[] iArr = this.m;
        if (iArr != null) {
            attributes.width = -1;
            window.getDecorView().setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        window.setAttributes(attributes);
        int i = this.C;
        if (i != 0) {
            window.setWindowAnimations(i);
        }
        if (this.F) {
            window.addFlags(2);
        } else {
            window.clearFlags(2);
        }
    }

    public void c() {
        this.b = 80;
        this.L = 0;
        this.e = 1.0f;
        this.Q = 0;
    }

    public abstract View createView(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup);

    public void d(@it5(from = 0.0d, to = 1.0d) float f) {
        this.M = f;
    }

    public void e(int i) {
        this.C = i;
    }

    public void f(@m92 int i) {
        this.H = i;
    }

    public void g(boolean z) {
        this.d = z;
    }

    public ztf getSystemBarConfig() {
        return this.a;
    }

    public void h(boolean z) {
        this.c = z;
    }

    public void i(boolean z) {
        this.F = z;
    }

    public void j(int i) {
        this.b = i;
    }

    public void k(@it5(from = 0.0d, to = 1.0d) float f) {
        this.f = f;
    }

    public void l(int i, int i2, int i3, int i4) {
        this.m = new int[]{i, i2, i3, i4};
    }

    public void m(int i) {
        this.L = i;
    }

    public void n() {
        getDialog().getWindow().setSoftInputMode(20);
    }

    public void o(int i) {
        this.X = i;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        this.a = new ztf(getActivity());
        setStyle(1, 0);
        if (bundle != null) {
            this.b = bundle.getInt(Y);
            this.c = bundle.getBoolean(Z);
            this.d = bundle.getBoolean(g1);
            this.e = bundle.getFloat(h1);
            this.f = bundle.getFloat(i1);
            this.m = bundle.getIntArray(j1);
            this.C = bundle.getInt(k1);
            this.F = bundle.getBoolean(l1);
            this.H = bundle.getInt(m1);
            this.L = bundle.getInt(n1);
            this.M = bundle.getFloat(o1);
            this.N = bundle.getInt(p1);
            this.Q = bundle.getInt(q1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewCreateView = createView(getContext(), layoutInflater, viewGroup);
        viewCreateView.setBackground(new px1(this.H, com.mylhyl.circledialog.a.dp2px(getContext(), this.L)));
        viewCreateView.setAlpha(this.M);
        return viewCreateView;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        remove();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(Y, this.b);
        bundle.putBoolean(Z, this.c);
        bundle.putBoolean(g1, this.d);
        bundle.putFloat(h1, this.e);
        bundle.putFloat(i1, this.f);
        int[] iArr = this.m;
        if (iArr != null) {
            bundle.putIntArray(j1, iArr);
        }
        bundle.putInt(k1, this.C);
        bundle.putBoolean(l1, this.F);
        bundle.putInt(m1, this.H);
        bundle.putInt(n1, this.L);
        bundle.putFloat(o1, this.M);
        bundle.putInt(p1, this.N);
        bundle.putInt(q1, this.Q);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        if (getView() != null && this.f > 0.0f) {
            getView().getViewTreeObserver().addOnGlobalLayoutListener(new a());
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(this.c);
            dialog.setCancelable(this.d);
            setDialogGravity(dialog);
            if (this.X != 0) {
                dialog.getWindow().setFlags(8, 8);
            }
        }
        super.onStart();
        if (dialog == null || this.X == 0) {
            return;
        }
        dialog.getWindow().getDecorView().setSystemUiVisibility(this.X);
        dialog.getWindow().clearFlags(8);
    }

    public void p(@it5(from = 0.0d, to = 1.0d) float f) {
        this.e = f;
    }

    public void q(int i) {
        this.N = i;
    }

    public void r(int i) {
        this.Q = i;
    }

    public void remove() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.addToBackStack(null);
    }
}
