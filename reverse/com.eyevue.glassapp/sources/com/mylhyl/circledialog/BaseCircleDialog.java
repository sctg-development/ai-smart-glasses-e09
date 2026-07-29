package com.mylhyl.circledialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.InputParams;
import defpackage.l1b;

/* JADX INFO: loaded from: classes5.dex */
public final class BaseCircleDialog extends AbsBaseCircleDialog implements DialogInterface.OnShowListener, a.k {
    public static final String t1 = "circle:params";
    public CircleParams r1;
    public a s1;

    public static BaseCircleDialog newAbsCircleDialog(CircleParams circleParams) {
        BaseCircleDialog baseCircleDialog = new BaseCircleDialog();
        baseCircleDialog.r1 = circleParams;
        Bundle bundle = new Bundle();
        bundle.putParcelable(t1, circleParams);
        baseCircleDialog.setArguments(bundle);
        return baseCircleDialog;
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog
    public View createView(Context context, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        a aVar = new a(context.getApplicationContext(), this.r1, this);
        this.s1 = aVar;
        aVar.createView();
        return this.s1.e();
    }

    @Override // com.mylhyl.circledialog.a.k
    public void dialogAtLocation(int i, int i2) {
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        q(i);
        r(i2);
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.x = i;
        attributes.y = i2;
        window.setAttributes(attributes);
    }

    @Override // com.mylhyl.circledialog.a.k
    public void dialogDismiss() {
        dismissAllowingStateLoss();
    }

    @Override // com.mylhyl.circledialog.a.k
    public int[] getScreenSize() {
        return getSystemBarConfig().getScreenSize();
    }

    @Override // com.mylhyl.circledialog.a.k
    public int getStatusBarHeight() {
        return getSystemBarConfig().getStatusBarHeight();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(this);
        }
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.r1 = (CircleParams) bundle.getParcelable(t1);
        }
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener;
        DialogInterface.OnDismissListener onDismissListener;
        super.onDismiss(dialogInterface);
        CircleParams circleParams = this.r1;
        if (circleParams != null && (onDismissListener = circleParams.m) != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        CircleParams circleParams2 = this.r1;
        if (circleParams2 != null && (onCancelListener = circleParams2.C) != null) {
            onCancelListener.onCancel(dialogInterface);
        }
        this.r1 = null;
        this.s1 = null;
    }

    @Override // com.mylhyl.circledialog.AbsBaseCircleDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(t1, this.r1);
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        DialogInterface.OnShowListener onShowListener;
        CircleParams circleParams = this.r1;
        if (circleParams != null && (onShowListener = circleParams.F) != null) {
            onShowListener.onShow(dialogInterface);
        }
        CircleParams circleParams2 = this.r1;
        if (circleParams2.t1 == null || circleParams2.H.e == 0.0f) {
            return;
        }
        s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, @l1b Bundle bundle) {
        InputParams inputParams;
        super.onViewCreated(view, bundle);
        DialogParams dialogParams = this.r1.H;
        j(dialogParams.a);
        h(dialogParams.b);
        g(dialogParams.c);
        p(dialogParams.e);
        k(dialogParams.X);
        int[] iArr = dialogParams.f;
        if (iArr != null) {
            l(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
        e(dialogParams.m);
        i(dialogParams.F);
        m(dialogParams.L);
        d(dialogParams.d);
        q(dialogParams.M);
        r(dialogParams.N);
        CircleParams circleParams = this.r1;
        if (circleParams != null && (inputParams = circleParams.h1) != null && inputParams.i1 && this.s1 != null) {
            n();
        }
        o(dialogParams.Y);
    }

    public void refreshView() {
        this.s1.refreshView();
    }

    public void s() {
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        int screenWidth = getSystemBarConfig().getScreenWidth() / 3;
        float f = this.r1.H.e;
        if (f > screenWidth) {
            screenWidth = (int) f;
        }
        attributes.width = screenWidth;
        window.setAttributes(attributes);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        if (isAdded()) {
            fragmentTransactionBeginTransaction.remove(this).commit();
        }
        fragmentTransactionBeginTransaction.setTransition(4097);
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
