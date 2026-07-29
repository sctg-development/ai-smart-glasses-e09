package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ji0 extends t33.f.d.a {
    public final t33.f.d.a.b a;
    public final List<t33.d> b;
    public final List<t33.d> c;
    public final Boolean d;
    public final t33.f.d.a.c e;
    public final List<t33.f.d.a.c> f;
    public final int g;

    public static final class b extends t33.f.d.a.AbstractC0668a {
        public t33.f.d.a.b a;
        public List<t33.d> b;
        public List<t33.d> c;
        public Boolean d;
        public t33.f.d.a.c e;
        public List<t33.f.d.a.c> f;
        public int g;
        public byte h;

        @Override // t33.f.d.a.AbstractC0668a
        public t33.f.d.a build() {
            t33.f.d.a.b bVar;
            if (this.h == 1 && (bVar = this.a) != null) {
                return new ji0(bVar, this.b, this.c, this.d, this.e, this.f, this.g);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" execution");
            }
            if ((1 & this.h) == 0) {
                sb.append(" uiOrientation");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.a.AbstractC0668a
        public t33.f.d.a.AbstractC0668a setAppProcessDetails(@l1b List<t33.f.d.a.c> list) {
            this.f = list;
            return this;
        }

        @Override // t33.f.d.a.AbstractC0668a
        public t33.f.d.a.AbstractC0668a setBackground(@l1b Boolean bool) {
            this.d = bool;
            return this;
        }

        @Override // t33.f.d.a.AbstractC0668a
        public t33.f.d.a.AbstractC0668a setCurrentProcessDetails(@l1b t33.f.d.a.c cVar) {
            this.e = cVar;
            return this;
        }

        @Override // t33.f.d.a.AbstractC0668a
        public t33.f.d.a.AbstractC0668a setCustomAttributes(List<t33.d> list) {
            this.b = list;
            return this;
        }

        @Override // t33.f.d.a.AbstractC0668a
        public t33.f.d.a.AbstractC0668a setExecution(t33.f.d.a.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null execution");
            }
            this.a = bVar;
            return this;
        }

        @Override // t33.f.d.a.AbstractC0668a
        public t33.f.d.a.AbstractC0668a setInternalKeys(List<t33.d> list) {
            this.c = list;
            return this;
        }

        @Override // t33.f.d.a.AbstractC0668a
        public t33.f.d.a.AbstractC0668a setUiOrientation(int i) {
            this.g = i;
            this.h = (byte) (this.h | 1);
            return this;
        }

        public b() {
        }

        private b(t33.f.d.a aVar) {
            this.a = aVar.getExecution();
            this.b = aVar.getCustomAttributes();
            this.c = aVar.getInternalKeys();
            this.d = aVar.getBackground();
            this.e = aVar.getCurrentProcessDetails();
            this.f = aVar.getAppProcessDetails();
            this.g = aVar.getUiOrientation();
            this.h = (byte) 1;
        }
    }

    public boolean equals(Object obj) {
        List<t33.d> list;
        List<t33.d> list2;
        Boolean bool;
        t33.f.d.a.c cVar;
        List<t33.f.d.a.c> list3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.a)) {
            return false;
        }
        t33.f.d.a aVar = (t33.f.d.a) obj;
        return this.a.equals(aVar.getExecution()) && ((list = this.b) != null ? list.equals(aVar.getCustomAttributes()) : aVar.getCustomAttributes() == null) && ((list2 = this.c) != null ? list2.equals(aVar.getInternalKeys()) : aVar.getInternalKeys() == null) && ((bool = this.d) != null ? bool.equals(aVar.getBackground()) : aVar.getBackground() == null) && ((cVar = this.e) != null ? cVar.equals(aVar.getCurrentProcessDetails()) : aVar.getCurrentProcessDetails() == null) && ((list3 = this.f) != null ? list3.equals(aVar.getAppProcessDetails()) : aVar.getAppProcessDetails() == null) && this.g == aVar.getUiOrientation();
    }

    @Override // t33.f.d.a
    @l1b
    public List<t33.f.d.a.c> getAppProcessDetails() {
        return this.f;
    }

    @Override // t33.f.d.a
    @l1b
    public Boolean getBackground() {
        return this.d;
    }

    @Override // t33.f.d.a
    @l1b
    public t33.f.d.a.c getCurrentProcessDetails() {
        return this.e;
    }

    @Override // t33.f.d.a
    @l1b
    public List<t33.d> getCustomAttributes() {
        return this.b;
    }

    @Override // t33.f.d.a
    @kya
    public t33.f.d.a.b getExecution() {
        return this.a;
    }

    @Override // t33.f.d.a
    @l1b
    public List<t33.d> getInternalKeys() {
        return this.c;
    }

    @Override // t33.f.d.a
    public int getUiOrientation() {
        return this.g;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        List<t33.d> list = this.b;
        int iHashCode2 = (iHashCode ^ (list == null ? 0 : list.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        List<t33.d> list2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 ^ (bool == null ? 0 : bool.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.d.a.c cVar = this.e;
        int iHashCode5 = (iHashCode4 ^ (cVar == null ? 0 : cVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        List<t33.f.d.a.c> list3 = this.f;
        return ((iHashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.g;
    }

    @Override // t33.f.d.a
    public t33.f.d.a.AbstractC0668a toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "Application{execution=" + this.a + ", customAttributes=" + this.b + ", internalKeys=" + this.c + ", background=" + this.d + ", currentProcessDetails=" + this.e + ", appProcessDetails=" + this.f + ", uiOrientation=" + this.g + qqh.e;
    }

    private ji0(t33.f.d.a.b bVar, @l1b List<t33.d> list, @l1b List<t33.d> list2, @l1b Boolean bool, @l1b t33.f.d.a.c cVar, @l1b List<t33.f.d.a.c> list3, int i) {
        this.a = bVar;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = cVar;
        this.f = list3;
        this.g = i;
    }
}
