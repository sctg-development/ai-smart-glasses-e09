package androidx.compose.foundation.layout;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.om;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class VerticalAlignElement extends gha<d0> {
    public static final int d = 0;

    @dza
    public final om.c c;

    public VerticalAlignElement(@dza om.c cVar) {
        this.c = cVar;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        VerticalAlignElement verticalAlignElement = obj instanceof VerticalAlignElement ? (VerticalAlignElement) obj : null;
        if (verticalAlignElement == null) {
            return false;
        }
        return t08.areEqual(this.c, verticalAlignElement.c);
    }

    @dza
    public final om.c getAlignment() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("align");
        ms7Var.setValue(this.c);
    }

    @Override // defpackage.gha
    @dza
    public d0 create() {
        return new d0(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza d0 d0Var) {
        d0Var.setVertical(this.c);
    }
}
