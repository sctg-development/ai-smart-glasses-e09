package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class lwb {
    public static final int d = 8;

    @dza
    public final mwb a;
    public final int b;
    public final int c;

    public lwb(@dza mwb mwbVar, int i, int i2) {
        this.a = mwbVar;
        this.b = i;
        this.c = i2;
    }

    public static /* synthetic */ lwb copy$default(lwb lwbVar, mwb mwbVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            mwbVar = lwbVar.a;
        }
        if ((i3 & 2) != 0) {
            i = lwbVar.b;
        }
        if ((i3 & 4) != 0) {
            i2 = lwbVar.c;
        }
        return lwbVar.copy(mwbVar, i, i2);
    }

    @dza
    public final mwb component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    @dza
    public final lwb copy(@dza mwb mwbVar, int i, int i2) {
        return new lwb(mwbVar, i, i2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lwb)) {
            return false;
        }
        lwb lwbVar = (lwb) obj;
        return t08.areEqual(this.a, lwbVar.a) && this.b == lwbVar.b && this.c == lwbVar.c;
    }

    public final int getEndIndex() {
        return this.c;
    }

    @dza
    public final mwb getIntrinsics() {
        return this.a;
    }

    public final int getStartIndex() {
        return this.b;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c);
    }

    @dza
    public String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.a + ", startIndex=" + this.b + ", endIndex=" + this.c + ')';
    }
}
