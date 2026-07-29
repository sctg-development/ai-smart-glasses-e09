package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class nn7 {
    public final sqb a = new sqb();
    public final a b = new a();
    public final b c = new b();

    public class a extends u64 {
        public a() {
        }

        @Override // defpackage.u64
        public void writeBytes(ui1 ui1Var) {
            nn7.this.a.writeBytesAscending(ui1Var);
        }

        @Override // defpackage.u64
        public void writeDouble(double d) {
            nn7.this.a.writeDoubleAscending(d);
        }

        @Override // defpackage.u64
        public void writeInfinity() {
            nn7.this.a.writeInfinityAscending();
        }

        @Override // defpackage.u64
        public void writeLong(long j) {
            nn7.this.a.writeSignedLongAscending(j);
        }

        @Override // defpackage.u64
        public void writeString(String str) {
            nn7.this.a.writeUtf8Ascending(str);
        }
    }

    public class b extends u64 {
        public b() {
        }

        @Override // defpackage.u64
        public void writeBytes(ui1 ui1Var) {
            nn7.this.a.writeBytesDescending(ui1Var);
        }

        @Override // defpackage.u64
        public void writeDouble(double d) {
            nn7.this.a.writeDoubleDescending(d);
        }

        @Override // defpackage.u64
        public void writeInfinity() {
            nn7.this.a.writeInfinityDescending();
        }

        @Override // defpackage.u64
        public void writeLong(long j) {
            nn7.this.a.writeSignedLongDescending(j);
        }

        @Override // defpackage.u64
        public void writeString(String str) {
            nn7.this.a.writeUtf8Descending(str);
        }
    }

    public u64 forKind(kg5.c.a aVar) {
        return aVar.equals(kg5.c.a.DESCENDING) ? this.c : this.b;
    }

    public byte[] getEncodedBytes() {
        return this.a.encodedBytes();
    }

    public void reset() {
        this.a.reset();
    }

    public void seed(byte[] bArr) {
        this.a.seed(bArr);
    }
}
