package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class uj0 extends usb {
    public final int a;
    public final wqa b;

    public uj0(int i, wqa wqaVar) {
        this.a = i;
        if (wqaVar == null) {
            throw new NullPointerException("Null mutation");
        }
        this.b = wqaVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof usb)) {
            return false;
        }
        usb usbVar = (usb) obj;
        return this.a == usbVar.getLargestBatchId() && this.b.equals(usbVar.getMutation());
    }

    @Override // defpackage.usb
    public int getLargestBatchId() {
        return this.a;
    }

    @Override // defpackage.usb
    public wqa getMutation() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode();
    }

    public String toString() {
        return "Overlay{largestBatchId=" + this.a + ", mutation=" + this.b + qqh.e;
    }
}
