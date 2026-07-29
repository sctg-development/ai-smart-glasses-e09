package defpackage;

import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class vc1<T> {

    @fpd({fpd.a.LIBRARY})
    @k1b
    public final Executor a;

    @dza
    public final Executor b;

    @dza
    public final DiffUtil.ItemCallback<T> c;

    public static final class a<T> {
        public static Executor e;
        public Executor a;
        public Executor b;
        public final DiffUtil.ItemCallback<T> c;
        public static final C0735a f = new C0735a(null);
        public static final Object d = new Object();

        /* JADX INFO: renamed from: vc1$a$a, reason: collision with other inner class name */
        public static final class C0735a {
            private C0735a() {
            }

            public /* synthetic */ C0735a(oo3 oo3Var) {
                this();
            }
        }

        public a(@dza DiffUtil.ItemCallback<T> itemCallback) {
            t08.checkParameterIsNotNull(itemCallback, "mDiffCallback");
            this.c = itemCallback;
        }

        @dza
        public final vc1<T> build() {
            if (this.b == null) {
                synchronized (d) {
                    try {
                        if (e == null) {
                            e = Executors.newFixedThreadPool(2);
                        }
                        u1h u1hVar = u1h.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.b = e;
            }
            Executor executor = this.a;
            Executor executor2 = this.b;
            if (executor2 == null) {
                t08.throwNpe();
            }
            return new vc1<>(executor, executor2, this.c);
        }

        @dza
        public final a<T> setBackgroundThreadExecutor(@k1b Executor executor) {
            this.b = executor;
            return this;
        }

        @dza
        public final a<T> setMainThreadExecutor(@k1b Executor executor) {
            this.a = executor;
            return this;
        }
    }

    public vc1(@k1b Executor executor, @dza Executor executor2, @dza DiffUtil.ItemCallback<T> itemCallback) {
        t08.checkParameterIsNotNull(executor2, "backgroundThreadExecutor");
        t08.checkParameterIsNotNull(itemCallback, "diffCallback");
        this.a = executor;
        this.b = executor2;
        this.c = itemCallback;
    }

    @dza
    public final Executor getBackgroundThreadExecutor() {
        return this.b;
    }

    @dza
    public final DiffUtil.ItemCallback<T> getDiffCallback() {
        return this.c;
    }

    @k1b
    public final Executor getMainThreadExecutor() {
        return this.a;
    }
}
