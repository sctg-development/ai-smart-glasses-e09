package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class c3c {

    @dza
    public final a a;

    @dza
    public final float[] b;
    public final float c;

    public enum a {
        Move,
        Line,
        Quadratic,
        Conic,
        Cubic,
        Close,
        Done
    }

    public c3c(@dza a aVar, @dza float[] fArr, float f) {
        this.a = aVar;
        this.b = fArr;
        this.c = f;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c3c.class == obj.getClass()) {
            c3c c3cVar = (c3c) obj;
            if (this.a == c3cVar.a && Arrays.equals(this.b, c3cVar.b) && this.c == c3cVar.c) {
                return true;
            }
        }
        return false;
    }

    @dza
    public final float[] getPoints() {
        return this.b;
    }

    @dza
    public final a getType() {
        return this.a;
    }

    public final float getWeight() {
        return this.c;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + Arrays.hashCode(this.b)) * 31) + Float.hashCode(this.c);
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("PathSegment(type=");
        sb.append(this.a);
        sb.append(", points=");
        String string = Arrays.toString(this.b);
        t08.checkNotNullExpressionValue(string, "toString(this)");
        sb.append(string);
        sb.append(", weight=");
        sb.append(this.c);
        sb.append(')');
        return sb.toString();
    }
}
