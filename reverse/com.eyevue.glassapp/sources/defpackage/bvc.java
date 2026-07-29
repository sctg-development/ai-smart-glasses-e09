package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class bvc {

    @dza
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;

    public bvc(@dza String str, int i, int i2, boolean z) {
        t08.checkNotNullParameter(str, "processName");
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    public static /* synthetic */ bvc copy$default(bvc bvcVar, String str, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = bvcVar.a;
        }
        if ((i3 & 2) != 0) {
            i = bvcVar.b;
        }
        if ((i3 & 4) != 0) {
            i2 = bvcVar.c;
        }
        if ((i3 & 8) != 0) {
            z = bvcVar.d;
        }
        return bvcVar.copy(str, i, i2, z);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final boolean component4() {
        return this.d;
    }

    @dza
    public final bvc copy(@dza String str, int i, int i2, boolean z) {
        t08.checkNotNullParameter(str, "processName");
        return new bvc(str, i, i2, z);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bvc)) {
            return false;
        }
        bvc bvcVar = (bvc) obj;
        return t08.areEqual(this.a, bvcVar.a) && this.b == bvcVar.b && this.c == bvcVar.c && this.d == bvcVar.d;
    }

    public final int getImportance() {
        return this.c;
    }

    public final int getPid() {
        return this.b;
    }

    @dza
    public final String getProcessName() {
        return this.a;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + Boolean.hashCode(this.d);
    }

    public final boolean isDefaultProcess() {
        return this.d;
    }

    @dza
    public String toString() {
        return "ProcessDetails(processName=" + this.a + ", pid=" + this.b + ", importance=" + this.c + ", isDefaultProcess=" + this.d + ')';
    }
}
