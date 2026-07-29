package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class hs2 implements gs2 {
    public final int a;
    public final int b;
    public final int c;

    public hs2(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // defpackage.gs2
    public int getConnectionInterval() {
        return this.a;
    }

    @Override // defpackage.gs2
    public int getSlaveLatency() {
        return this.b;
    }

    @Override // defpackage.gs2
    public int getSupervisionTimeout() {
        return this.c;
    }
}
