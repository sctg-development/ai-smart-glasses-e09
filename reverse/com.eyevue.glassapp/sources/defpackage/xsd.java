package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class xsd extends e.d implements wsd {

    @k1b
    public gm6<? super ysd, Boolean> X;

    @k1b
    public gm6<? super ysd, Boolean> Y;

    public xsd(@k1b gm6<? super ysd, Boolean> gm6Var, @k1b gm6<? super ysd, Boolean> gm6Var2) {
        this.X = gm6Var;
        this.Y = gm6Var2;
    }

    @k1b
    public final gm6<ysd, Boolean> getOnEvent() {
        return this.X;
    }

    @k1b
    public final gm6<ysd, Boolean> getOnPreEvent() {
        return this.Y;
    }

    @Override // defpackage.wsd
    public boolean onPreRotaryScrollEvent(@dza ysd ysdVar) {
        gm6<? super ysd, Boolean> gm6Var = this.Y;
        if (gm6Var != null) {
            return gm6Var.invoke(ysdVar).booleanValue();
        }
        return false;
    }

    @Override // defpackage.wsd
    public boolean onRotaryScrollEvent(@dza ysd ysdVar) {
        gm6<? super ysd, Boolean> gm6Var = this.X;
        if (gm6Var != null) {
            return gm6Var.invoke(ysdVar).booleanValue();
        }
        return false;
    }

    public final void setOnEvent(@k1b gm6<? super ysd, Boolean> gm6Var) {
        this.X = gm6Var;
    }

    public final void setOnPreEvent(@k1b gm6<? super ysd, Boolean> gm6Var) {
        this.Y = gm6Var;
    }
}
