package defpackage;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class c08<T> {
    public final float a;
    public final float b;

    @k1b
    public final T c;

    public c08(float f, float f2, @k1b T t) {
        this.a = f;
        this.b = f2;
        this.c = t;
    }

    public final boolean contains(float f) {
        return f <= this.b && this.a <= f;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c08 c08Var = (c08) obj;
            return this.a == c08Var.a && this.b == c08Var.b && t08.areEqual(this.c, c08Var.c);
        }
        return false;
    }

    @k1b
    public final T getData() {
        return this.c;
    }

    public final float getEnd() {
        return this.b;
    }

    public final float getStart() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31;
        T t = this.c;
        return iHashCode + (t != null ? t.hashCode() : 0);
    }

    public final boolean overlaps(@dza c08<T> c08Var) {
        return this.a <= c08Var.b && this.b >= c08Var.a;
    }

    @dza
    public String toString() {
        return "Interval(start=" + this.a + ", end=" + this.b + ", data=" + this.c + ')';
    }

    public final boolean overlaps(float f, float f2) {
        return this.a <= f2 && this.b >= f;
    }

    public /* synthetic */ c08(float f, float f2, Object obj, int i, oo3 oo3Var) {
        this(f, f2, (i & 4) != 0 ? null : obj);
    }
}
