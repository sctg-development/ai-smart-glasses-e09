package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lo8 {
    @dza
    @u55
    public static final ko8 LazyListPrefetchStrategy(int i) {
        return new tq3(i);
    }

    public static /* synthetic */ ko8 LazyListPrefetchStrategy$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 2;
        }
        return LazyListPrefetchStrategy(i);
    }
}
