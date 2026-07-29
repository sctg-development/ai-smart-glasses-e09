package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum o2i implements pt2 {
    MEM(0),
    FILE(1),
    UNKNOWN(-1);

    public final int a;

    o2i(int i) {
        this.a = i;
    }

    @Override // defpackage.pt2
    public int getValue() {
        return this.a;
    }
}
