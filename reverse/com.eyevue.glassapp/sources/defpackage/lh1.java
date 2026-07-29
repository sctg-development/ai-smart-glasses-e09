package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class lh1 extends ntc<Byte, byte[], bh1> implements tc8<byte[]> {

    @dza
    public static final lh1 c = new lh1();

    private lh1() {
        super(qf1.serializer(ji1.a));
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    @Override // defpackage.ntc
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public byte[] empty() {
        return new byte[0];
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza bh1 bh1Var, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(bh1Var, "builder");
        bh1Var.append$kotlinx_serialization_core(vm2Var.decodeByteElement(getDescriptor(), i));
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public bh1 toBuilder(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return new bh1(bArr);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void writeContent(@dza ym2 ym2Var, @dza byte[] bArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(bArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeByteElement(getDescriptor(), i2, bArr[i2]);
        }
    }
}
