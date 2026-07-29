package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class dde {
    public static final int g = d5g.g;
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    @dza
    public final d5g f;

    public dde(long j, int i, int i2, int i3, int i4, @dza d5g d5gVar) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = d5gVar;
    }

    private final hnd getEndRunDirection() {
        return wde.getTextDirectionForOffset(this.f, this.d);
    }

    private final hnd getStartRunDirection() {
        return wde.getTextDirectionForOffset(this.f, this.c);
    }

    @dza
    public final fde.a anchorForOffset(int i) {
        return new fde.a(wde.getTextDirectionForOffset(this.f, i), i, this.a);
    }

    @dza
    public final String getInputText() {
        return this.f.getLayoutInput().getText().getText();
    }

    @dza
    public final t83 getRawCrossStatus() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return t83.NOT_CROSSED;
        }
        return i > i2 ? t83.CROSSED : t83.COLLAPSED;
    }

    public final int getRawEndHandleOffset() {
        return this.d;
    }

    public final int getRawPreviousHandleOffset() {
        return this.e;
    }

    public final int getRawStartHandleOffset() {
        return this.c;
    }

    public final long getSelectableId() {
        return this.a;
    }

    public final int getSlot() {
        return this.b;
    }

    @dza
    public final d5g getTextLayoutResult() {
        return this.f;
    }

    public final int getTextLength() {
        return getInputText().length();
    }

    @dza
    public final fde makeSingleLayoutSelection(int i, int i2) {
        return new fde(anchorForOffset(i), anchorForOffset(i2), i > i2);
    }

    public final boolean shouldRecomputeSelection(@dza dde ddeVar) {
        return (this.a == ddeVar.a && this.c == ddeVar.c && this.d == ddeVar.d) ? false : true;
    }

    @dza
    public String toString() {
        return "SelectionInfo(id=" + this.a + ", range=(" + this.c + '-' + getStartRunDirection() + g2.g + this.d + '-' + getEndRunDirection() + "), prevOffset=" + this.e + ')';
    }
}
