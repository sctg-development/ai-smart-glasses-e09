package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public interface qld {

    public enum a {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        public final boolean a;

        a(boolean z) {
            this.a = z;
        }

        public boolean a() {
            return this.a;
        }
    }

    boolean canNotifyCleared(jld jldVar);

    boolean canNotifyStatusChanged(jld jldVar);

    boolean canSetImage(jld jldVar);

    qld getRoot();

    boolean isAnyResourceSet();

    void onRequestFailed(jld jldVar);

    void onRequestSuccess(jld jldVar);
}
