package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nDataStoreInMemoryCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreInMemoryCache.kt\nandroidx/datastore/core/DataStoreInMemoryCache\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,79:1\n198#2,5:80\n*S KotlinDebug\n*F\n+ 1 DataStoreInMemoryCache.kt\nandroidx/datastore/core/DataStoreInMemoryCache\n*L\n45#1:80,5\n*E\n"})
public final class yg3<T> {

    @dza
    public final kqa<zef<T>> a;

    public yg3() {
        yzg yzgVar = yzg.b;
        t08.checkNotNull(yzgVar, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.a = gff.MutableStateFlow(yzgVar);
    }

    private static /* synthetic */ void getCachedValue$annotations() {
    }

    @dza
    public final zef<T> getCurrentState() {
        return this.a.getValue();
    }

    @dza
    public final iu5<zef<T>> getFlow() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    @dza
    public final zef<T> tryUpdate(@dza zef<T> zefVar) {
        zef<T> value;
        zef<T> zefVar2;
        t08.checkNotNullParameter(zefVar, "newState");
        kqa<zef<T>> kqaVar = this.a;
        do {
            value = kqaVar.getValue();
            zefVar2 = value;
            if (zefVar2 instanceof m8d ? true : t08.areEqual(zefVar2, yzg.b)) {
                zefVar2 = zefVar;
            } else if (zefVar2 instanceof te3) {
                if (zefVar.getVersion() > zefVar2.getVersion()) {
                    zefVar2 = zefVar;
                }
            } else if (!(zefVar2 instanceof ok5)) {
                throw new ixa();
            }
        } while (!kqaVar.compareAndSet(value, zefVar2));
        return zefVar2;
    }
}
