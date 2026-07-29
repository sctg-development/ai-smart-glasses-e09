package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class n0g extends e.d implements qee {

    @dza
    public String X;

    public n0g(@dza String str) {
        this.X = str;
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        afe.setTestTag(dfeVar, this.X);
    }

    @dza
    public final String getTag() {
        return this.X;
    }

    public final void setTag(@dza String str) {
        this.X = str;
    }
}
