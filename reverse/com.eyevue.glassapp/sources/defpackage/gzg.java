package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@j65
@s65
@o1d
public final class gzg extends ntc<czg, dzg, ezg> implements tc8<dzg> {

    @dza
    public static final gzg c = new gzg();

    private gzg() {
        super(qf1.serializer(czg.b));
    }

    @Override // defpackage.t0
    public /* bridge */ /* synthetic */ int collectionSize(Object obj) {
        return f(((dzg) obj).m1515unboximpl());
    }

    @Override // defpackage.ntc
    public /* bridge */ /* synthetic */ dzg empty() {
        return dzg.m1499boximpl(g());
    }

    public int f(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$collectionSize");
        return dzg.m1507getSizeimpl(sArr);
    }

    @dza
    public short[] g() {
        return dzg.m1500constructorimpl(0);
    }

    @Override // defpackage.ntc
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void readElement(@dza vm2 vm2Var, int i, @dza ezg ezgVar, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(ezgVar, "builder");
        ezgVar.m1753appendxj2QHRw$kotlinx_serialization_core(czg.m1154constructorimpl(vm2Var.decodeInlineElement(getDescriptor(), i).decodeShort()));
    }

    @dza
    public ezg i(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "$this$toBuilder");
        return new ezg(sArr, null);
    }

    public void j(@dza ym2 ym2Var, @dza short[] sArr, int i) {
        t08.checkNotNullParameter(ym2Var, "encoder");
        t08.checkNotNullParameter(sArr, "content");
        for (int i2 = 0; i2 < i; i2++) {
            ym2Var.encodeInlineElement(getDescriptor(), i2).encodeShort(dzg.m1506getMh2AYeg(sArr, i2));
        }
    }

    @Override // defpackage.t0
    public /* bridge */ /* synthetic */ Object toBuilder(Object obj) {
        return i(((dzg) obj).m1515unboximpl());
    }

    @Override // defpackage.ntc
    public /* bridge */ /* synthetic */ void writeContent(ym2 ym2Var, dzg dzgVar, int i) {
        j(ym2Var, dzgVar.m1515unboximpl(), i);
    }
}
