package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface sxf {
    void addMatchingKeys(cm7<fb4> cm7Var, int i);

    void addTargetData(wxf wxfVar);

    boolean containsKey(fb4 fb4Var);

    void forEachTarget(ru2<wxf> ru2Var);

    long getHighestListenSequenceNumber();

    int getHighestTargetId();

    v7f getLastRemoteSnapshotVersion();

    cm7<fb4> getMatchingKeysForTargetId(int i);

    long getTargetCount();

    @l1b
    wxf getTargetData(lxf lxfVar);

    void removeMatchingKeys(cm7<fb4> cm7Var, int i);

    void removeMatchingKeysForTargetId(int i);

    void removeTargetData(wxf wxfVar);

    void setLastRemoteSnapshotVersion(v7f v7fVar);

    void updateTargetData(wxf wxfVar);
}
