package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class uh0 extends xu0 {
    public final List<f59> a;

    public uh0(List<f59> list) {
        if (list == null) {
            throw new NullPointerException("Null logRequests");
        }
        this.a = list;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xu0) {
            return this.a.equals(((xu0) obj).getLogRequests());
        }
        return false;
    }

    @Override // defpackage.xu0
    @kya
    @us4.a(name = "logRequest")
    public List<f59> getLogRequests() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.a + qqh.e;
    }
}
