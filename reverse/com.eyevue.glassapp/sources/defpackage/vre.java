package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class vre extends ntc<Short, short[], ure> implements tc8<short[]> {

    @dza
    public static final vre c = new vre();

    private vre() {
        super(qf1.serializer(wre.a));
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @Override // defpackage.ntc
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public short[] empty() {
        return new short[0];
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza ure ureVar, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(ureVar, "builder");
        ureVar.append$kotlinx_serialization_core(vm2Var.decodeShortElement(getDescriptor(), i));
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ure toBuilder(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return new ure(sArr);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void writeContent(@dza ym2 ym2Var, @dza short[] sArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(sArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeShortElement(getDescriptor(), i2, sArr[i2]);
        }
    }
}
