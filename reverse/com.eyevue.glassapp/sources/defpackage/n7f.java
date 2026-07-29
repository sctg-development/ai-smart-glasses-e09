package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n7f {
    @dza
    public static final <T> h7f<T> neverEqualPolicy() {
        pva pvaVar = pva.a;
        t08.checkNotNull(pvaVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.neverEqualPolicy>");
        return pvaVar;
    }

    @dza
    public static final <T> h7f<T> referentialEqualityPolicy() {
        qdd qddVar = qdd.a;
        t08.checkNotNull(qddVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.referentialEqualityPolicy>");
        return qddVar;
    }

    @dza
    public static final <T> h7f<T> structuralEqualityPolicy() {
        hnf hnfVar = hnf.a;
        t08.checkNotNull(hnfVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        return hnfVar;
    }
}
