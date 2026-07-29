package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class ms5 extends ntc<Float, float[], is5> implements tc8<float[]> {

    @dza
    public static final ms5 c = new ms5();

    private ms5() {
        super(qf1.serializer(ns5.a));
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return fArr.length;
    }

    @Override // defpackage.ntc
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public float[] empty() {
        return new float[0];
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza is5 is5Var, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(is5Var, "builder");
        is5Var.append$kotlinx_serialization_core(vm2Var.decodeFloatElement(getDescriptor(), i));
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public is5 toBuilder(@dza float[] fArr) {
        t08.checkNotNullParameter(fArr, "<this>");
        return new is5(fArr);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void writeContent(@dza ym2 ym2Var, @dza float[] fArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(fArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeFloatElement(getDescriptor(), i2, fArr[i2]);
        }
    }
}
