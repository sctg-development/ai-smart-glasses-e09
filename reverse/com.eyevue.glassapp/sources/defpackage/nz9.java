package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface nz9 {
    khc getPlaybackParameters();

    long getPositionUs();

    default boolean hasSkippedSilenceSinceLastCall() {
        return false;
    }

    void setPlaybackParameters(khc khcVar);
}
