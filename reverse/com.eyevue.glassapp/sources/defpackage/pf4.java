package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface pf4 extends pb1 {
    @l1b
    kb1 getAfterCompleted(int i);

    boolean markFileClear(int i);

    boolean markFileDirty(int i);

    void onSyncToFilesystemSuccess(@kya kb1 kb1Var, int i, long j) throws IOException;

    void onTaskEnd(int i, @kya pt4 pt4Var, @l1b Exception exc);

    void onTaskStart(int i);
}
