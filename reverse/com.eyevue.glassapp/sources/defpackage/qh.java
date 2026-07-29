package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface qh {

    @f4h
    public interface a {
        default void onAdClicked() {
        }

        default void onAdLoadError(vh.a aVar, qg3 qg3Var) {
        }

        default void onAdPlaybackState(mf mfVar) {
        }

        default void onAdTapped() {
        }
    }

    public interface b {
        @l1b
        qh getAdsLoader(h1a.b bVar);
    }

    @f4h
    default boolean handleContentTimelineChanged(vh vhVar, gcg gcgVar) {
        return false;
    }

    @f4h
    void handlePrepareComplete(vh vhVar, int i, int i2);

    @f4h
    void handlePrepareError(vh vhVar, int i, int i2, IOException iOException);

    void release();

    void setPlayer(@l1b yhc yhcVar);

    @f4h
    void setSupportedContentTypes(int... iArr);

    @f4h
    void start(vh vhVar, qg3 qg3Var, Object obj, eh ehVar, a aVar);

    @f4h
    void stop(vh vhVar, a aVar);
}
