package androidx.compose.foundation.layout;

import defpackage.cz3;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gm6;
import defpackage.i0c;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.oy9;
import defpackage.pm;
import defpackage.wtd;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class b0 extends androidx.compose.ui.e.d implements i0c {
    public static final int X = 0;

    @ddf(parameters = 0)
    public static final class a extends b0 {
        public static final int Z = 8;

        @dza
        public gm6<? super oy9, Integer> Y;

        public a(@dza gm6<? super oy9, Integer> gm6Var) {
            super(null);
            this.Y = gm6Var;
        }

        @dza
        public final gm6<oy9, Integer> getBlock() {
            return this.Y;
        }

        @Override // androidx.compose.foundation.layout.b0, defpackage.i0c
        @dza
        public Object modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
            wtd wtdVar = obj instanceof wtd ? (wtd) obj : null;
            if (wtdVar == null) {
                wtdVar = new wtd(0.0f, false, null, null, 15, null);
            }
            wtdVar.setCrossAxisAlignment(k.a.Relative$foundation_layout_release(new androidx.compose.foundation.layout.b.a(this.Y)));
            return wtdVar;
        }

        public final void setBlock(@dza gm6<? super oy9, Integer> gm6Var) {
            this.Y = gm6Var;
        }
    }

    @ddf(parameters = 0)
    public static final class b extends b0 {
        public static final int Z = 8;

        @dza
        public pm Y;

        public b(@dza pm pmVar) {
            super(null);
            this.Y = pmVar;
        }

        @dza
        public final pm getAlignmentLine() {
            return this.Y;
        }

        @Override // androidx.compose.foundation.layout.b0, defpackage.i0c
        @dza
        public Object modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
            wtd wtdVar = obj instanceof wtd ? (wtd) obj : null;
            if (wtdVar == null) {
                wtdVar = new wtd(0.0f, false, null, null, 15, null);
            }
            wtdVar.setCrossAxisAlignment(k.a.Relative$foundation_layout_release(new androidx.compose.foundation.layout.b.C0065b(this.Y)));
            return wtdVar;
        }

        public final void setAlignmentLine(@dza pm pmVar) {
            this.Y = pmVar;
        }
    }

    public /* synthetic */ b0(oo3 oo3Var) {
        this();
    }

    @Override // defpackage.i0c
    @k1b
    public abstract Object modifyParentData(@dza cz3 cz3Var, @k1b Object obj);

    private b0() {
    }
}
