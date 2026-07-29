package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class fde {
    public static final int d = 0;

    @dza
    public final a a;

    @dza
    public final a b;
    public final boolean c;

    @bk7
    public static final class a {
        public static final int d = 0;

        @dza
        public final hnd a;
        public final int b;
        public final long c;

        public a(@dza hnd hndVar, int i, long j) {
            this.a = hndVar;
            this.b = i;
            this.c = j;
        }

        public static /* synthetic */ a copy$default(a aVar, hnd hndVar, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                hndVar = aVar.a;
            }
            if ((i2 & 2) != 0) {
                i = aVar.b;
            }
            if ((i2 & 4) != 0) {
                j = aVar.c;
            }
            return aVar.copy(hndVar, i, j);
        }

        @dza
        public final hnd component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        public final long component3() {
            return this.c;
        }

        @dza
        public final a copy(@dza hnd hndVar, int i, long j) {
            return new a(hndVar, i, j);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
        }

        @dza
        public final hnd getDirection() {
            return this.a;
        }

        public final int getOffset() {
            return this.b;
        }

        public final long getSelectableId() {
            return this.c;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Long.hashCode(this.c);
        }

        @dza
        public String toString() {
            return "AnchorInfo(direction=" + this.a + ", offset=" + this.b + ", selectableId=" + this.c + ')';
        }
    }

    public fde(@dza a aVar, @dza a aVar2, boolean z) {
        this.a = aVar;
        this.b = aVar2;
        this.c = z;
    }

    public static /* synthetic */ fde copy$default(fde fdeVar, a aVar, a aVar2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            aVar = fdeVar.a;
        }
        if ((i & 2) != 0) {
            aVar2 = fdeVar.b;
        }
        if ((i & 4) != 0) {
            z = fdeVar.c;
        }
        return fdeVar.copy(aVar, aVar2, z);
    }

    @dza
    public final a component1() {
        return this.a;
    }

    @dza
    public final a component2() {
        return this.b;
    }

    public final boolean component3() {
        return this.c;
    }

    @dza
    public final fde copy(@dza a aVar, @dza a aVar2, boolean z) {
        return new fde(aVar, aVar2, z);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fde)) {
            return false;
        }
        fde fdeVar = (fde) obj;
        return t08.areEqual(this.a, fdeVar.a) && t08.areEqual(this.b, fdeVar.b) && this.c == fdeVar.c;
    }

    @dza
    public final a getEnd() {
        return this.b;
    }

    public final boolean getHandlesCrossed() {
        return this.c;
    }

    @dza
    public final a getStart() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + Boolean.hashCode(this.c);
    }

    @dza
    public final fde merge(@k1b fde fdeVar) {
        if (fdeVar == null) {
            return this;
        }
        boolean z = this.c;
        if (z || fdeVar.c) {
            return new fde(fdeVar.c ? fdeVar.a : fdeVar.b, z ? this.b : this.a, true);
        }
        return copy$default(this, null, fdeVar.b, false, 5, null);
    }

    @dza
    public String toString() {
        return "Selection(start=" + this.a + ", end=" + this.b + ", handlesCrossed=" + this.c + ')';
    }

    /* JADX INFO: renamed from: toTextRange-d9O1mEE, reason: not valid java name */
    public final long m1791toTextRanged9O1mEE() {
        return f6g.TextRange(this.a.getOffset(), this.b.getOffset());
    }

    public /* synthetic */ fde(a aVar, a aVar2, boolean z, int i, oo3 oo3Var) {
        this(aVar, aVar2, (i & 4) != 0 ? false : z);
    }
}
