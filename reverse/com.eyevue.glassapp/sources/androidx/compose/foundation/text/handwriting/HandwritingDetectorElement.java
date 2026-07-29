package androidx.compose.foundation.text.handwriting;

import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.p27;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class HandwritingDetectorElement extends gha<p27> {

    @dza
    public final dm6<u1h> c;

    public HandwritingDetectorElement(@dza dm6<u1h> dm6Var) {
        this.c = dm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        boolean z = false;
        boolean z2 = this == obj;
        if ((obj instanceof HandwritingDetectorElement) && this.c == ((HandwritingDetectorElement) obj).c) {
            z = true;
        }
        return z2 | z;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode() * 31;
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("handwritingDetector");
        ms7Var.getProperties().set("callback", this.c);
    }

    @Override // defpackage.gha
    @dza
    public p27 create() {
        return new p27(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza p27 p27Var) {
        p27Var.setCallback(this.c);
    }
}
