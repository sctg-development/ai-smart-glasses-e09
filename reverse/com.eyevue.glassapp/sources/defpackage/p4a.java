package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class p4a {
    public final q8a.b a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;

    public p4a(q8a.b bVar, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = true;
        r80.checkArgument(!z5 || z3);
        r80.checkArgument(!z4 || z3);
        if (z2 && (z3 || z4 || z5)) {
            z6 = false;
        }
        r80.checkArgument(z6);
        this.a = bVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = z5;
    }

    public p4a copyWithRequestedContentPositionUs(long j) {
        return j == this.c ? this : new p4a(this.a, this.b, j, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    public p4a copyWithStartPositionUs(long j) {
        return j == this.b ? this : new p4a(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p4a.class != obj.getClass()) {
            return false;
        }
        p4a p4aVar = (p4a) obj;
        return this.b == p4aVar.b && this.c == p4aVar.c && this.d == p4aVar.d && this.e == p4aVar.e && this.f == p4aVar.f && this.g == p4aVar.g && this.h == p4aVar.h && this.i == p4aVar.i && this.j == p4aVar.j && Objects.equals(this.a, p4aVar.a);
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.a.hashCode()) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0);
    }
}
