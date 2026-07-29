package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@j65
@s65
@o1d
public final class cyg extends ntc<qxg, zxg, ayg> implements tc8<zxg> {

    @dza
    public static final cyg c = new cyg();

    private cyg() {
        super(qf1.serializer(qxg.b));
    }

    @Override // defpackage.t0
    public /* bridge */ /* synthetic */ int collectionSize(Object obj) {
        return f(((zxg) obj).m6353unboximpl());
    }

    @Override // defpackage.ntc
    public /* bridge */ /* synthetic */ zxg empty() {
        return zxg.m6337boximpl(g());
    }

    public int f(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$collectionSize");
        return zxg.m6345getSizeimpl(iArr);
    }

    @dza
    public int[] g() {
        return zxg.m6338constructorimpl(0);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza ayg aygVar, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(aygVar, "builder");
        aygVar.m853appendWZ4Q5Ns$kotlinx_serialization_core(qxg.m4029constructorimpl(vm2Var.decodeInlineElement(getDescriptor(), i).decodeInt()));
    }

    @dza
    public ayg i(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "$this$toBuilder");
        return new ayg(iArr, null);
    }

    public void j(@dza ym2 ym2Var, @dza int[] iArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(iArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeInlineElement(getDescriptor(), i2).encodeInt(zxg.m6344getpVg5ArA(iArr, i2));
        }
    }

    @Override // defpackage.t0
    public /* bridge */ /* synthetic */ Object toBuilder(Object obj) {
        return i(((zxg) obj).m6353unboximpl());
    }

    @Override // defpackage.ntc
    public /* bridge */ /* synthetic */ void writeContent(ym2 ym2Var, zxg zxgVar, int i) {
        j(ym2Var, zxgVar.m6353unboximpl(), i);
    }
}
