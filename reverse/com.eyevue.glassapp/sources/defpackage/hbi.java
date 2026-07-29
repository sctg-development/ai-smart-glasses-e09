package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class hbi extends pdi {
    public Integer a;
    public Integer b;

    @Override // defpackage.pdi
    public final pdi a(int i) {
        this.a = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.pdi
    public final pdi b(int i) {
        this.b = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.pdi
    public final ti7 c() {
        Integer num = this.a;
        if (num != null && this.b != null) {
            return new lci(num.intValue(), this.b.intValue(), null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" imageFormat");
        }
        if (this.b == null) {
            sb.append(" storageType");
        }
        String strValueOf = String.valueOf(sb);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 28);
        sb2.append("Missing required properties:");
        sb2.append(strValueOf);
        throw new IllegalStateException(sb2.toString());
    }
}
