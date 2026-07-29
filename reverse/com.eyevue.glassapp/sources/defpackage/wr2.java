package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@kha
public abstract class wr2 {
    public static final String a = "operation-timeout";

    @k0d
    @esa(tr2.c.a)
    public static int k() {
        return 3;
    }

    @k0d
    @esa(tr2.c.b)
    public static int l() {
        return 23;
    }

    @k0d
    public static BluetoothGatt m(l71 l71Var) {
        return l71Var.getBluetoothGatt();
    }

    @k0d
    public static ku1 n() {
        return new ku1(1, 2, 4, 8, 16, 32, 64);
    }

    @k0d
    public static mf7 o(@esa(tr2.b.b) boolean z, c0d<n69> c0dVar, c0d<z9g> c0dVar2) {
        return z ? c0dVar.get() : c0dVar2.get();
    }

    @k0d
    @esa("operation-timeout")
    public static lcg p(@esa(p02.g.b) e6e e6eVar, jcg jcgVar) {
        return new lcg(jcgVar.b, jcgVar.a, e6eVar);
    }

    @v01
    public abstract ds2 a(es2 es2Var);

    @i08
    @v01
    public abstract ss2 b(es2 es2Var);

    @v01
    public abstract hla c(kla klaVar);

    @i08
    @v01
    public abstract ss2 d(c74 c74Var);

    @v01
    public abstract j74 e(i74 i74Var);

    @v01
    public abstract k74 f(i74 i74Var);

    @v01
    public abstract jwd.c g(x89 x89Var);

    @i08
    @v01
    public abstract ss2 h(kla klaVar);

    @v01
    public abstract opb i(ppb ppbVar);

    @v01
    public abstract jwd j(kwd kwdVar);
}
