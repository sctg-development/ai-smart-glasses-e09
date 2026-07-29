package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface ws2 {

    public enum a {
        UNREACHABLE,
        REACHABLE
    }

    void addCallback(ru2<a> ru2Var);

    void shutdown();
}
