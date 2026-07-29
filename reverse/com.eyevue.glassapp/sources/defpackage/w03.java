package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class w03 {

    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ um1.a<T> a;
        public final /* synthetic */ bw3<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(um1.a<T> aVar, bw3<? extends T> bw3Var) {
            super(1);
            this.a = aVar;
            this.b = bw3Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            if (th == null) {
                this.a.set((T) this.b.getCompleted());
            } else if (th instanceof CancellationException) {
                this.a.setCancelled();
            } else {
                this.a.setException(th);
            }
        }
    }

    @dza
    public static final <T> lx8<T> asListenableFuture(@dza final bw3<? extends T> bw3Var, @k1b final Object obj) {
        t08.checkNotNullParameter(bw3Var, "<this>");
        lx8<T> future = um1.getFuture(new um1.c() { // from class: v03
            @Override // um1.c
            public final Object attachCompleter(um1.a aVar) {
                return w03.asListenableFuture$lambda$0(bw3Var, obj, aVar);
            }
        });
        t08.checkNotNullExpressionValue(future, "getFuture { completer ->…      }\n        tag\n    }");
        return future;
    }

    public static /* synthetic */ lx8 asListenableFuture$default(bw3 bw3Var, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return asListenableFuture(bw3Var, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object asListenableFuture$lambda$0(bw3 bw3Var, Object obj, um1.a aVar) {
        t08.checkNotNullParameter(bw3Var, "$this_asListenableFuture");
        t08.checkNotNullParameter(aVar, "completer");
        bw3Var.invokeOnCompletion(new a(aVar, bw3Var));
        return obj;
    }
}
