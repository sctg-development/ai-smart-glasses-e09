package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public enum k42 implements pt2 {
    CODEC_ENCODE(0),
    CODEC_DECODE(1);

    public final int a;

    k42(int i) {
        this.a = i;
    }

    public static k42 valueOf(int i) {
        if (i == 0) {
            return CODEC_ENCODE;
        }
        if (i == 1) {
            return CODEC_DECODE;
        }
        return null;
    }

    @Override // defpackage.pt2
    public int getValue() {
        return this.a;
    }
}
