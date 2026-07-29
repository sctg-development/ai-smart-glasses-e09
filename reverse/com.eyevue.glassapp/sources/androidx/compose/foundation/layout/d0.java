package androidx.compose.foundation.layout;

import defpackage.cz3;
import defpackage.ddf;
import defpackage.dza;
import defpackage.i0c;
import defpackage.k1b;
import defpackage.om;
import defpackage.wtd;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class d0 extends androidx.compose.ui.e.d implements i0c {
    public static final int Y = 8;

    @dza
    public om.c X;

    public d0(@dza om.c cVar) {
        this.X = cVar;
    }

    @dza
    public final om.c getVertical() {
        return this.X;
    }

    public final void setVertical(@dza om.c cVar) {
        this.X = cVar;
    }

    @Override // defpackage.i0c
    @dza
    public wtd modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
        wtd wtdVar = obj instanceof wtd ? (wtd) obj : null;
        if (wtdVar == null) {
            wtdVar = new wtd(0.0f, false, null, null, 15, null);
        }
        wtdVar.setCrossAxisAlignment(k.a.vertical$foundation_layout_release(this.X));
        return wtdVar;
    }
}
