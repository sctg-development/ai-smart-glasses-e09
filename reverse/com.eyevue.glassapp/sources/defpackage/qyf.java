package defpackage;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public abstract class qyf {
    public abstract void executeOnDiskIO(@kya Runnable runnable);

    public void executeOnMainThread(@kya Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
        } else {
            postToMainThread(runnable);
        }
    }

    public abstract boolean isMainThread();

    public abstract void postToMainThread(@kya Runnable runnable);
}
