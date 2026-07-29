package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@j65
@s65
@o1d
public final class exg extends ntc<axg, bxg, cxg> implements tc8<bxg> {

    @dza
    public static final exg c = new exg();

    private exg() {
        super(qf1.serializer(axg.b));
    }

    @Override // defpackage.t0
    public /* bridge */ /* synthetic */ int collectionSize(Object obj) {
        return f(((bxg) obj).m968unboximpl());
    }

    @Override // defpackage.ntc
    public /* bridge */ /* synthetic */ bxg empty() {
        return bxg.m952boximpl(g());
    }

    public int f(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$collectionSize");
        return bxg.m960getSizeimpl(bArr);
    }

    @dza
    public byte[] g() {
        return bxg.m953constructorimpl(0);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza cxg cxgVar, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(cxgVar, "builder");
        cxgVar.m1109append7apg3OU$kotlinx_serialization_core(axg.m802constructorimpl(vm2Var.decodeInlineElement(getDescriptor(), i).decodeByte()));
    }

    @dza
    public cxg i(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "$this$toBuilder");
        return new cxg(bArr, null);
    }

    public void j(@dza ym2 ym2Var, @dza byte[] bArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(bArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeInlineElement(getDescriptor(), i2).encodeByte(bxg.m959getw2LRezQ(bArr, i2));
        }
    }

    @Override // defpackage.t0
    public /* bridge */ /* synthetic */ Object toBuilder(Object obj) {
        return i(((bxg) obj).m968unboximpl());
    }

    @Override // defpackage.ntc
    public /* bridge */ /* synthetic */ void writeContent(ym2 ym2Var, bxg bxgVar, int i) {
        j(ym2Var, bxgVar.m968unboximpl(), i);
    }
}
