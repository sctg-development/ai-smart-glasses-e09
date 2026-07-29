package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class sie<T> extends vfd<T> {
    public final vfd<T> a;
    public boolean b;
    public b40<T> c;

    public sie(vfd<T> vfdVar) {
        this.a = vfdVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private void emitLoop() {
        b40<T> b40Var;
        while (true) {
            synchronized (this) {
                try {
                    b40Var = this.c;
                    if (b40Var == null) {
                        this.b = false;
                        return;
                    }
                    this.c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            b40Var.a((vfd<? super T>) this.a);
        }
    }

    @Override // defpackage.vfd, defpackage.tu2
    public void accept(@iya T t) {
        synchronized (this) {
            try {
                if (!this.b) {
                    this.b = true;
                    this.a.accept(t);
                    emitLoop();
                } else {
                    b40<T> b40Var = this.c;
                    if (b40Var == null) {
                        b40Var = new b40<>(4);
                        this.c = b40Var;
                    }
                    b40Var.b(t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.vfd
    public boolean hasObservers() {
        return this.a.hasObservers();
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> wgbVar) {
        this.a.subscribe(wgbVar);
    }
}
