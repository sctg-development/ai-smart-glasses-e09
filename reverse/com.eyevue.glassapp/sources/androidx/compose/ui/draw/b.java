package androidx.compose.ui.draw;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.j92;
import defpackage.k1b;
import defpackage.om;
import defpackage.rw2;
import defpackage.vvb;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    @dza
    public static final e paint(@dza e eVar, @dza vvb vvbVar, boolean z, @dza om omVar, @dza rw2 rw2Var, float f, @k1b j92 j92Var) {
        return eVar.then(new PainterElement(vvbVar, z, omVar, rw2Var, f, j92Var));
    }

    public static /* synthetic */ e paint$default(e eVar, vvb vvbVar, boolean z, om omVar, rw2 rw2Var, float f, j92 j92Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            omVar = om.a.getCenter();
        }
        om omVar2 = omVar;
        if ((i & 8) != 0) {
            rw2Var = rw2.a.getInside();
        }
        rw2 rw2Var2 = rw2Var;
        if ((i & 16) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 32) != 0) {
            j92Var = null;
        }
        return paint(eVar, vvbVar, z2, omVar2, rw2Var2, f2, j92Var);
    }
}
