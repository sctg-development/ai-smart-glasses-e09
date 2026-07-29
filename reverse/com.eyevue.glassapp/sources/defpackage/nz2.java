package defpackage;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface nz2 extends in2 {
    void abandonChanges();

    void applyChanges();

    void applyLateChanges();

    void changesApplied();

    void composeContent(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var);

    <R> R delegateInvalidations(@k1b nz2 nz2Var, int i, @dza dm6<? extends R> dm6Var);

    @nx7
    void disposeUnusedMovableContent(@dza bka bkaVar);

    boolean getHasPendingChanges();

    @nx7
    void insertMovableContent(@dza List<zvb<cka, cka>> list);

    void invalidateAll();

    boolean isComposing();

    boolean observesAnyOf(@dza Set<? extends Object> set);

    void prepareCompose(@dza dm6<u1h> dm6Var);

    boolean recompose();

    void recordModificationsOf(@dza Set<? extends Object> set);

    void recordReadOf(@dza Object obj);

    void recordWriteOf(@dza Object obj);

    @nx7
    void verifyConsistent();
}
