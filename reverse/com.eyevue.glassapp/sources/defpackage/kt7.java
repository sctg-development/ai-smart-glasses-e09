package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class kt7 extends ntc<Integer, int[], ht7> implements tc8<int[]> {

    @dza
    public static final kt7 c = new kt7();

    private kt7() {
        super(qf1.serializer(lt7.a));
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    @Override // defpackage.ntc
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int[] empty() {
        return new int[0];
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza ht7 ht7Var, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(ht7Var, "builder");
        ht7Var.append$kotlinx_serialization_core(vm2Var.decodeIntElement(getDescriptor(), i));
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ht7 toBuilder(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return new ht7(iArr);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void writeContent(@dza ym2 ym2Var, @dza int[] iArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(iArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeIntElement(getDescriptor(), i2, iArr[i2]);
        }
    }
}
