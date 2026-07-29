package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public final class d27 {

    @p9f({"SMAP\nHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handler.kt\nandroidx/core/os/HandlerKt$postAtTime$runnable$1\n*L\n1#1,69:1\n*E\n"})
    public static final class a implements Runnable {
        public final /* synthetic */ dm6<u1h> a;

        public a(dm6<u1h> dm6Var) {
            this.a = dm6Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @p9f({"SMAP\nHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handler.kt\nandroidx/core/os/HandlerKt$postDelayed$runnable$1\n*L\n1#1,69:1\n*E\n"})
    public static final class b implements Runnable {
        public final /* synthetic */ dm6<u1h> a;

        public b(dm6<u1h> dm6Var) {
            this.a = dm6Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @dza
    public static final Runnable postAtTime(@dza Handler handler, long j, @k1b Object obj, @dza dm6<u1h> dm6Var) {
        a aVar = new a(dm6Var);
        handler.postAtTime(aVar, obj, j);
        return aVar;
    }

    public static /* synthetic */ Runnable postAtTime$default(Handler handler, long j, Object obj, dm6 dm6Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        a aVar = new a(dm6Var);
        handler.postAtTime(aVar, obj, j);
        return aVar;
    }

    @dza
    public static final Runnable postDelayed(@dza Handler handler, long j, @k1b Object obj, @dza dm6<u1h> dm6Var) {
        b bVar = new b(dm6Var);
        if (obj == null) {
            handler.postDelayed(bVar, j);
        } else {
            w17.postDelayed(handler, bVar, obj, j);
        }
        return bVar;
    }

    public static /* synthetic */ Runnable postDelayed$default(Handler handler, long j, Object obj, dm6 dm6Var, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        b bVar = new b(dm6Var);
        if (obj == null) {
            handler.postDelayed(bVar, j);
        } else {
            w17.postDelayed(handler, bVar, obj, j);
        }
        return bVar;
    }
}
