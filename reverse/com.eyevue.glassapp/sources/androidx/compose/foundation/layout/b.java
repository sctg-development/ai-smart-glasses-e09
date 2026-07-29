package androidx.compose.foundation.layout;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.oy9;
import defpackage.pm;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class b {
    public static final int a = 0;

    @ddf(parameters = 1)
    public static final class a extends b {
        public static final int c = 0;

        @dza
        public final gm6<oy9, Integer> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza gm6<? super oy9, Integer> gm6Var) {
            super(null);
            this.b = gm6Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a copy$default(a aVar, gm6 gm6Var, int i, Object obj) {
            if ((i & 1) != 0) {
                gm6Var = aVar.b;
            }
            return aVar.copy(gm6Var);
        }

        @Override // androidx.compose.foundation.layout.b
        public int calculateAlignmentLinePosition(@dza androidx.compose.ui.layout.t tVar) {
            return this.b.invoke(tVar).intValue();
        }

        @dza
        public final gm6<oy9, Integer> component1() {
            return this.b;
        }

        @dza
        public final a copy(@dza gm6<? super oy9, Integer> gm6Var) {
            return new a(gm6Var);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && t08.areEqual(this.b, ((a) obj).b);
        }

        @dza
        public final gm6<oy9, Integer> getLineProviderBlock() {
            return this.b;
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        @dza
        public String toString() {
            return "Block(lineProviderBlock=" + this.b + ')';
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.b$b, reason: collision with other inner class name */
    @ddf(parameters = 1)
    public static final class C0065b extends b {
        public static final int c = 0;

        @dza
        public final pm b;

        public C0065b(@dza pm pmVar) {
            super(null);
            this.b = pmVar;
        }

        public static /* synthetic */ C0065b copy$default(C0065b c0065b, pm pmVar, int i, Object obj) {
            if ((i & 1) != 0) {
                pmVar = c0065b.b;
            }
            return c0065b.copy(pmVar);
        }

        @Override // androidx.compose.foundation.layout.b
        public int calculateAlignmentLinePosition(@dza androidx.compose.ui.layout.t tVar) {
            return tVar.get(this.b);
        }

        @dza
        public final pm component1() {
            return this.b;
        }

        @dza
        public final C0065b copy(@dza pm pmVar) {
            return new C0065b(pmVar);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0065b) && t08.areEqual(this.b, ((C0065b) obj).b);
        }

        @dza
        public final pm getAlignmentLine() {
            return this.b;
        }

        public int hashCode() {
            return this.b.hashCode();
        }

        @dza
        public String toString() {
            return "Value(alignmentLine=" + this.b + ')';
        }
    }

    public /* synthetic */ b(oo3 oo3Var) {
        this();
    }

    public abstract int calculateAlignmentLinePosition(@dza androidx.compose.ui.layout.t tVar);

    private b() {
    }
}
