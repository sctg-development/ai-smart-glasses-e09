package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface lhc {

    public interface a {
        void onAdPlaybackStarted(zn.b bVar, String str, String str2);

        void onSessionActive(zn.b bVar, String str);

        void onSessionCreated(zn.b bVar, String str);

        void onSessionFinished(zn.b bVar, String str, boolean z);
    }

    boolean belongsToSession(zn.b bVar, String str);

    void finishAllSessions(zn.b bVar);

    @l1b
    String getActiveSessionId();

    String getSessionForMediaPeriodId(gcg gcgVar, q8a.b bVar);

    void setListener(a aVar);

    void updateSessions(zn.b bVar);

    void updateSessionsWithDiscontinuity(zn.b bVar, int i);

    void updateSessionsWithTimelineChange(zn.b bVar);
}
