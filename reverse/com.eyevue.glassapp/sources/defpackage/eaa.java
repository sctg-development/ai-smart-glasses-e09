package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public interface eaa {

    public interface a {
        void onResourceRemoved(@kya jnd<?> jndVar);
    }

    void clearMemory();

    long getCurrentSize();

    long getMaxSize();

    @l1b
    jnd<?> put(@kya md8 md8Var, @l1b jnd<?> jndVar);

    @l1b
    jnd<?> remove(@kya md8 md8Var);

    void setResourceRemovedListener(@kya a aVar);

    void setSizeMultiplier(float f);

    void trimMemory(int i);
}
