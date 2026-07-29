package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class e41 implements Comparable<e41> {
    public final ui1 a;

    private e41(ui1 ui1Var) {
        this.a = ui1Var;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static e41 fromByteString(@kya ui1 ui1Var) {
        dqc.checkNotNull(ui1Var, "Provided ByteString must not be null.");
        return new e41(ui1Var);
    }

    @kya
    public static e41 fromBytes(@kya byte[] bArr) {
        dqc.checkNotNull(bArr, "Provided bytes array must not be null.");
        return new e41(ui1.copyFrom(bArr));
    }

    public boolean equals(@l1b Object obj) {
        return (obj instanceof e41) && this.a.equals(((e41) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public ui1 toByteString() {
        return this.a;
    }

    @kya
    public byte[] toBytes() {
        return this.a.toByteArray();
    }

    @kya
    public String toString() {
        return "Blob { bytes=" + v8h.toDebugString(this.a) + " }";
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya e41 e41Var) {
        return v8h.compareByteStrings(this.a, e41Var.a);
    }
}
