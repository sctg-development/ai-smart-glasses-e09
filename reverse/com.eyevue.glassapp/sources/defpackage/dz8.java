package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class dz8 {
    public static final dz8 g = new dz8(0, 0, 0, 0, null, a.SUCCESS);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    @kya
    public final a e;

    @l1b
    public final Exception f;

    public enum a {
        ERROR,
        RUNNING,
        SUCCESS
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public dz8(int i, int i2, long j, long j2, @l1b Exception exc, @kya a aVar) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
        this.e = aVar;
        this.f = exc;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static dz8 forInitial(@kya ig1 ig1Var) {
        return new dz8(0, ig1Var.getTotalDocuments(), 0L, ig1Var.getTotalBytes(), null, a.RUNNING);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static dz8 forSuccess(@kya ig1 ig1Var) {
        return new dz8(ig1Var.getTotalDocuments(), ig1Var.getTotalDocuments(), ig1Var.getTotalBytes(), ig1Var.getTotalBytes(), null, a.SUCCESS);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dz8.class != obj.getClass()) {
            return false;
        }
        dz8 dz8Var = (dz8) obj;
        if (this.a != dz8Var.a || this.b != dz8Var.b || this.c != dz8Var.c || this.d != dz8Var.d || this.e != dz8Var.e) {
            return false;
        }
        Exception exc = this.f;
        Exception exc2 = dz8Var.f;
        if (exc != null) {
            return exc.equals(exc2);
        }
        return exc2 == null;
    }

    public long getBytesLoaded() {
        return this.c;
    }

    public int getDocumentsLoaded() {
        return this.a;
    }

    @l1b
    public Exception getException() {
        return this.f;
    }

    @kya
    public a getTaskState() {
        return this.e;
    }

    public long getTotalBytes() {
        return this.d;
    }

    public int getTotalDocuments() {
        return this.b;
    }

    public int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        long j = this.c;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int iHashCode = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.e.hashCode()) * 31;
        Exception exc = this.f;
        return iHashCode + (exc != null ? exc.hashCode() : 0);
    }
}
