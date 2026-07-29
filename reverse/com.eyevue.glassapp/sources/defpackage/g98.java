package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class g98 implements tc8<f98> {

    @dza
    public static final g98 a = new g98();

    @dza
    public static final hhe b = phe.buildSerialDescriptor$default("kotlinx.serialization.json.JsonNull", whe.b.a, new hhe[0], null, 8, null);

    private g98() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.t04
    @dza
    public f98 deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        l88.verify(vj3Var);
        if (vj3Var.decodeNotNullMark()) {
            throw new y78("Expected 'null' literal");
        }
        vj3Var.decodeNull();
        return f98.INSTANCE;
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza f98 f98Var) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(f98Var, "value");
        l88.verify(et4Var);
        et4Var.encodeNull();
    }
}
