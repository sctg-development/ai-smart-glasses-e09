package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class xi8 extends e.d implements i0c, yi8 {
    public static final int Y = 8;

    @dza
    public Object X;

    public xi8(@dza Object obj) {
        this.X = obj;
    }

    @Override // defpackage.yi8
    @dza
    public Object getLayoutId() {
        return this.X;
    }

    @Override // defpackage.i0c
    @k1b
    public Object modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
        return this;
    }

    public void setLayoutId$ui_release(@dza Object obj) {
        this.X = obj;
    }
}
