package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class oqg implements nqg {
    public final Set<it4> a;
    public final mqg b;
    public final sqg c;

    public oqg(Set<it4> set, mqg mqgVar, sqg sqgVar) {
        this.a = set;
        this.b = mqgVar;
        this.c = sqgVar;
    }

    @Override // defpackage.nqg
    public <T> jqg<T> getTransport(String str, Class<T> cls, ung<T, byte[]> ungVar) {
        return getTransport(str, cls, it4.of("proto"), ungVar);
    }

    @Override // defpackage.nqg
    public <T> jqg<T> getTransport(String str, Class<T> cls, it4 it4Var, ung<T, byte[]> ungVar) {
        if (this.a.contains(it4Var)) {
            return new rqg(this.b, str, it4Var, ungVar, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", it4Var, this.a));
    }
}
