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
public final class v extends androidx.compose.ui.e.d implements i0c {
    public static final int Y = 8;

    @dza
    public om.b X;

    public v(@dza om.b bVar) {
        this.X = bVar;
    }

    @dza
    public final om.b getHorizontal() {
        return this.X;
    }

    public final void setHorizontal(@dza om.b bVar) {
        this.X = bVar;
    }

    @Override // defpackage.i0c
    @dza
    public wtd modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
        wtd wtdVar = obj instanceof wtd ? (wtd) obj : null;
        if (wtdVar == null) {
            wtdVar = new wtd(0.0f, false, null, null, 15, null);
        }
        wtdVar.setCrossAxisAlignment(k.a.horizontal$foundation_layout_release(this.X));
        return wtdVar;
    }
}
