package androidx.compose.foundation.layout;

import defpackage.bk7;
import defpackage.dza;
import defpackage.edf;
import defpackage.k1b;
import defpackage.om;
import defpackage.oo3;
import defpackage.pm;
import defpackage.t08;
import defpackage.ti8;

/* JADX INFO: loaded from: classes.dex */
@bk7
public abstract class k {
    public static final int b = 0;

    @dza
    public static final c a = new c(null);

    @dza
    public static final k c = b.f;

    @dza
    public static final k d = f.f;

    @dza
    public static final k e = d.f;

    public static final class a extends k {

        @dza
        public final androidx.compose.foundation.layout.b f;

        public a(@dza androidx.compose.foundation.layout.b bVar) {
            super(null);
            this.f = bVar;
        }

        @Override // androidx.compose.foundation.layout.k
        public int align$foundation_layout_release(int i, @dza ti8 ti8Var, @dza androidx.compose.ui.layout.t tVar, int i2) {
            int iCalculateAlignmentLinePosition = this.f.calculateAlignmentLinePosition(tVar);
            if (iCalculateAlignmentLinePosition == Integer.MIN_VALUE) {
                return 0;
            }
            int i3 = i2 - iCalculateAlignmentLinePosition;
            return ti8Var == ti8.Rtl ? i - i3 : i3;
        }

        @Override // androidx.compose.foundation.layout.k
        @dza
        public Integer calculateAlignmentLinePosition$foundation_layout_release(@dza androidx.compose.ui.layout.t tVar) {
            return Integer.valueOf(this.f.calculateAlignmentLinePosition(tVar));
        }

        @dza
        public final androidx.compose.foundation.layout.b getAlignmentLineProvider() {
            return this.f;
        }

        @Override // androidx.compose.foundation.layout.k
        public boolean isRelative$foundation_layout_release() {
            return true;
        }
    }

    public static final class b extends k {

        @dza
        public static final b f = new b();

        private b() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.k
        public int align$foundation_layout_release(int i, @dza ti8 ti8Var, @dza androidx.compose.ui.layout.t tVar, int i2) {
            return i / 2;
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getCenter$annotations() {
        }

        @edf
        public static /* synthetic */ void getEnd$annotations() {
        }

        @edf
        public static /* synthetic */ void getStart$annotations() {
        }

        @dza
        public final k AlignmentLine(@dza pm pmVar) {
            return new a(new androidx.compose.foundation.layout.b.C0065b(pmVar));
        }

        @dza
        public final k Relative$foundation_layout_release(@dza androidx.compose.foundation.layout.b bVar) {
            return new a(bVar);
        }

        @dza
        public final k getCenter() {
            return k.c;
        }

        @dza
        public final k getEnd() {
            return k.e;
        }

        @dza
        public final k getStart() {
            return k.d;
        }

        @dza
        public final k horizontal$foundation_layout_release(@dza om.b bVar) {
            return new e(bVar);
        }

        @dza
        public final k vertical$foundation_layout_release(@dza om.c cVar) {
            return new g(cVar);
        }

        private c() {
        }
    }

    public static final class d extends k {

        @dza
        public static final d f = new d();

        private d() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.k
        public int align$foundation_layout_release(int i, @dza ti8 ti8Var, @dza androidx.compose.ui.layout.t tVar, int i2) {
            if (ti8Var == ti8.Ltr) {
                return i;
            }
            return 0;
        }
    }

    public static final class e extends k {

        @dza
        public final om.b f;

        public e(@dza om.b bVar) {
            super(null);
            this.f = bVar;
        }

        public static /* synthetic */ e copy$default(e eVar, om.b bVar, int i, Object obj) {
            if ((i & 1) != 0) {
                bVar = eVar.f;
            }
            return eVar.copy(bVar);
        }

        @Override // androidx.compose.foundation.layout.k
        public int align$foundation_layout_release(int i, @dza ti8 ti8Var, @dza androidx.compose.ui.layout.t tVar, int i2) {
            return this.f.align(0, i, ti8Var);
        }

        @dza
        public final om.b component1() {
            return this.f;
        }

        @dza
        public final e copy(@dza om.b bVar) {
            return new e(bVar);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && t08.areEqual(this.f, ((e) obj).f);
        }

        @dza
        public final om.b getHorizontal() {
            return this.f;
        }

        public int hashCode() {
            return this.f.hashCode();
        }

        @dza
        public String toString() {
            return "HorizontalCrossAxisAlignment(horizontal=" + this.f + ')';
        }
    }

    public static final class f extends k {

        @dza
        public static final f f = new f();

        private f() {
            super(null);
        }

        @Override // androidx.compose.foundation.layout.k
        public int align$foundation_layout_release(int i, @dza ti8 ti8Var, @dza androidx.compose.ui.layout.t tVar, int i2) {
            if (ti8Var == ti8.Ltr) {
                return 0;
            }
            return i;
        }
    }

    public static final class g extends k {

        @dza
        public final om.c f;

        public g(@dza om.c cVar) {
            super(null);
            this.f = cVar;
        }

        public static /* synthetic */ g copy$default(g gVar, om.c cVar, int i, Object obj) {
            if ((i & 1) != 0) {
                cVar = gVar.f;
            }
            return gVar.copy(cVar);
        }

        @Override // androidx.compose.foundation.layout.k
        public int align$foundation_layout_release(int i, @dza ti8 ti8Var, @dza androidx.compose.ui.layout.t tVar, int i2) {
            return this.f.align(0, i);
        }

        @dza
        public final om.c component1() {
            return this.f;
        }

        @dza
        public final g copy(@dza om.c cVar) {
            return new g(cVar);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && t08.areEqual(this.f, ((g) obj).f);
        }

        @dza
        public final om.c getVertical() {
            return this.f;
        }

        public int hashCode() {
            return this.f.hashCode();
        }

        @dza
        public String toString() {
            return "VerticalCrossAxisAlignment(vertical=" + this.f + ')';
        }
    }

    public /* synthetic */ k(oo3 oo3Var) {
        this();
    }

    public abstract int align$foundation_layout_release(int i, @dza ti8 ti8Var, @dza androidx.compose.ui.layout.t tVar, int i2);

    @k1b
    public Integer calculateAlignmentLinePosition$foundation_layout_release(@dza androidx.compose.ui.layout.t tVar) {
        return null;
    }

    public boolean isRelative$foundation_layout_release() {
        return false;
    }

    private k() {
    }
}
