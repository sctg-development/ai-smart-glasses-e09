package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nObserverModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObserverModifierNode.kt\nandroidx/compose/ui/node/ObserverModifierNodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
public final class ahb {
    public static final <T extends e.d & zgb> void observeReads(@dza T t, @dza dm6<u1h> dm6Var) {
        bhb ownerScope$ui_release = t.getOwnerScope$ui_release();
        if (ownerScope$ui_release == null) {
            ownerScope$ui_release = new bhb(t);
            t.setOwnerScope$ui_release(ownerScope$ui_release);
        }
        xw3.requireOwner(t).getSnapshotObserver().observeReads$ui_release(ownerScope$ui_release, bhb.b.getOnObserveReadsChanged$ui_release(), dm6Var);
    }
}
