package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class gxg implements tc8<axg> {

    @dza
    public static final gxg a = new gxg();

    @dza
    public static final hhe b = mp7.InlinePrimitiveDescriptor("kotlin.UByte", qf1.serializer(ji1.a));

    private gxg() {
    }

    @Override // defpackage.t04
    public /* bridge */ /* synthetic */ Object deserialize(vj3 vj3Var) {
        return axg.m796boximpl(m2110deserializeWa3L5BU(vj3Var));
    }

    /* JADX INFO: renamed from: deserialize-Wa3L5BU, reason: not valid java name */
    public byte m2110deserializeWa3L5BU(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return axg.m802constructorimpl(vj3Var.decodeInline(getDescriptor()).decodeByte());
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        m2111serializeEK6454(et4Var, ((axg) obj).m852unboximpl());
    }

    /* JADX INFO: renamed from: serialize-EK-6454, reason: not valid java name */
    public void m2111serializeEK6454(@dza et4 et4Var, byte b2) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeInline(getDescriptor()).encodeByte(b2);
    }
}
