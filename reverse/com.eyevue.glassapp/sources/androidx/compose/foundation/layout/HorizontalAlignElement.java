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
public final class HorizontalAlignElement extends gha<v> {
    public static final int d = 0;

    @dza
    public final om.b c;

    public HorizontalAlignElement(@dza om.b bVar) {
        this.c = bVar;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        HorizontalAlignElement horizontalAlignElement = obj instanceof HorizontalAlignElement ? (HorizontalAlignElement) obj : null;
        if (horizontalAlignElement == null) {
            return false;
        }
        return t08.areEqual(this.c, horizontalAlignElement.c);
    }

    @dza
    public final om.b getHorizontal() {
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
    public v create() {
        return new v(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza v vVar) {
        vVar.setHorizontal(this.c);
    }
}
