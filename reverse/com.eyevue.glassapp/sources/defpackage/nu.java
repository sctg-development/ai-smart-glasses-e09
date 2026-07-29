package defpackage;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPrefetchScheduler.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1208#2:220\n1187#2,2:221\n523#3:223\n1#4:224\n*S KotlinDebug\n*F\n+ 1 PrefetchScheduler.android.kt\nandroidx/compose/foundation/lazy/layout/AndroidPrefetchScheduler\n*L\n103#1:220\n103#1:221,2\n133#1:223\n*E\n"})
@ddf(parameters = 0)
@u55
public final class nu implements yrc, cgd, Runnable, Choreographer.FrameCallback {
    public static long F;

    @dza
    public final View a;
    public boolean c;
    public boolean e;
    public long f;

    @dza
    public static final a m = new a(null);
    public static final int C = 8;

    @dza
    public final pqa<wrc> b = new pqa<>(new wrc[16], 0);
    public final Choreographer d = Choreographer.getInstance();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:10:0x0021  */
        public final void calculateFrameIntervalIfNeeded(View view) {
            float refreshRate;
            if (nu.F == 0) {
                Display display = view.getDisplay();
                if (view.isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                nu.F = (long) (1000000000 / refreshRate);
            }
        }

        private a() {
        }
    }

    @ddf(parameters = 1)
    public static final class b implements xrc {
        public static final int b = 0;
        public final long a;

        public b(long j) {
            this.a = j;
        }

        @Override // defpackage.xrc
        public long availableTimeNanos() {
            return Math.max(0L, this.a - System.nanoTime());
        }
    }

    public nu(@dza View view) {
        this.a = view;
        m.calculateFrameIntervalIfNeeded(view);
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        if (this.e) {
            this.f = j;
            this.a.post(this);
        }
    }

    @Override // defpackage.cgd
    public void onAbandoned() {
    }

    @Override // defpackage.cgd
    public void onForgotten() {
        this.e = false;
        this.a.removeCallbacks(this);
        this.d.removeFrameCallback(this);
    }

    @Override // defpackage.cgd
    public void onRemembered() {
        this.e = true;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.isEmpty() || !this.c || !this.e || this.a.getWindowVisibility() != 0) {
            this.c = false;
            return;
        }
        b bVar = new b(this.f + F);
        boolean z = false;
        while (this.b.isNotEmpty() && !z) {
            if (bVar.availableTimeNanos() <= 0 || this.b.getContent()[0].execute(bVar)) {
                z = true;
            } else {
                this.b.removeAt(0);
            }
        }
        if (z) {
            this.d.postFrameCallback(this);
        } else {
            this.c = false;
        }
    }

    @Override // defpackage.yrc
    public void schedulePrefetch(@dza wrc wrcVar) {
        this.b.add(wrcVar);
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.post(this);
    }
}
