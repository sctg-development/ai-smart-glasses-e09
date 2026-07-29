package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ci0 extends t33.e {
    public final List<t33.e.b> a;
    public final String b;

    public static final class b extends t33.e.a {
        public List<t33.e.b> a;
        public String b;

        @Override // t33.e.a
        public t33.e build() {
            List<t33.e.b> list = this.a;
            if (list != null) {
                return new ci0(list, this.b);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // t33.e.a
        public t33.e.a setFiles(List<t33.e.b> list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.a = list;
            return this;
        }

        @Override // t33.e.a
        public t33.e.a setOrgId(String str) {
            this.b = str;
            return this;
        }

        public b() {
        }

        private b(t33.e eVar) {
            this.a = eVar.getFiles();
            this.b = eVar.getOrgId();
        }
    }

    @Override // t33.e
    public t33.e.a a() {
        return new b(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.e)) {
            return false;
        }
        t33.e eVar = (t33.e) obj;
        if (this.a.equals(eVar.getFiles())) {
            String str = this.b;
            if (str == null) {
                if (eVar.getOrgId() == null) {
                    return true;
                }
            } else if (str.equals(eVar.getOrgId())) {
                return true;
            }
        }
        return false;
    }

    @Override // t33.e
    @kya
    public List<t33.e.b> getFiles() {
        return this.a;
    }

    @Override // t33.e
    @l1b
    public String getOrgId() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.a + ", orgId=" + this.b + qqh.e;
    }

    private ci0(List<t33.e.b> list, @l1b String str) {
        this.a = list;
        this.b = str;
    }
}
