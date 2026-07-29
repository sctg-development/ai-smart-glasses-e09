package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nThread.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Thread.kt\nkotlin/concurrent/ThreadsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
@fb8(name = "ThreadsKt")
public final class o9g {

    public static final class a extends Thread {
        public final /* synthetic */ dm6<u1h> a;

        public a(dm6<u1h> dm6Var) {
            this.a = dm6Var;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.a.invoke();
        }
    }

    @bq7
    private static final <T> T getOrSet(ThreadLocal<T> threadLocal, dm6<? extends T> dm6Var) {
        t08.checkNotNullParameter(threadLocal, "<this>");
        t08.checkNotNullParameter(dm6Var, "default");
        T t = threadLocal.get();
        if (t != null) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        threadLocal.set(tInvoke);
        return tInvoke;
    }

    @dza
    public static final Thread thread(boolean z, boolean z2, @k1b ClassLoader classLoader, @k1b String str, int i, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "block");
        a aVar = new a(dm6Var);
        if (z2) {
            aVar.setDaemon(true);
        }
        if (i > 0) {
            aVar.setPriority(i);
        }
        if (str != null) {
            aVar.setName(str);
        }
        if (classLoader != null) {
            aVar.setContextClassLoader(classLoader);
        }
        if (z) {
            aVar.start();
        }
        return aVar;
    }

    public static /* synthetic */ Thread thread$default(boolean z, boolean z2, ClassLoader classLoader, String str, int i, dm6 dm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        boolean z4 = z2;
        ClassLoader classLoader2 = (i2 & 4) != 0 ? null : classLoader;
        String str2 = (i2 & 8) != 0 ? null : str;
        if ((i2 & 16) != 0) {
            i = -1;
        }
        return thread(z3, z4, classLoader2, str2, i, dm6Var);
    }
}
