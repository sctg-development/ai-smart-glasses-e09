package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ki0 extends t33.f.d.a.b {
    public final List<t33.f.d.a.b.e> a;
    public final t33.f.d.a.b.c b;
    public final t33.a c;
    public final t33.f.d.a.b.AbstractC0673d d;
    public final List<t33.f.d.a.b.AbstractC0669a> e;

    public static final class b extends t33.f.d.a.b.AbstractC0671b {
        public List<t33.f.d.a.b.e> a;
        public t33.f.d.a.b.c b;
        public t33.a c;
        public t33.f.d.a.b.AbstractC0673d d;
        public List<t33.f.d.a.b.AbstractC0669a> e;

        @Override // t33.f.d.a.b.AbstractC0671b
        public t33.f.d.a.b build() {
            List<t33.f.d.a.b.AbstractC0669a> list;
            t33.f.d.a.b.AbstractC0673d abstractC0673d = this.d;
            if (abstractC0673d != null && (list = this.e) != null) {
                return new ki0(this.a, this.b, this.c, abstractC0673d, list);
            }
            StringBuilder sb = new StringBuilder();
            if (this.d == null) {
                sb.append(" signal");
            }
            if (this.e == null) {
                sb.append(" binaries");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.a.b.AbstractC0671b
        public t33.f.d.a.b.AbstractC0671b setAppExitInfo(t33.a aVar) {
            this.c = aVar;
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0671b
        public t33.f.d.a.b.AbstractC0671b setBinaries(List<t33.f.d.a.b.AbstractC0669a> list) {
            if (list == null) {
                throw new NullPointerException("Null binaries");
            }
            this.e = list;
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0671b
        public t33.f.d.a.b.AbstractC0671b setException(t33.f.d.a.b.c cVar) {
            this.b = cVar;
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0671b
        public t33.f.d.a.b.AbstractC0671b setSignal(t33.f.d.a.b.AbstractC0673d abstractC0673d) {
            if (abstractC0673d == null) {
                throw new NullPointerException("Null signal");
            }
            this.d = abstractC0673d;
            return this;
        }

        @Override // t33.f.d.a.b.AbstractC0671b
        public t33.f.d.a.b.AbstractC0671b setThreads(List<t33.f.d.a.b.e> list) {
            this.a = list;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.a.b)) {
            return false;
        }
        t33.f.d.a.b bVar = (t33.f.d.a.b) obj;
        List<t33.f.d.a.b.e> list = this.a;
        if (list != null ? list.equals(bVar.getThreads()) : bVar.getThreads() == null) {
            t33.f.d.a.b.c cVar = this.b;
            if (cVar != null ? cVar.equals(bVar.getException()) : bVar.getException() == null) {
                t33.a aVar = this.c;
                if (aVar != null ? aVar.equals(bVar.getAppExitInfo()) : bVar.getAppExitInfo() == null) {
                    if (this.d.equals(bVar.getSignal()) && this.e.equals(bVar.getBinaries())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // t33.f.d.a.b
    @l1b
    public t33.a getAppExitInfo() {
        return this.c;
    }

    @Override // t33.f.d.a.b
    @kya
    public List<t33.f.d.a.b.AbstractC0669a> getBinaries() {
        return this.e;
    }

    @Override // t33.f.d.a.b
    @l1b
    public t33.f.d.a.b.c getException() {
        return this.b;
    }

    @Override // t33.f.d.a.b
    @kya
    public t33.f.d.a.b.AbstractC0673d getSignal() {
        return this.d;
    }

    @Override // t33.f.d.a.b
    @l1b
    public List<t33.f.d.a.b.e> getThreads() {
        return this.a;
    }

    public int hashCode() {
        List<t33.f.d.a.b.e> list = this.a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.d.a.b.c cVar = this.b;
        int iHashCode2 = (iHashCode ^ (cVar == null ? 0 : cVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.a aVar = this.c;
        return ((((iHashCode2 ^ (aVar != null ? aVar.hashCode() : 0)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e.hashCode();
    }

    public String toString() {
        return "Execution{threads=" + this.a + ", exception=" + this.b + ", appExitInfo=" + this.c + ", signal=" + this.d + ", binaries=" + this.e + qqh.e;
    }

    private ki0(@l1b List<t33.f.d.a.b.e> list, @l1b t33.f.d.a.b.c cVar, @l1b t33.a aVar, t33.f.d.a.b.AbstractC0673d abstractC0673d, List<t33.f.d.a.b.AbstractC0669a> list2) {
        this.a = list;
        this.b = cVar;
        this.c = aVar;
        this.d = abstractC0673d;
        this.e = list2;
    }
}
