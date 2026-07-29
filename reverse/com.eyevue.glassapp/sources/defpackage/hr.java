package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidScrollable.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidScrollable.android.kt\nandroidx/compose/foundation/gestures/AndroidConfig\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,36:1\n256#2,3:37\n33#2,4:40\n259#2,2:44\n38#2:46\n261#2:47\n148#3:48\n*S KotlinDebug\n*F\n+ 1 AndroidScrollable.android.kt\nandroidx/compose/foundation/gestures/AndroidConfig\n*L\n33#1:37,3\n33#1:40,4\n33#1:44,2\n33#1:46\n33#1:47\n33#1:48\n*E\n"})
public final class hr implements x8e {

    @dza
    public static final hr a = new hr();

    private hr() {
    }

    @Override // defpackage.x8e
    /* JADX INFO: renamed from: calculateMouseWheelScroll-8xgXZGE, reason: not valid java name */
    public long mo2220calculateMouseWheelScroll8xgXZGE(@dza cz3 cz3Var, @dza akc akcVar, long j) {
        List<okc> changes = akcVar.getChanges();
        kib kibVarM2888boximpl = kib.m2888boximpl(kib.b.m2915getZeroF1C5BW0());
        int size = changes.size();
        for (int i = 0; i < size; i++) {
            kibVarM2888boximpl = kib.m2888boximpl(kib.m2904plusMKHz9U(kibVarM2888boximpl.m2909unboximpl(), changes.get(i).m3608getScrollDeltaF1C5BW0()));
        }
        return kib.m2906timestuRUvjQ(kibVarM2888boximpl.m2909unboximpl(), -cz3Var.mo648toPx0680j_4(yf4.m5426constructorimpl(64)));
    }
}
