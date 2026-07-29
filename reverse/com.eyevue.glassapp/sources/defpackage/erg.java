package defpackage;

import androidx.compose.foundation.lazy.layout.c;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@u55
public final class erg extends e.d implements crg {

    @dza
    public nn8 X;

    @dza
    public final String Y = c.a;

    public erg(@dza nn8 nn8Var) {
        this.X = nn8Var;
    }

    @dza
    public final nn8 getPrefetchState() {
        return this.X;
    }

    public final void setPrefetchState(@dza nn8 nn8Var) {
        this.X = nn8Var;
    }

    @Override // defpackage.crg
    @dza
    public String getTraverseKey() {
        return this.Y;
    }
}
