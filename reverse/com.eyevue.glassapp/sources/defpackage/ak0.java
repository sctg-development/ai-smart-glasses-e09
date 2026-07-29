package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class ak0 extends hsd {
    public final Set<esd> a;

    public ak0(Set<esd> set) {
        if (set == null) {
            throw new NullPointerException("Null rolloutAssignments");
        }
        this.a = set;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hsd) {
            return this.a.equals(((hsd) obj).getRolloutAssignments());
        }
        return false;
    }

    @Override // defpackage.hsd
    @kya
    public Set<esd> getRolloutAssignments() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.a + qqh.e;
    }
}
