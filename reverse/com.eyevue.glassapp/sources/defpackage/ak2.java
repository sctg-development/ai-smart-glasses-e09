package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.b;
import androidx.lifecycle.j;
import androidx.lifecycle.p;
import androidx.savedstate.a;

/* JADX INFO: loaded from: classes.dex */
public class ak2 extends Dialog implements js8, vkb, m3e {

    @k1b
    public p a;

    @dza
    public final l3e b;

    @dza
    public final skb c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public ak2(@dza Context context) {
        this(context, 0, 2, null);
        t08.checkNotNullParameter(context, "context");
    }

    private final p getLifecycleRegistry() {
        p pVar = this.a;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(this);
        this.a = pVar2;
        return pVar2;
    }

    public static /* synthetic */ void getOnBackPressedDispatcher$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBackPressedDispatcher$lambda$1(ak2 ak2Var) {
        t08.checkNotNullParameter(ak2Var, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(@dza View view, @k1b ViewGroup.LayoutParams layoutParams) {
        t08.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.js8
    @dza
    public j getLifecycle() {
        return getLifecycleRegistry();
    }

    @Override // defpackage.vkb
    @dza
    public final skb getOnBackPressedDispatcher() {
        return this.c;
    }

    @Override // defpackage.m3e
    @dza
    public k3e getSavedStateRegistry() {
        return this.b.getSavedStateRegistry();
    }

    @em1
    public void initializeViewTreeOwners() {
        Window window = getWindow();
        t08.checkNotNull(window);
        View decorView = window.getDecorView();
        t08.checkNotNullExpressionValue(decorView, "window!!.decorView");
        gjh.set(decorView, this);
        Window window2 = getWindow();
        t08.checkNotNull(window2);
        View decorView2 = window2.getDecorView();
        t08.checkNotNullExpressionValue(decorView2, "window!!.decorView");
        b.set(decorView2, this);
        Window window3 = getWindow();
        t08.checkNotNull(window3);
        View decorView3 = window3.getDecorView();
        t08.checkNotNullExpressionValue(decorView3, "window!!.decorView");
        a.set(decorView3, this);
    }

    @Override // android.app.Dialog
    @em1
    public void onBackPressed() {
        this.c.onBackPressed();
    }

    @Override // android.app.Dialog
    @em1
    public void onCreate(@k1b Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            skb skbVar = this.c;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            t08.checkNotNullExpressionValue(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            skbVar.setOnBackInvokedDispatcher(onBackInvokedDispatcher);
        }
        this.b.performRestore(bundle);
        getLifecycleRegistry().handleLifecycleEvent(j.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    @dza
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        t08.checkNotNullExpressionValue(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.b.performSave(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    @em1
    public void onStart() {
        super.onStart();
        getLifecycleRegistry().handleLifecycleEvent(j.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    @em1
    public void onStop() {
        getLifecycleRegistry().handleLifecycleEvent(j.a.ON_DESTROY);
        this.a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        initializeViewTreeOwners();
        super.setContentView(i);
    }

    public /* synthetic */ ak2(Context context, int i, int i2, oo3 oo3Var) {
        this(context, (i2 & 2) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public ak2(@dza Context context, @qnf int i) {
        super(context, i);
        t08.checkNotNullParameter(context, "context");
        this.b = l3e.d.create(this);
        this.c = new skb(new Runnable() { // from class: zj2
            @Override // java.lang.Runnable
            public final void run() {
                ak2.onBackPressedDispatcher$lambda$1(this.a);
            }
        });
    }

    @Override // android.app.Dialog
    public void setContentView(@dza View view) {
        t08.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(@dza View view, @k1b ViewGroup.LayoutParams layoutParams) {
        t08.checkNotNullParameter(view, "view");
        initializeViewTreeOwners();
        super.setContentView(view, layoutParams);
    }
}
