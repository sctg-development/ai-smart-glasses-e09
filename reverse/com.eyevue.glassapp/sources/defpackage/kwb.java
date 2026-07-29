package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class kwb {
    public static final int h = 8;

    @dza
    public final iwb a;
    public final int b;
    public final int c;
    public int d;
    public int e;
    public float f;
    public float g;

    public kwb(@dza iwb iwbVar, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = iwbVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public static /* synthetic */ kwb copy$default(kwb kwbVar, iwb iwbVar, int i, int i2, int i3, int i4, float f, float f2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            iwbVar = kwbVar.a;
        }
        if ((i5 & 2) != 0) {
            i = kwbVar.b;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = kwbVar.c;
        }
        int i7 = i2;
        if ((i5 & 8) != 0) {
            i3 = kwbVar.d;
        }
        int i8 = i3;
        if ((i5 & 16) != 0) {
            i4 = kwbVar.e;
        }
        int i9 = i4;
        if ((i5 & 32) != 0) {
            f = kwbVar.f;
        }
        float f3 = f;
        if ((i5 & 64) != 0) {
            f2 = kwbVar.g;
        }
        return kwbVar.copy(iwbVar, i6, i7, i8, i9, f3, f2);
    }

    /* JADX INFO: renamed from: toGlobal-xdX6-G0$default, reason: not valid java name */
    public static /* synthetic */ long m3011toGlobalxdX6G0$default(kwb kwbVar, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return kwbVar.m3012toGlobalxdX6G0(j, z);
    }

    @dza
    public final iwb component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final int component5() {
        return this.e;
    }

    public final float component6() {
        return this.f;
    }

    public final float component7() {
        return this.g;
    }

    @dza
    public final kwb copy(@dza iwb iwbVar, int i, int i2, int i3, int i4, float f, float f2) {
        return new kwb(iwbVar, i, i2, i3, i4, f, f2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kwb)) {
            return false;
        }
        kwb kwbVar = (kwb) obj;
        return t08.areEqual(this.a, kwbVar.a) && this.b == kwbVar.b && this.c == kwbVar.c && this.d == kwbVar.d && this.e == kwbVar.e && Float.compare(this.f, kwbVar.f) == 0 && Float.compare(this.g, kwbVar.g) == 0;
    }

    public final float getBottom() {
        return this.g;
    }

    public final int getEndIndex() {
        return this.c;
    }

    public final int getEndLineIndex() {
        return this.e;
    }

    public final int getLength() {
        return this.c - this.b;
    }

    @dza
    public final iwb getParagraph() {
        return this.a;
    }

    public final int getStartIndex() {
        return this.b;
    }

    public final int getStartLineIndex() {
        return this.d;
    }

    public final float getTop() {
        return this.f;
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + Integer.hashCode(this.d)) * 31) + Integer.hashCode(this.e)) * 31) + Float.hashCode(this.f)) * 31) + Float.hashCode(this.g);
    }

    public final void setBottom(float f) {
        this.g = f;
    }

    public final void setEndLineIndex(int i) {
        this.e = i;
    }

    public final void setStartLineIndex(int i) {
        this.d = i;
    }

    public final void setTop(float f) {
        this.f = f;
    }

    @dza
    public final ocd toGlobal(@dza ocd ocdVar) {
        return ocdVar.m3564translatek4lQ0M(oib.Offset(0.0f, this.f));
    }

    /* JADX INFO: renamed from: toGlobal-xdX6-G0, reason: not valid java name */
    public final long m3012toGlobalxdX6G0(long j, boolean z) {
        if (z) {
            e6g.a aVar = e6g.b;
            if (e6g.m1546equalsimpl0(j, aVar.m1558getZerod9O1mEE())) {
                return aVar.m1558getZerod9O1mEE();
            }
        }
        return f6g.TextRange(toGlobalIndex(e6g.m1553getStartimpl(j)), toGlobalIndex(e6g.m1548getEndimpl(j)));
    }

    public final int toGlobalIndex(int i) {
        return i + this.b;
    }

    public final int toGlobalLineIndex(int i) {
        return i + this.d;
    }

    public final float toGlobalYPosition(float f) {
        return f + this.f;
    }

    @dza
    public final ocd toLocal(@dza ocd ocdVar) {
        return ocdVar.m3564translatek4lQ0M(oib.Offset(0.0f, -this.f));
    }

    /* JADX INFO: renamed from: toLocal-MK-Hz9U, reason: not valid java name */
    public final long m3013toLocalMKHz9U(long j) {
        return oib.Offset(kib.m2899getXimpl(j), kib.m2900getYimpl(j) - this.f);
    }

    public final int toLocalIndex(int i) {
        return y6d.coerceIn(i, this.b, this.c) - this.b;
    }

    public final int toLocalLineIndex(int i) {
        return i - this.d;
    }

    public final float toLocalYPosition(float f) {
        return f - this.f;
    }

    @dza
    public String toString() {
        return "ParagraphInfo(paragraph=" + this.a + ", startIndex=" + this.b + ", endIndex=" + this.c + ", startLineIndex=" + this.d + ", endLineIndex=" + this.e + ", top=" + this.f + ", bottom=" + this.g + ')';
    }

    @dza
    public final w1c toGlobal(@dza w1c w1cVar) {
        w1cVar.mo785translatek4lQ0M(oib.Offset(0.0f, this.f));
        return w1cVar;
    }

    public /* synthetic */ kwb(iwb iwbVar, int i, int i2, int i3, int i4, float f, float f2, int i5, oo3 oo3Var) {
        this(iwbVar, i, i2, (i5 & 8) != 0 ? -1 : i3, (i5 & 16) != 0 ? -1 : i4, (i5 & 32) != 0 ? -1.0f : f, (i5 & 64) != 0 ? -1.0f : f2);
    }
}
