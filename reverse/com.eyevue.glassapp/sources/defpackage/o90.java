package defpackage;

import com.google.firebase.firestore.f;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class o90<T> implements vx4<T> {
    public final Executor a;
    public final vx4<T> b;
    public volatile boolean c = false;

    public o90(Executor executor, vx4<T> vx4Var) {
        this.a = executor;
        this.b = vx4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onEvent$0(Object obj, f fVar) {
        if (this.c) {
            return;
        }
        this.b.onEvent(obj, fVar);
    }

    public void mute() {
        this.c = true;
    }

    @Override // defpackage.vx4
    public void onEvent(@l1b final T t, @l1b final f fVar) {
        this.a.execute(new Runnable() { // from class: n90
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onEvent$0(t, fVar);
            }
        });
    }
}
