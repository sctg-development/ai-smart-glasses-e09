package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface cee {

    @dza
    public static final a a = a.a;
    public static final long b = 0;

    public static final class a {
        public static final /* synthetic */ a a = new a();
        public static final long b = 0;

        private a() {
        }
    }

    @dza
    f89<fde> getSubselections();

    long nextSelectableId();

    void notifyPositionChange(long j);

    void notifySelectableChange(long j);

    /* JADX INFO: renamed from: notifySelectionUpdate-njBpvok, reason: not valid java name */
    boolean mo1021notifySelectionUpdatenjBpvok(@dza ri8 ri8Var, long j, long j2, boolean z, @dza lde ldeVar, boolean z2);

    void notifySelectionUpdateEnd();

    void notifySelectionUpdateSelectAll(long j, boolean z);

    /* JADX INFO: renamed from: notifySelectionUpdateStart-ubNVwUQ, reason: not valid java name */
    void mo1022notifySelectionUpdateStartubNVwUQ(@dza ri8 ri8Var, long j, @dza lde ldeVar, boolean z);

    @dza
    bde subscribe(@dza bde bdeVar);

    void unsubscribe(@dza bde bdeVar);
}
