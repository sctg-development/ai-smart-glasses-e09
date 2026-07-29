package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {s65.class})
@nxe(version = "1.5")
public class oyg implements Iterable<iyg>, cc8 {

    @dza
    public static final a d = new a(null);
    public final long a;
    public final long b;
    public final long c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        /* JADX INFO: renamed from: fromClosedRange-7ftBX0g, reason: not valid java name */
        public final oyg m3823fromClosedRange7ftBX0g(long j, long j2, long j3) {
            return new oyg(j, j2, j3, null);
        }

        private a() {
        }
    }

    public /* synthetic */ oyg(long j, long j2, long j3, oo3 oo3Var) {
        this(j, j2, j3);
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof oyg) {
            if (!isEmpty() || !((oyg) obj).isEmpty()) {
                oyg oygVar = (oyg) obj;
                if (this.a != oygVar.a || this.b != oygVar.b || this.c != oygVar.c) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: getFirst-s-VKNKU, reason: not valid java name */
    public final long m3821getFirstsVKNKU() {
        return this.a;
    }

    /* JADX INFO: renamed from: getLast-s-VKNKU, reason: not valid java name */
    public final long m3822getLastsVKNKU() {
        return this.b;
    }

    public final long getStep() {
        return this.c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.a;
        int iM2347constructorimpl = ((int) iyg.m2347constructorimpl(j ^ iyg.m2347constructorimpl(j >>> 32))) * 31;
        long j2 = this.b;
        int iM2347constructorimpl2 = (iM2347constructorimpl + ((int) iyg.m2347constructorimpl(j2 ^ iyg.m2347constructorimpl(j2 >>> 32)))) * 31;
        long j3 = this.c;
        return iM2347constructorimpl2 + ((int) ((j3 >>> 32) ^ j3));
    }

    public boolean isEmpty() {
        long j = this.c;
        long j2 = this.a;
        long j3 = this.b;
        if (j > 0) {
            if (Long.compareUnsigned(j2, j3) <= 0) {
                return false;
            }
        } else if (Long.compareUnsigned(j2, j3) >= 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    @dza
    public final Iterator<iyg> iterator() {
        return new pyg(this.a, this.b, this.c, null);
    }

    @dza
    public String toString() {
        StringBuilder sb;
        long j;
        if (this.c > 0) {
            sb = new StringBuilder();
            sb.append((Object) iyg.m2393toStringimpl(this.a));
            sb.append("..");
            sb.append((Object) iyg.m2393toStringimpl(this.b));
            sb.append(" step ");
            j = this.c;
        } else {
            sb = new StringBuilder();
            sb.append((Object) iyg.m2393toStringimpl(this.a));
            sb.append(" downTo ");
            sb.append((Object) iyg.m2393toStringimpl(this.b));
            sb.append(" step ");
            j = -this.c;
        }
        sb.append(j);
        return sb.toString();
    }

    private oyg(long j, long j2, long j3) {
        if (j3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j3 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.a = j;
        this.b = vyg.m4985getProgressionLastElement7ftBX0g(j, j2, j3);
        this.c = j3;
    }
}
