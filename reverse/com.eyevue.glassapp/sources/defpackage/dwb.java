package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class dwb<K, V> extends we8<K, V, zvb<? extends K, ? extends V>> {

    @dza
    public final hhe c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwb(@dza final tc8<K> tc8Var, @dza final tc8<V> tc8Var2) {
        super(tc8Var, tc8Var2, null);
        t08.checkNotNullParameter(tc8Var, "keySerializer");
        t08.checkNotNullParameter(tc8Var2, "valueSerializer");
        this.c = phe.buildClassSerialDescriptor("kotlin.Pair", new hhe[0], new gm6() { // from class: cwb
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return dwb.descriptor$lambda$0(tc8Var, tc8Var2, (az1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor$lambda$0(tc8 tc8Var, tc8 tc8Var2, az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "$this$buildClassSerialDescriptor");
        az1.element$default(az1Var, "first", tc8Var.getDescriptor(), null, false, 12, null);
        az1.element$default(az1Var, "second", tc8Var2.getDescriptor(), null, false, 12, null);
        return u1h.a;
    }

    @Override // defpackage.we8
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public K getKey(@dza zvb<? extends K, ? extends V> zvbVar) {
        t08.checkNotNullParameter(zvbVar, "<this>");
        return zvbVar.getFirst();
    }

    @Override // defpackage.we8
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public V getValue(@dza zvb<? extends K, ? extends V> zvbVar) {
        t08.checkNotNullParameter(zvbVar, "<this>");
        return zvbVar.getSecond();
    }

    @Override // defpackage.we8
    @dza
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public zvb<K, V> toResult(K k, V v) {
        return rtg.to(k, v);
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.c;
    }
}
