package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@j65
@s65
@o1d
public final class myg extends ntc<iyg, jyg, kyg> implements tc8<jyg> {

    @dza
    public static final myg c = new myg();

    private myg() {
        super(qf1.serializer(iyg.b));
    }

    @Override // defpackage.t0
    public /* bridge */ /* synthetic */ int collectionSize(Object obj) {
        return f(((jyg) obj).m2524unboximpl());
    }

    @Override // defpackage.ntc
    public /* bridge */ /* synthetic */ jyg empty() {
        return jyg.m2508boximpl(g());
    }

    public int f(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$collectionSize");
        return jyg.m2516getSizeimpl(jArr);
    }

    @dza
    public long[] g() {
        return jyg.m2509constructorimpl(0);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza kyg kygVar, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(kygVar, "builder");
        kygVar.m3039appendVKZWuLQ$kotlinx_serialization_core(iyg.m2347constructorimpl(vm2Var.decodeInlineElement(getDescriptor(), i).decodeLong()));
    }

    @dza
    public kyg i(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "$this$toBuilder");
        return new kyg(jArr, null);
    }

    public void j(@dza ym2 ym2Var, @dza long[] jArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(jArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeInlineElement(getDescriptor(), i2).encodeLong(jyg.m2515getsVKNKU(jArr, i2));
        }
    }

    @Override // defpackage.t0
    public /* bridge */ /* synthetic */ Object toBuilder(Object obj) {
        return i(((jyg) obj).m2524unboximpl());
    }

    @Override // defpackage.ntc
    public /* bridge */ /* synthetic */ void writeContent(ym2 ym2Var, jyg jygVar, int i) {
        j(ym2Var, jygVar.m2524unboximpl(), i);
    }
}
