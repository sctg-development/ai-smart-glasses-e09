package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public interface jld {
    void begin();

    void clear();

    boolean isAnyResourceSet();

    boolean isCleared();

    boolean isComplete();

    boolean isEquivalentTo(jld jldVar);

    boolean isRunning();

    void pause();
}
