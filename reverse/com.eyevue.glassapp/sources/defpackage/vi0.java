package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class vi0 extends t33.f.d.AbstractC0680f {
    public final List<t33.f.d.e> a;

    public static final class b extends t33.f.d.AbstractC0680f.a {
        public List<t33.f.d.e> a;

        @Override // t33.f.d.AbstractC0680f.a
        public t33.f.d.AbstractC0680f build() {
            List<t33.f.d.e> list = this.a;
            if (list != null) {
                return new vi0(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // t33.f.d.AbstractC0680f.a
        public t33.f.d.AbstractC0680f.a setRolloutAssignments(List<t33.f.d.e> list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.a = list;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t33.f.d.AbstractC0680f) {
            return this.a.equals(((t33.f.d.AbstractC0680f) obj).getRolloutAssignments());
        }
        return false;
    }

    @Override // t33.f.d.AbstractC0680f
    @kya
    @us4.a(name = "assignments")
    public List<t33.f.d.e> getRolloutAssignments() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.a + qqh.e;
    }

    private vi0(List<t33.f.d.e> list) {
        this.a = list;
    }
}
