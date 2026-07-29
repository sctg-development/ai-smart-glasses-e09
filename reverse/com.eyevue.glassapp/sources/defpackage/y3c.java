package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public interface y3c extends Executor {
    boolean isPaused();

    void pause();

    void resume();
}
