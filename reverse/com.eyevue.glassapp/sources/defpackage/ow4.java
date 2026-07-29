package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum ow4 implements pt2 {
    AUTH(0),
    HTTP(1),
    UNKNOWN(-1);

    public final int a;

    ow4(int i) {
        this.a = i;
    }

    public static ow4 valueOf(int i) {
        if (i == 0) {
            return AUTH;
        }
        return i == 1 ? HTTP : UNKNOWN;
    }

    @Override // defpackage.pt2
    public int getValue() {
        return this.a;
    }
}
