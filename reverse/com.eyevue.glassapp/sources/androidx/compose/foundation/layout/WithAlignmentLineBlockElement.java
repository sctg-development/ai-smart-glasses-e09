package androidx.compose.foundation.layout;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oy9;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class WithAlignmentLineBlockElement extends gha<b0.a> {
    public static final int d = 0;

    @dza
    public final gm6<oy9, Integer> c;

    /* JADX WARN: Multi-variable type inference failed */
    public WithAlignmentLineBlockElement(@dza gm6<? super oy9, Integer> gm6Var) {
        this.c = gm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        WithAlignmentLineBlockElement withAlignmentLineBlockElement = obj instanceof WithAlignmentLineBlockElement ? (WithAlignmentLineBlockElement) obj : null;
        return withAlignmentLineBlockElement != null && this.c == withAlignmentLineBlockElement.c;
    }

    @dza
    public final gm6<oy9, Integer> getBlock() {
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
    public b0.a create() {
        return new b0.a(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza b0.a aVar) {
        aVar.setBlock(this.c);
    }
}
