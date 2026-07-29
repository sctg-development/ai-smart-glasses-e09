package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class sh0 extends bm0 {
    public final Iterable<ux4> a;
    public final byte[] b;

    public static final class b extends bm0.a {
        public Iterable<ux4> a;
        public byte[] b;

        @Override // bm0.a
        public bm0 build() {
            String str = "";
            if (this.a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new sh0(this.a, this.b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // bm0.a
        public bm0.a setEvents(Iterable<ux4> iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.a = iterable;
            return this;
        }

        @Override // bm0.a
        public bm0.a setExtras(@l1b byte[] bArr) {
            this.b = bArr;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bm0)) {
            return false;
        }
        bm0 bm0Var = (bm0) obj;
        if (this.a.equals(bm0Var.getEvents())) {
            if (Arrays.equals(this.b, bm0Var instanceof sh0 ? ((sh0) bm0Var).b : bm0Var.getExtras())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bm0
    public Iterable<ux4> getEvents() {
        return this.a;
    }

    @Override // defpackage.bm0
    @l1b
    public byte[] getExtras() {
        return this.b;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.a + ", extras=" + Arrays.toString(this.b) + qqh.e;
    }

    private sh0(Iterable<ux4> iterable, @l1b byte[] bArr) {
        this.a = iterable;
        this.b = bArr;
    }
}
