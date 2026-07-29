package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class m79 implements tc8<Long> {

    @dza
    public static final m79 a = new m79();

    @dza
    public static final hhe b = phe.PrimitiveSerialDescriptor("kotlinx.serialization.LongAsStringSerializer", ptc.i.a);

    private m79() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.gie
    public /* bridge */ /* synthetic */ void serialize(et4 et4Var, Object obj) {
        serialize(et4Var, ((Number) obj).longValue());
    }

    @Override // defpackage.t04
    @dza
    public Long deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        return Long.valueOf(Long.parseLong(vj3Var.decodeString()));
    }

    public void serialize(@dza et4 et4Var, long j) {
        t08.checkNotNullParameter(et4Var, "encoder");
        et4Var.encodeString(String.valueOf(j));
    }
}
