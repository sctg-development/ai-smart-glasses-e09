package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
public final class e9i extends b9i {
    public final /* synthetic */ b9i C;
    public final /* synthetic */ z1i F;
    public final /* synthetic */ TaskCompletionSource m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9i(z1i z1iVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, b9i b9iVar) {
        super(taskCompletionSource);
        this.F = z1iVar;
        this.m = taskCompletionSource2;
        this.C = b9iVar;
    }

    @Override // defpackage.b9i
    public final void b() {
        synchronized (this.F.f) {
            try {
                z1i.o(this.F, this.m);
                if (this.F.l.getAndIncrement() > 0) {
                    this.F.b.d("Already connected to the service.", new Object[0]);
                }
                z1i.q(this.F, this.C);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
