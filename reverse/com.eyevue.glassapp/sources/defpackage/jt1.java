package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class jt1 extends ntc<Character, char[], ft1> implements tc8<char[]> {

    @dza
    public static final jt1 c = new jt1();

    private jt1() {
        super(qf1.serializer(nt1.a));
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    @Override // defpackage.ntc
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public char[] empty() {
        return new char[0];
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza ft1 ft1Var, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(ft1Var, "builder");
        ft1Var.append$kotlinx_serialization_core(vm2Var.decodeCharElement(getDescriptor(), i));
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public ft1 toBuilder(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return new ft1(cArr);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void writeContent(@dza ym2 ym2Var, @dza char[] cArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(cArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeCharElement(getDescriptor(), i2, cArr[i2]);
        }
    }
}
