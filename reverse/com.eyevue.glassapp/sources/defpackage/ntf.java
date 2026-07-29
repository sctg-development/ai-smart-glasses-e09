package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class ntf implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(@kya Runnable command) {
        command.run();
    }
}
