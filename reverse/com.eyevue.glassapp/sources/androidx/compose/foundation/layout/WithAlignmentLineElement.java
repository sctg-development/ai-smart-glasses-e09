package androidx.compose.foundation.layout;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.pm;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class WithAlignmentLineElement extends gha<b0.b> {
    public static final int d = 0;

    @dza
    public final pm c;

    public WithAlignmentLineElement(@dza pm pmVar) {
        this.c = pmVar;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        WithAlignmentLineElement withAlignmentLineElement = obj instanceof WithAlignmentLineElement ? (WithAlignmentLineElement) obj : null;
        if (withAlignmentLineElement == null) {
            return false;
        }
        return t08.areEqual(this.c, withAlignmentLineElement.c);
    }

    @dza
    public final pm getAlignmentLine() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("alignBy");
        ms7Var.setValue(this.c);
    }

    @Override // defpackage.gha
    @dza
    public b0.b create() {
        return new b0.b(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza b0.b bVar) {
        bVar.setAlignmentLine(this.c);
    }
}
