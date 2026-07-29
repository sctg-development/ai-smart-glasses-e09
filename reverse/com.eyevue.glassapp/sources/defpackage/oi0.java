package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class oi0 extends t33.f.d.a.b.e {
    public final String a;
    public final int b;
    public final List<t33.f.d.a.b.e.AbstractC0676b> c;

    public static final class b extends t33.f.d.a.b.e.AbstractC0675a {
        public String a;
        public int b;
        public List<t33.f.d.a.b.e.AbstractC0676b> c;
        public byte d;

        @Override // t33.f.d.a.b.e.AbstractC0675a
        public t33.f.d.a.b.e build() {
            String str;
            List<t33.f.d.a.b.e.AbstractC0676b> list;
            if (this.d == 1 && (str = this.a) != null && (list = this.c) != null) {
                return new oi0(str, this.b, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" name");
            }
            if ((1 & this.d) == 0) {
                sb.append(" importance");
            }
            if (this.c == null) {
                sb.append(" frames");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.a.b.e.AbstractC0675a
        public t33.f.d.a.b.e.AbstractC0675a setFrames(List<t33.f.d.a.b.e.AbstractC0676b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = list;
            return this;
        }

        @Override // t33.f.d.a.b.e.AbstractC0675a
        public t33.f.d.a.b.e.AbstractC0675a setImportance(int i) {
            this.b = i;
            this.d = (byte) (this.d | 1);
            return this;
        }

        @Override // t33.f.d.a.b.e.AbstractC0675a
        public t33.f.d.a.b.e.AbstractC0675a setName(String str) {
            if (str == null) {
                throw new NullPointerException("Null name");
            }
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.a.b.e)) {
            return false;
        }
        t33.f.d.a.b.e eVar = (t33.f.d.a.b.e) obj;
        return this.a.equals(eVar.getName()) && this.b == eVar.getImportance() && this.c.equals(eVar.getFrames());
    }

    @Override // t33.f.d.a.b.e
    @kya
    public List<t33.f.d.a.b.e.AbstractC0676b> getFrames() {
        return this.c;
    }

    @Override // t33.f.d.a.b.e
    public int getImportance() {
        return this.b;
    }

    @Override // t33.f.d.a.b.e
    @kya
    public String getName() {
        return this.a;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode();
    }

    public String toString() {
        return "Thread{name=" + this.a + ", importance=" + this.b + ", frames=" + this.c + qqh.e;
    }

    private oi0(String str, int i, List<t33.f.d.a.b.e.AbstractC0676b> list) {
        this.a = str;
        this.b = i;
        this.c = list;
    }
}
