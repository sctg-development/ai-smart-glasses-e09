package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.appcompat.app.a;
import androidx.appcompat.app.e;

/* JADX INFO: loaded from: classes.dex */
public class i20 extends ak2 implements w10 {
    public e d;
    public final td8.a e;

    public i20(@kya Context context) {
        this(context, 0);
    }

    private static int getThemeResId(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.ak2, android.app.Dialog
    public void addContentView(@kya View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().addContentView(view, layoutParams);
    }

    public boolean b(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().onDestroy();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return td8.dispatchKeyEvent(this.e, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    @l1b
    public <T extends View> T findViewById(@me7 int i) {
        return (T) getDelegate().findViewById(i);
    }

    @kya
    public e getDelegate() {
        if (this.d == null) {
            this.d = e.create(this, this);
        }
        return this.d;
    }

    public a getSupportActionBar() {
        return getDelegate().getSupportActionBar();
    }

    @Override // android.app.Dialog
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void invalidateOptionsMenu() {
        getDelegate().invalidateOptionsMenu();
    }

    @Override // defpackage.ak2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().installViewFactory();
        super.onCreate(bundle);
        getDelegate().onCreate(bundle);
    }

    @Override // defpackage.ak2, android.app.Dialog
    public void onStop() {
        super.onStop();
        getDelegate().onStop();
    }

    @Override // defpackage.w10
    public void onSupportActionModeFinished(x8 x8Var) {
    }

    @Override // defpackage.w10
    public void onSupportActionModeStarted(x8 x8Var) {
    }

    @Override // defpackage.w10
    @l1b
    public x8 onWindowStartingSupportActionMode(x8.a aVar) {
        return null;
    }

    @Override // defpackage.ak2, android.app.Dialog
    public void setContentView(@zj8 int i) {
        getDelegate().setContentView(i);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().setTitle(charSequence);
    }

    public boolean supportRequestWindowFeature(int i) {
        return getDelegate().requestWindowFeature(i);
    }

    public i20(@kya Context context, int i) {
        super(context, getThemeResId(context, i));
        this.e = new td8.a() { // from class: h20
            @Override // td8.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.a.b(keyEvent);
            }
        };
        e delegate = getDelegate();
        delegate.setTheme(getThemeResId(context, i));
        delegate.onCreate(null);
    }

    @Override // defpackage.ak2, android.app.Dialog
    public void setContentView(@kya View view) {
        getDelegate().setContentView(view);
    }

    @Override // defpackage.ak2, android.app.Dialog
    public void setContentView(@kya View view, ViewGroup.LayoutParams layoutParams) {
        getDelegate().setContentView(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        super.setTitle(i);
        getDelegate().setTitle(getContext().getString(i));
    }

    public i20(@kya Context context, boolean z, @l1b DialogInterface.OnCancelListener onCancelListener) {
        super(context);
        this.e = new td8.a() { // from class: h20
            @Override // td8.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.a.b(keyEvent);
            }
        };
        setCancelable(z);
        setOnCancelListener(onCancelListener);
    }
}
