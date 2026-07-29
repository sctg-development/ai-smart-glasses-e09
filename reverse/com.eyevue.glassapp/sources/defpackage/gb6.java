package defpackage;

import androidx.compose.ui.focus.i;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class gb6 implements lb6 {
    public static final int b = 0;

    @dza
    public final gm6<db6, u1h> a;

    /* JADX WARN: Multi-variable type inference failed */
    public gb6(@dza gm6<? super db6, u1h> gm6Var) {
        this.a = gm6Var;
    }

    @Override // defpackage.lb6
    public void apply(@dza i iVar) {
        this.a.invoke(new db6(iVar));
    }

    @dza
    public final gm6<db6, u1h> getFocusOrderReceiver() {
        return this.a;
    }
}
