package androidx.compose.foundation;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.ocd;
import defpackage.ri8;
import defpackage.smd;
import defpackage.zqc;

/* JADX INFO: loaded from: classes.dex */
@smd(33)
final class PreferKeepClearElement extends gha<zqc> {

    @k1b
    public final gm6<ri8, ocd> c;

    /* JADX WARN: Multi-variable type inference failed */
    public PreferKeepClearElement(@k1b gm6<? super ri8, ocd> gm6Var) {
        this.c = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        return (obj instanceof zqc) && this.c == ((zqc) obj).getRect();
    }

    @k1b
    public final gm6<ri8, ocd> getClearRect() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        gm6<ri8, ocd> gm6Var = this.c;
        if (gm6Var != null) {
            return gm6Var.hashCode();
        }
        return 0;
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("preferKeepClearBounds");
        if (this.c != null) {
            ms7Var.getProperties().set("clearRect", this.c);
        }
    }

    @Override // defpackage.gha
    @dza
    public zqc create() {
        return new zqc(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza zqc zqcVar) {
        zqcVar.setRect(this.c);
    }
}
