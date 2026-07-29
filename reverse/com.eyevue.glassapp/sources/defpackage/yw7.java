package defpackage;

import android.view.KeyEvent;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class yw7 extends e.d implements e8f {

    @k1b
    public gm6<? super sd8, Boolean> X;

    @k1b
    public gm6<? super sd8, Boolean> Y;

    public yw7(@k1b gm6<? super sd8, Boolean> gm6Var, @k1b gm6<? super sd8, Boolean> gm6Var2) {
        this.X = gm6Var;
        this.Y = gm6Var2;
    }

    @k1b
    public final gm6<sd8, Boolean> getOnEvent() {
        return this.X;
    }

    @k1b
    public final gm6<sd8, Boolean> getOnPreEvent() {
        return this.Y;
    }

    @Override // defpackage.e8f
    /* JADX INFO: renamed from: onInterceptKeyBeforeSoftKeyboard-ZmokQxo */
    public boolean mo1572onInterceptKeyBeforeSoftKeyboardZmokQxo(@dza KeyEvent keyEvent) {
        gm6<? super sd8, Boolean> gm6Var = this.X;
        if (gm6Var != null) {
            return gm6Var.invoke(sd8.m4324boximpl(keyEvent)).booleanValue();
        }
        return false;
    }

    @Override // defpackage.e8f
    /* JADX INFO: renamed from: onPreInterceptKeyBeforeSoftKeyboard-ZmokQxo */
    public boolean mo1573onPreInterceptKeyBeforeSoftKeyboardZmokQxo(@dza KeyEvent keyEvent) {
        gm6<? super sd8, Boolean> gm6Var = this.Y;
        if (gm6Var != null) {
            return gm6Var.invoke(sd8.m4324boximpl(keyEvent)).booleanValue();
        }
        return false;
    }

    public final void setOnEvent(@k1b gm6<? super sd8, Boolean> gm6Var) {
        this.X = gm6Var;
    }

    public final void setOnPreEvent(@k1b gm6<? super sd8, Boolean> gm6Var) {
        this.Y = gm6Var;
    }
}
