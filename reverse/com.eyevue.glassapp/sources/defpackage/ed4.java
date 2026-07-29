package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class ed4 extends ntc<Double, double[], bd4> implements tc8<double[]> {

    @dza
    public static final ed4 c = new ed4();

    private ed4() {
        super(qf1.serializer(id4.a));
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return dArr.length;
    }

    @Override // defpackage.ntc
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public double[] empty() {
        return new double[0];
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza bd4 bd4Var, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(bd4Var, "builder");
        bd4Var.append$kotlinx_serialization_core(vm2Var.decodeDoubleElement(getDescriptor(), i));
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public bd4 toBuilder(@dza double[] dArr) {
        t08.checkNotNullParameter(dArr, "<this>");
        return new bd4(dArr);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void writeContent(@dza ym2 ym2Var, @dza double[] dArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(dArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeDoubleElement(getDescriptor(), i2, dArr[i2]);
        }
    }
}
