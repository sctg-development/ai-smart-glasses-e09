package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ul8 {
    @dza
    @u55
    public static final tl8 LazyGridPrefetchStrategy(int i) {
        return new sq3(i);
    }

    public static /* synthetic */ tl8 LazyGridPrefetchStrategy$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return LazyGridPrefetchStrategy(i);
    }
}
