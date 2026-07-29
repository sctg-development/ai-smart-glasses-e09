package androidx.graphics.path;

import android.graphics.PointF;
import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    @dza
    public final a a;

    @dza
    public final PointF[] b;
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

    public e(@dza a aVar, @dza PointF[] pointFArr, float f) {
        t08.checkNotNullParameter(aVar, "type");
        t08.checkNotNullParameter(pointFArr, "points");
        this.a = aVar;
        this.b = pointFArr;
        this.c = f;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!t08.areEqual(e.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.graphics.path.PathSegment");
        e eVar = (e) obj;
        return this.a == eVar.a && Arrays.equals(this.b, eVar.b) && this.c == eVar.c;
    }

    @dza
    public final PointF[] getPoints() {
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
