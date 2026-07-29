package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class d5g {
    public static final int g = 8;

    @dza
    public final c5g a;

    @dza
    public final ema b;
    public final long c;
    public final float d;
    public final float e;

    @dza
    public final List<ocd> f;

    public /* synthetic */ d5g(c5g c5gVar, ema emaVar, long j, oo3 oo3Var) {
        this(c5gVar, emaVar, j);
    }

    /* JADX INFO: renamed from: copy-O0kMr_c$default, reason: not valid java name */
    public static /* synthetic */ d5g m1241copyO0kMr_c$default(d5g d5gVar, c5g c5gVar, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            c5gVar = d5gVar.a;
        }
        if ((i & 2) != 0) {
            j = d5gVar.c;
        }
        return d5gVar.m1242copyO0kMr_c(c5gVar, j);
    }

    public static /* synthetic */ int getLineEnd$default(d5g d5gVar, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return d5gVar.getLineEnd(i, z);
    }

    @dza
    /* JADX INFO: renamed from: copy-O0kMr_c, reason: not valid java name */
    public final d5g m1242copyO0kMr_c(@dza c5g c5gVar, long j) {
        return new d5g(c5gVar, this.b, j, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d5g)) {
            return false;
        }
        d5g d5gVar = (d5g) obj;
        return t08.areEqual(this.a, d5gVar.a) && t08.areEqual(this.b, d5gVar.b) && xu7.m5246equalsimpl0(this.c, d5gVar.c) && this.d == d5gVar.d && this.e == d5gVar.e && t08.areEqual(this.f, d5gVar.f);
    }

    @dza
    public final hnd getBidiRunDirection(int i) {
        return this.b.getBidiRunDirection(i);
    }

    @dza
    public final ocd getBoundingBox(int i) {
        return this.b.getBoundingBox(i);
    }

    @dza
    public final ocd getCursorRect(int i) {
        return this.b.getCursorRect(i);
    }

    public final boolean getDidOverflowHeight() {
        return this.b.getDidExceedMaxLines() || ((float) xu7.m5247getHeightimpl(this.c)) < this.b.getHeight();
    }

    public final boolean getDidOverflowWidth() {
        return ((float) xu7.m5248getWidthimpl(this.c)) < this.b.getWidth();
    }

    public final float getFirstBaseline() {
        return this.d;
    }

    public final boolean getHasVisualOverflow() {
        return getDidOverflowWidth() || getDidOverflowHeight();
    }

    public final float getHorizontalPosition(int i, boolean z) {
        return this.b.getHorizontalPosition(i, z);
    }

    public final float getLastBaseline() {
        return this.e;
    }

    @dza
    public final c5g getLayoutInput() {
        return this.a;
    }

    public final float getLineBaseline(int i) {
        return this.b.getLineBaseline(i);
    }

    public final float getLineBottom(int i) {
        return this.b.getLineBottom(i);
    }

    public final int getLineCount() {
        return this.b.getLineCount();
    }

    public final int getLineEnd(int i, boolean z) {
        return this.b.getLineEnd(i, z);
    }

    public final int getLineForOffset(int i) {
        return this.b.getLineForOffset(i);
    }

    public final int getLineForVerticalPosition(float f) {
        return this.b.getLineForVerticalPosition(f);
    }

    public final float getLineLeft(int i) {
        return this.b.getLineLeft(i);
    }

    public final float getLineRight(int i) {
        return this.b.getLineRight(i);
    }

    public final int getLineStart(int i) {
        return this.b.getLineStart(i);
    }

    public final float getLineTop(int i) {
        return this.b.getLineTop(i);
    }

    @dza
    public final ema getMultiParagraph() {
        return this.b;
    }

    /* JADX INFO: renamed from: getOffsetForPosition-k-4lQ0M, reason: not valid java name */
    public final int m1243getOffsetForPositionk4lQ0M(long j) {
        return this.b.m1709getOffsetForPositionk4lQ0M(j);
    }

    @dza
    public final hnd getParagraphDirection(int i) {
        return this.b.getParagraphDirection(i);
    }

    @dza
    public final w1c getPathForRange(int i, int i2) {
        return this.b.getPathForRange(i, i2);
    }

    @dza
    public final List<ocd> getPlaceholderRects() {
        return this.f;
    }

    /* JADX INFO: renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m1244getSizeYbymL2g() {
        return this.c;
    }

    /* JADX INFO: renamed from: getWordBoundary--jx7JFs, reason: not valid java name */
    public final long m1245getWordBoundaryjx7JFs(int i) {
        return this.b.m1711getWordBoundaryjx7JFs(i);
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + xu7.m5249hashCodeimpl(this.c)) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e)) * 31) + this.f.hashCode();
    }

    public final boolean isLineEllipsized(int i) {
        return this.b.isLineEllipsized(i);
    }

    @dza
    public String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) xu7.m5251toStringimpl(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }

    private d5g(c5g c5gVar, ema emaVar, long j) {
        this.a = c5gVar;
        this.b = emaVar;
        this.c = j;
        this.d = emaVar.getFirstBaseline();
        this.e = emaVar.getLastBaseline();
        this.f = emaVar.getPlaceholderRects();
    }
}
