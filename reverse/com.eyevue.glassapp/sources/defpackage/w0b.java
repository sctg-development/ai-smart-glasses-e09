package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class w0b extends ar0 {
    public final int c;
    public final int d;

    public w0b(int i, int i2) {
        this.c = i;
        this.d = i2;
    }

    @Override // defpackage.ar0, defpackage.ld7
    public byte[] getParamData() {
        return new byte[]{(byte) this.c, (byte) this.d};
    }

    public int getReconnect() {
        return this.d;
    }

    public int getWay() {
        return this.c;
    }

    @Override // defpackage.ar0
    public String toString() {
        return "NotifyCommunicationWayParam{way=" + this.c + ", reconnect=" + this.d + '}';
    }
}
