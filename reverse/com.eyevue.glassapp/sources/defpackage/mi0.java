package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class mi0 extends t33.f.d.a.b.c {
    public final String a;
    public final String b;
    public final List<t33.f.d.a.b.e.AbstractC0676b> c;
    public final t33.f.d.a.b.c d;
    public final int e;

    public static final class b extends t33.f.d.a.b.c.AbstractC0672a {
        public String a;
        public String b;
        public List<t33.f.d.a.b.e.AbstractC0676b> c;
        public t33.f.d.a.b.c d;
        public int e;
        public byte f;

        @Override // t33.f.d.a.b.c.AbstractC0672a
        public t33.f.d.a.b.c build() {
            String str;
            List<t33.f.d.a.b.e.AbstractC0676b> list;
            if (this.f == 1 && (str = this.a) != null && (list = this.c) != null) {
                return new mi0(str, this.b, list, this.d, this.e);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" type");
            }
            if (this.c == null) {
                sb.append(" frames");
            }
            if ((1 & this.f) == 0) {
                sb.append(" overflowCount");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.a.b.c.AbstractC0672a
        public t33.f.d.a.b.c.AbstractC0672a setCausedBy(t33.f.d.a.b.c cVar) {
            this.d = cVar;
            return this;
        }

        @Override // t33.f.d.a.b.c.AbstractC0672a
        public t33.f.d.a.b.c.AbstractC0672a setFrames(List<t33.f.d.a.b.e.AbstractC0676b> list) {
            if (list == null) {
                throw new NullPointerException("Null frames");
            }
            this.c = list;
            return this;
        }

        @Override // t33.f.d.a.b.c.AbstractC0672a
        public t33.f.d.a.b.c.AbstractC0672a setOverflowCount(int i) {
            this.e = i;
            this.f = (byte) (this.f | 1);
            return this;
        }

        @Override // t33.f.d.a.b.c.AbstractC0672a
        public t33.f.d.a.b.c.AbstractC0672a setReason(String str) {
            this.b = str;
            return this;
        }

        @Override // t33.f.d.a.b.c.AbstractC0672a
        public t33.f.d.a.b.c.AbstractC0672a setType(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        t33.f.d.a.b.c cVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.a.b.c)) {
            return false;
        }
        t33.f.d.a.b.c cVar2 = (t33.f.d.a.b.c) obj;
        return this.a.equals(cVar2.getType()) && ((str = this.b) != null ? str.equals(cVar2.getReason()) : cVar2.getReason() == null) && this.c.equals(cVar2.getFrames()) && ((cVar = this.d) != null ? cVar.equals(cVar2.getCausedBy()) : cVar2.getCausedBy() == null) && this.e == cVar2.getOverflowCount();
    }

    @Override // t33.f.d.a.b.c
    @l1b
    public t33.f.d.a.b.c getCausedBy() {
        return this.d;
    }

    @Override // t33.f.d.a.b.c
    @kya
    public List<t33.f.d.a.b.e.AbstractC0676b> getFrames() {
        return this.c;
    }

    @Override // t33.f.d.a.b.c
    public int getOverflowCount() {
        return this.e;
    }

    @Override // t33.f.d.a.b.c
    @l1b
    public String getReason() {
        return this.b;
    }

    @Override // t33.f.d.a.b.c
    @kya
    public String getType() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.b;
        int iHashCode2 = (((iHashCode ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.d.a.b.c cVar = this.d;
        return ((iHashCode2 ^ (cVar != null ? cVar.hashCode() : 0)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e;
    }

    public String toString() {
        return "Exception{type=" + this.a + ", reason=" + this.b + ", frames=" + this.c + ", causedBy=" + this.d + ", overflowCount=" + this.e + qqh.e;
    }

    private mi0(String str, @l1b String str2, List<t33.f.d.a.b.e.AbstractC0676b> list, @l1b t33.f.d.a.b.c cVar, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = cVar;
        this.e = i;
    }
}
