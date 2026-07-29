package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public interface mf3 {

    public interface a {
        void onDataFetcherFailed(md8 md8Var, Exception exc, lf3<?> lf3Var, ig3 ig3Var);

        void onDataFetcherReady(md8 md8Var, @l1b Object obj, lf3<?> lf3Var, ig3 ig3Var, md8 md8Var2);

        void reschedule();
    }

    void cancel();

    boolean startNext();
}
