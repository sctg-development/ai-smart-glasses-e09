package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class a91 extends ntc<Boolean, boolean[], x81> implements tc8<boolean[]> {

    @dza
    public static final a91 c = new a91();

    private a91() {
        super(qf1.serializer(c91.a));
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    @Override // defpackage.ntc
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean[] empty() {
        return new boolean[0];
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza x81 x81Var, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(x81Var, "builder");
        x81Var.append$kotlinx_serialization_core(vm2Var.decodeBooleanElement(getDescriptor(), i));
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public x81 toBuilder(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return new x81(zArr);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void writeContent(@dza ym2 ym2Var, @dza boolean[] zArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(zArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeBooleanElement(getDescriptor(), i2, zArr[i2]);
        }
    }
}
