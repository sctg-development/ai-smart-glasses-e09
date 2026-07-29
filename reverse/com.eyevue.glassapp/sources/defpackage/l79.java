package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class l79 extends ntc<Long, long[], h79> implements tc8<long[]> {

    @dza
    public static final l79 c = new l79();

    private l79() {
        super(qf1.serializer(n79.a));
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr.length;
    }

    @Override // defpackage.ntc
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public long[] empty() {
        return new long[0];
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza h79 h79Var, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(h79Var, "builder");
        h79Var.append$kotlinx_serialization_core(vm2Var.decodeLongElement(getDescriptor(), i));
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public h79 toBuilder(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return new h79(jArr);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void writeContent(@dza ym2 ym2Var, @dza long[] jArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(jArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeLongElement(getDescriptor(), i2, jArr[i2]);
        }
    }
}
