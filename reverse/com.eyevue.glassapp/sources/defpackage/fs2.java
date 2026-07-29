package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class fs2 implements ld5<es2> {
    public final c0d<String> a;
    public final c0d<k74> b;
    public final c0d<ExecutorService> c;
    public final c0d<e6e> d;

    public fs2(c0d<String> c0dVar, c0d<k74> c0dVar2, c0d<ExecutorService> c0dVar3, c0d<e6e> c0dVar4) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
    }

    public static fs2 create(c0d<String> c0dVar, c0d<k74> c0dVar2, c0d<ExecutorService> c0dVar3, c0d<e6e> c0dVar4) {
        return new fs2(c0dVar, c0dVar2, c0dVar3, c0dVar4);
    }

    public static es2 newInstance(String str, k74 k74Var, ExecutorService executorService, e6e e6eVar) {
        return new es2(str, k74Var, executorService, e6eVar);
    }

    @Override // defpackage.c0d
    public es2 get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
