package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class mza implements tc8 {

    @dza
    public static final mza a = new mza();

    @dza
    public static final hhe b = lza.a;

    private mza() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.t04
    @dza
    public Void deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        throw new fie("'kotlin.Nothing' does not have instances");
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza Void r3) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(r3, "value");
        throw new fie("'kotlin.Nothing' cannot be serialized");
    }
}
