package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class njd {
    public static final njd c = new njd(0, false);
    public final int a;
    public final boolean b;

    public njd(boolean z) {
        this.a = 0;
        this.b = z;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || njd.class != obj.getClass()) {
            return false;
        }
        njd njdVar = (njd) obj;
        return this.a == njdVar.a && this.b == njdVar.b;
    }

    public int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }

    public njd(int i, boolean z) {
        this.a = i;
        this.b = z;
    }
}
