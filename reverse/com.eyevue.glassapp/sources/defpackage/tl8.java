package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public interface tl8 {
    @k1b
    default yrc getPrefetchScheduler() {
        return null;
    }

    void onNestedPrefetch(@dza mta mtaVar, int i);

    void onScroll(@dza sl8 sl8Var, float f, @dza kl8 kl8Var);

    void onVisibleItemsUpdated(@dza sl8 sl8Var, @dza kl8 kl8Var);
}
