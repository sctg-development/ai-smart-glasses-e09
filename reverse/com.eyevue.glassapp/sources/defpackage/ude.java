package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ude {
    @dza
    f89<fde> createSubSelections(@dza fde fdeVar);

    void forEachMiddleInfo(@dza gm6<? super dde, u1h> gm6Var);

    @dza
    t83 getCrossStatus();

    @dza
    dde getCurrentInfo();

    @dza
    dde getEndInfo();

    int getEndSlot();

    @dza
    dde getFirstInfo();

    @dza
    dde getLastInfo();

    @k1b
    fde getPreviousSelection();

    int getSize();

    @dza
    dde getStartInfo();

    int getStartSlot();

    boolean isStartHandle();

    boolean shouldRecomputeSelection(@k1b ude udeVar);
}
