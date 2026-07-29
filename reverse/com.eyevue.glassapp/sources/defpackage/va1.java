package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class va1 extends e.d implements i0c {

    @dza
    public om X;
    public boolean Y;

    public va1(@dza om omVar, boolean z) {
        this.X = omVar;
        this.Y = z;
    }

    @dza
    public final om getAlignment() {
        return this.X;
    }

    public final boolean getMatchParentSize() {
        return this.Y;
    }

    public final void setAlignment(@dza om omVar) {
        this.X = omVar;
    }

    public final void setMatchParentSize(boolean z) {
        this.Y = z;
    }

    @Override // defpackage.i0c
    @dza
    public va1 modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
        return this;
    }
}
