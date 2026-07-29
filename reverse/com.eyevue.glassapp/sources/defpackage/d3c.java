package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class d3c {
    public final PointF a;
    public final float b;
    public final PointF c;
    public final float d;

    public d3c(@kya PointF pointF, float f, @kya PointF pointF2, float f2) {
        this.a = (PointF) fqc.checkNotNull(pointF, "start == null");
        this.b = f;
        this.c = (PointF) fqc.checkNotNull(pointF2, "end == null");
        this.d = f2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3c)) {
            return false;
        }
        d3c d3cVar = (d3c) obj;
        return Float.compare(this.b, d3cVar.b) == 0 && Float.compare(this.d, d3cVar.d) == 0 && this.a.equals(d3cVar.a) && this.c.equals(d3cVar.c);
    }

    @kya
    public PointF getEnd() {
        return this.c;
    }

    public float getEndFraction() {
        return this.d;
    }

    @kya
    public PointF getStart() {
        return this.a;
    }

    public float getStartFraction() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        float f = this.b;
        int iFloatToIntBits = (((iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.c.hashCode()) * 31;
        float f2 = this.d;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }

    public String toString() {
        return "PathSegment{start=" + this.a + ", startFraction=" + this.b + ", end=" + this.c + ", endFraction=" + this.d + '}';
    }
}
