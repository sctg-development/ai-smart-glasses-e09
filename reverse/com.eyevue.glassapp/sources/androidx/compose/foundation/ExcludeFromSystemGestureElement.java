package androidx.compose.foundation;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.nrf;
import defpackage.ocd;
import defpackage.ri8;
import defpackage.smd;
import defpackage.xz4;

/* JADX INFO: loaded from: classes.dex */
@smd(29)
final class ExcludeFromSystemGestureElement extends gha<xz4> {

    @k1b
    public final gm6<ri8, ocd> c;

    /* JADX WARN: Multi-variable type inference failed */
    public ExcludeFromSystemGestureElement(@k1b gm6<? super ri8, ocd> gm6Var) {
        this.c = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        return (obj instanceof ExcludeFromSystemGestureElement) && this.c == ((ExcludeFromSystemGestureElement) obj).c;
    }

    @k1b
    public final gm6<ri8, ocd> getExclusion() {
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
        ms7Var.setName("systemGestureExclusion");
        if (this.c != null) {
            ms7Var.getProperties().set("exclusion", this.c);
        }
    }

    @Override // defpackage.gha
    @dza
    @nrf({"NewApi"})
    public xz4 create() {
        return new xz4(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza xz4 xz4Var) {
        xz4Var.setRect(this.c);
    }
}
