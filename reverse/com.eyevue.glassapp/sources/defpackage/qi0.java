package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class qi0 extends t33.f.d.a.c {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;

    public static final class b extends t33.f.d.a.c.AbstractC0678a {
        public String a;
        public int b;
        public int c;
        public boolean d;
        public byte e;

        @Override // t33.f.d.a.c.AbstractC0678a
        public t33.f.d.a.c build() {
            String str;
            if (this.e == 7 && (str = this.a) != null) {
                return new qi0(str, this.b, this.c, this.d);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" processName");
            }
            if ((this.e & 1) == 0) {
                sb.append(" pid");
            }
            if ((this.e & 2) == 0) {
                sb.append(" importance");
            }
            if ((this.e & 4) == 0) {
                sb.append(" defaultProcess");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.a.c.AbstractC0678a
        public t33.f.d.a.c.AbstractC0678a setDefaultProcess(boolean z) {
            this.d = z;
            this.e = (byte) (this.e | 4);
            return this;
        }

        @Override // t33.f.d.a.c.AbstractC0678a
        public t33.f.d.a.c.AbstractC0678a setImportance(int i) {
            this.c = i;
            this.e = (byte) (this.e | 2);
            return this;
        }

        @Override // t33.f.d.a.c.AbstractC0678a
        public t33.f.d.a.c.AbstractC0678a setPid(int i) {
            this.b = i;
            this.e = (byte) (this.e | 1);
            return this;
        }

        @Override // t33.f.d.a.c.AbstractC0678a
        public t33.f.d.a.c.AbstractC0678a setProcessName(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.a.c)) {
            return false;
        }
        t33.f.d.a.c cVar = (t33.f.d.a.c) obj;
        return this.a.equals(cVar.getProcessName()) && this.b == cVar.getPid() && this.c == cVar.getImportance() && this.d == cVar.isDefaultProcess();
    }

    @Override // t33.f.d.a.c
    public int getImportance() {
        return this.c;
    }

    @Override // t33.f.d.a.c
    public int getPid() {
        return this.b;
    }

    @Override // t33.f.d.a.c
    @kya
    public String getProcessName() {
        return this.a;
    }

    public int hashCode() {
        return ((((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (this.d ? 1231 : 1237);
    }

    @Override // t33.f.d.a.c
    public boolean isDefaultProcess() {
        return this.d;
    }

    public String toString() {
        return "ProcessDetails{processName=" + this.a + ", pid=" + this.b + ", importance=" + this.c + ", defaultProcess=" + this.d + qqh.e;
    }

    private qi0(String str, int i, int i2, boolean z) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
