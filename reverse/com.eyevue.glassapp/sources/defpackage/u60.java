package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u60 {
    @dza
    public static final <K, V> t60<K, V> arrayMapOf() {
        return new t60<>();
    }

    @dza
    public static final <K, V> t60<K, V> arrayMapOf(@dza zvb<? extends K, ? extends V>... zvbVarArr) {
        t08.checkNotNullParameter(zvbVarArr, "pairs");
        t60<K, V> t60Var = new t60<>(zvbVarArr.length);
        for (zvb<? extends K, ? extends V> zvbVar : zvbVarArr) {
            t60Var.put(zvbVar.getFirst(), zvbVar.getSecond());
        }
        return t60Var;
    }
}
