package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@g17
@mp4
public final class bhd {
    private bhd() {
    }

    public static <K, V> ygd<K, V> asynchronous(final ygd<K, V> listener, final Executor executor) {
        bqc.checkNotNull(listener);
        bqc.checkNotNull(executor);
        return new ygd() { // from class: ahd
            @Override // defpackage.ygd
            public final void onRemoval(chd chdVar) {
                bhd.lambda$asynchronous$1(executor, listener, chdVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$asynchronous$1(Executor executor, final ygd ygdVar, final chd chdVar) {
        executor.execute(new Runnable() { // from class: zgd
            @Override // java.lang.Runnable
            public final void run() {
                ygdVar.onRemoval(chdVar);
            }
        });
    }
}
