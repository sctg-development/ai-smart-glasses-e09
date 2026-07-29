package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class x98<T> implements tc8<T> {

    @dza
    public final tc8<T> a;

    public x98(@dza tc8<T> tc8Var) {
        t08.checkNotNullParameter(tc8Var, "tSerializer");
        this.a = tc8Var;
    }

    @dza
    public a88 a(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        return a88Var;
    }

    @dza
    public a88 b(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "element");
        return a88Var;
    }

    @Override // defpackage.t04
    @dza
    public final T deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        w78 w78VarAsJsonDecoder = l88.asJsonDecoder(vj3Var);
        return (T) w78VarAsJsonDecoder.getJson().decodeFromJsonElement(this.a, a(w78VarAsJsonDecoder.decodeJsonElement()));
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.a.getDescriptor();
    }

    @Override // defpackage.gie
    public final void serialize(@dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        m88 m88VarAsJsonEncoder = l88.asJsonEncoder(et4Var);
        m88VarAsJsonEncoder.encodeJsonElement(b(mrg.writeJson(m88VarAsJsonEncoder.getJson(), t, this.a)));
    }
}
