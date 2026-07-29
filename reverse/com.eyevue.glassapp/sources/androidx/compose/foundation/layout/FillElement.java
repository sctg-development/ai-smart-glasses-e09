package androidx.compose.foundation.layout;

import defpackage.dza;
import defpackage.edf;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.rj5;
import defpackage.t64;

/* JADX INFO: loaded from: classes.dex */
final class FillElement extends gha<rj5> {

    @dza
    public static final a f = new a(null);

    @dza
    public final t64 c;
    public final float d;

    @dza
    public final String e;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        @edf
        public final FillElement height(float f) {
            return new FillElement(t64.Vertical, f, "fillMaxHeight");
        }

        @dza
        @edf
        public final FillElement size(float f) {
            return new FillElement(t64.Both, f, "fillMaxSize");
        }

        @dza
        @edf
        public final FillElement width(float f) {
            return new FillElement(t64.Horizontal, f, "fillMaxWidth");
        }

        private a() {
        }
    }

    public FillElement(@dza t64 t64Var, float f2, @dza String str) {
        this.c = t64Var;
        this.d = f2;
        this.e = str;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.c == fillElement.c && this.d == fillElement.d;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (this.c.hashCode() * 31) + Float.hashCode(this.d);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName(this.e);
        ms7Var.getProperties().set("fraction", Float.valueOf(this.d));
    }

    @Override // defpackage.gha
    @dza
    public rj5 create() {
        return new rj5(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza rj5 rj5Var) {
        rj5Var.setDirection(this.c);
        rj5Var.setFraction(this.d);
    }
}
