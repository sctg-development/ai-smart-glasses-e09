package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidUiDispatcher.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher\n+ 2 JvmActuals.jvm.kt\nandroidx/compose/ui/platform/JvmActuals_jvmKt\n*L\n1#1,191:1\n36#2:192\n36#2:193\n36#2:194\n36#2:195\n36#2:196\n36#2:197\n*S KotlinDebug\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher\n*L\n73#1:192\n89#1:193\n99#1:194\n115#1:195\n125#1:196\n137#1:197\n*E\n"})
public final class vv extends g13 {

    @dza
    public static final c N = new c(null);
    public static final int Q = 8;

    @dza
    public static final kk8<y03> X = mm8.lazy(a.a);

    @dza
    public static final ThreadLocal<y03> Y = new b();

    @dza
    public List<Choreographer.FrameCallback> C;
    public boolean F;
    public boolean H;

    @dza
    public final d L;

    @dza
    public final fia M;

    @dza
    public final Choreographer c;

    @dza
    public final Handler d;

    @dza
    public final Object e;

    @dza
    public final a60<Runnable> f;

    @dza
    public List<Choreographer.FrameCallback> m;

    public static final class a extends ah8 implements dm6<y03> {
        public static final a a = new a();

        /* JADX INFO: renamed from: vv$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2$dispatcher$1", f = "AndroidUiDispatcher.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0746a extends yrf implements wm6<r13, uy2<? super Choreographer>, Object> {
            public int a;

            public C0746a(uy2<? super C0746a> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0746a(uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super Choreographer> uy2Var) {
                return ((C0746a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return Choreographer.getInstance();
            }
        }

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final y03 invoke() {
            vv vvVar = new vv(wv.isMainThread() ? Choreographer.getInstance() : (Choreographer) mf1.runBlocking(g84.getMain(), new C0746a(null)), w17.createAsync(Looper.getMainLooper()), null);
            return vvVar.plus(vvVar.getFrameClock());
        }
    }

    @p9f({"SMAP\nAndroidUiDispatcher.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher$Companion$currentThread$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n1#2:192\n*E\n"})
    public static final class b extends ThreadLocal<y03> {
        @Override // java.lang.ThreadLocal
        @dza
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public y03 initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("no Looper on this thread");
            }
            vv vvVar = new vv(choreographer, w17.createAsync(looperMyLooper), null);
            return vvVar.plus(vvVar.getFrameClock());
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final y03 getCurrentThread() {
            if (wv.isMainThread()) {
                return getMain();
            }
            y03 y03Var = (y03) vv.Y.get();
            if (y03Var != null) {
                return y03Var;
            }
            throw new IllegalStateException("no AndroidUiDispatcher for this thread");
        }

        @dza
        public final y03 getMain() {
            return (y03) vv.X.getValue();
        }

        private c() {
        }
    }

    @p9f({"SMAP\nAndroidUiDispatcher.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1\n+ 2 JvmActuals.jvm.kt\nandroidx/compose/ui/platform/JvmActuals_jvmKt\n*L\n1#1,191:1\n36#2:192\n*S KotlinDebug\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1\n*L\n58#1:192\n*E\n"})
    public static final class d implements Choreographer.FrameCallback, Runnable {
        public d() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            vv.this.d.removeCallbacks(this);
            vv.this.performTrampolineDispatch();
            vv.this.performFrameDispatch(j);
        }

        @Override // java.lang.Runnable
        public void run() {
            vv.this.performTrampolineDispatch();
            Object obj = vv.this.e;
            vv vvVar = vv.this;
            synchronized (obj) {
                try {
                    if (vvVar.m.isEmpty()) {
                        vvVar.getChoreographer().removeFrameCallback(this);
                        vvVar.H = false;
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public /* synthetic */ vv(Choreographer choreographer, Handler handler, oo3 oo3Var) {
        this(choreographer, handler);
    }

    private final Runnable nextTask() {
        Runnable runnableRemoveFirstOrNull;
        synchronized (this.e) {
            runnableRemoveFirstOrNull = this.f.removeFirstOrNull();
        }
        return runnableRemoveFirstOrNull;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performFrameDispatch(long j) {
        synchronized (this.e) {
            if (this.H) {
                this.H = false;
                List<Choreographer.FrameCallback> list = this.m;
                this.m = this.C;
                this.C = list;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).doFrame(j);
                }
                list.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performTrampolineDispatch() {
        boolean z;
        do {
            Runnable runnableNextTask = nextTask();
            while (runnableNextTask != null) {
                runnableNextTask.run();
                runnableNextTask = nextTask();
            }
            synchronized (this.e) {
                if (this.f.isEmpty()) {
                    z = false;
                    this.F = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        synchronized (this.e) {
            try {
                this.f.addLast(runnable);
                if (!this.F) {
                    this.F = true;
                    this.d.post(this.L);
                    if (!this.H) {
                        this.H = true;
                        this.c.postFrameCallback(this.L);
                    }
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @dza
    public final Choreographer getChoreographer() {
        return this.c;
    }

    @dza
    public final fia getFrameClock() {
        return this.M;
    }

    public final void postFrameCallback$ui_release(@dza Choreographer.FrameCallback frameCallback) {
        synchronized (this.e) {
            try {
                this.m.add(frameCallback);
                if (!this.H) {
                    this.H = true;
                    this.c.postFrameCallback(this.L);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void removeFrameCallback$ui_release(@dza Choreographer.FrameCallback frameCallback) {
        synchronized (this.e) {
            this.m.remove(frameCallback);
        }
    }

    private vv(Choreographer choreographer, Handler handler) {
        this.c = choreographer;
        this.d = handler;
        this.e = new Object();
        this.f = new a60<>();
        this.m = new ArrayList();
        this.C = new ArrayList();
        this.L = new d();
        this.M = new xv(choreographer, this);
    }
}
