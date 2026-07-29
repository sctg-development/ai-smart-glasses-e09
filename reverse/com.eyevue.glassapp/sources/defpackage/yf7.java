package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface yf7 extends wj3<ak3, si7, zf7> {

    public interface a {

        @Deprecated
        public static final a a = new p11.c();

        yf7 createImageDecoder();

        int supportsFormat(androidx.media3.common.a aVar);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.wj3
    @l1b
    si7 dequeueOutputBuffer() throws zf7;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.wj3
    void queueInputBuffer(ak3 ak3Var) throws zf7;
}
