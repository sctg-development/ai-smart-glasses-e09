package androidx.compose.ui.layout;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.u1h;
import defpackage.vnb;
import defpackage.xu7;

/* JADX INFO: loaded from: classes.dex */
final class OnSizeChangedModifier extends gha<vnb> {

    @dza
    public final gm6<xu7, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public OnSizeChangedModifier(@dza gm6<? super xu7, u1h> gm6Var) {
        this.c = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnSizeChangedModifier) && this.c == ((OnSizeChangedModifier) obj).c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("onSizeChanged");
        ms7Var.getProperties().set("onSizeChanged", this.c);
    }

    @Override // defpackage.gha
    @dza
    public vnb create() {
        return new vnb(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza vnb vnbVar) {
        vnbVar.update(this.c);
    }
}
