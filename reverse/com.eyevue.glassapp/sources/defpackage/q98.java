package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class q98 implements tc8<n98> {

    @dza
    public static final q98 a = new q98();

    @dza
    public static final hhe b = phe.buildSerialDescriptor$default("kotlinx.serialization.json.JsonPrimitive", ptc.i.a, new hhe[0], null, 8, null);

    private q98() {
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return b;
    }

    @Override // defpackage.t04
    @dza
    public n98 deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        a88 a88VarDecodeJsonElement = l88.asJsonDecoder(vj3Var).decodeJsonElement();
        if (a88VarDecodeJsonElement instanceof n98) {
            return (n98) a88VarDecodeJsonElement;
        }
        throw q88.JsonDecodingException(-1, "Unexpected JSON element, expected JsonPrimitive, had " + sdd.getOrCreateKotlinClass(a88VarDecodeJsonElement.getClass()), a88VarDecodeJsonElement.toString());
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza n98 n98Var) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(n98Var, "value");
        l88.verify(et4Var);
        if (n98Var instanceof f98) {
            et4Var.encodeSerializableValue(g98.a, f98.INSTANCE);
        } else {
            et4Var.encodeSerializableValue(z88.a, (y88) n98Var);
        }
    }
}
