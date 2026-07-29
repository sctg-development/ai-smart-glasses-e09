package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public interface ko8 {
    @k1b
    default yrc getPrefetchScheduler() {
        return null;
    }

    void onNestedPrefetch(@dza mta mtaVar, int i);

    void onScroll(@dza jo8 jo8Var, float f, @dza do8 do8Var);

    void onVisibleItemsUpdated(@dza jo8 jo8Var, @dza do8 do8Var);
}
