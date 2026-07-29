package defpackage;

import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@smd(31)
public final class em2 implements ScrollCaptureCallback {
    public static final int g = 8;

    @dza
    public final see a;

    @dza
    public final ru7 b;

    @dza
    public final a c;

    @dza
    public final r13 d;

    @dza
    public final ufd e;
    public int f;

    public interface a {
        void onSessionEnded();

        void onSessionStarted();
    }

    @si3(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ Runnable c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Runnable runnable, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = runnable;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return em2.this.new b(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ufd ufdVar = em2.this.e;
                this.a = 1;
                if (ufdVar.scrollTo(0.0f, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            em2.this.c.onSessionEnded();
            this.c.run();
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", f = "ComposeScrollCaptureCallback.android.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ ScrollCaptureSession c;
        public final /* synthetic */ Rect d;
        public final /* synthetic */ Consumer<Rect> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ScrollCaptureSession scrollCaptureSession, Rect rect, Consumer<Rect> consumer, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = scrollCaptureSession;
            this.d = rect;
            this.e = consumer;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return em2.this.new c(this.c, this.d, this.e, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                em2 em2Var = em2.this;
                ScrollCaptureSession scrollCaptureSession = this.c;
                ru7 composeIntRect = scd.toComposeIntRect(this.d);
                this.a = 1;
                obj = em2Var.onScrollCaptureImageRequest(scrollCaptureSession, composeIntRect, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            this.e.accept(scd.toAndroidRect((ru7) obj));
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback", f = "ComposeScrollCaptureCallback.android.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {129, 132}, m = "onScrollCaptureImageRequest", n = {"this", hoe.b, "captureArea", "targetMin", "targetMax", "this", hoe.b, "captureArea", "targetMin", "targetMax"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
    public static final class d extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public int d;
        public int e;
        public /* synthetic */ Object f;

        public d(uy2<? super d> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.f = obj;
            this.C |= Integer.MIN_VALUE;
            return em2.this.onScrollCaptureImageRequest(null, null, this);
        }
    }

    public static final class e extends ah8 implements gm6<Long, u1h> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
        }
    }

    @p9f({"SMAP\nComposeScrollCaptureCallback.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,319:1\n81#2,9:320\n*S KotlinDebug\n*F\n+ 1 ComposeScrollCaptureCallback.android.kt\nandroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$scrollTracker$1\n*L\n74#1:320,9\n*E\n"})
    @si3(c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", f = "ComposeScrollCaptureCallback.android.kt", i = {0}, l = {85}, m = "invokeSuspend", n = {"reverseScrolling"}, s = {"Z$0"})
    public static final class f extends yrf implements wm6<Float, uy2<? super Float>, Object> {
        public boolean a;
        public int b;
        public /* synthetic */ float c;

        public f(uy2<? super f> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            f fVar = em2.this.new f(uy2Var);
            fVar.c = ((Number) obj).floatValue();
            return fVar;
        }

        @k1b
        public final Object invoke(float f, @k1b uy2<? super Float> uy2Var) {
            return ((f) create(Float.valueOf(f), uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            boolean z;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                float f = this.c;
                wm6<kib, uy2<? super kib>, Object> scrollCaptureScrollByAction = w8e.getScrollCaptureScrollByAction(em2.this.a);
                if (scrollCaptureScrollByAction == null) {
                    op7.throwIllegalStateExceptionForNullCheck("Required value was null.");
                    throw new bg8();
                }
                boolean reverseScrolling = ((p8e) em2.this.a.getUnmergedConfig$ui_release().get(yee.a.getVerticalScrollAxisRange())).getReverseScrolling();
                if (reverseScrolling) {
                    f = -f;
                }
                kib kibVarM2888boximpl = kib.m2888boximpl(oib.Offset(0.0f, f));
                this.a = reverseScrolling;
                this.b = 1;
                obj = scrollCaptureScrollByAction.invoke(kibVarM2888boximpl, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                z = reverseScrolling;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = this.a;
                opd.throwOnFailure(obj);
            }
            float fM2900getYimpl = kib.m2900getYimpl(((kib) obj).m2909unboximpl());
            if (z) {
                fM2900getYimpl = -fM2900getYimpl;
            }
            return fb1.boxFloat(fM2900getYimpl);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(Float f, uy2<? super Float> uy2Var) {
            return invoke(f.floatValue(), uy2Var);
        }
    }

    public em2(@dza see seeVar, @dza ru7 ru7Var, @dza r13 r13Var, @dza a aVar) {
        this.a = seeVar;
        this.b = ru7Var;
        this.c = aVar;
        this.d = s13.plus(r13Var, x64.a);
        this.e = new ufd(ru7Var.getHeight(), new f(null));
    }

    private final void drawDebugBackground(Canvas canvas) {
        canvas.drawColor(p92.m3839toArgb8_81llA(e92.a.m1608hslJlNiLsg$default(e92.b, j6d.a.nextFloat() * 360.0f, 0.75f, 0.5f, 1.0f, null, 16, null)));
    }

    private final void drawDebugOverlay(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setTextSize(48.0f);
        canvas.drawCircle(0.0f, 0.0f, 20.0f, paint);
        canvas.drawCircle(canvas.getWidth(), 0.0f, 20.0f, paint);
        canvas.drawCircle(canvas.getWidth(), canvas.getHeight(), 20.0f, paint);
        canvas.drawCircle(0.0f, canvas.getHeight(), 20.0f, paint);
        canvas.drawText(String.valueOf(this.f), canvas.getWidth() / 2.0f, canvas.getHeight() / 2.0f, paint);
        this.f++;
    }

    public void onScrollCaptureEnd(@dza Runnable runnable) {
        of1.launch$default(this.d, cya.b, null, new b(runnable, null), 2, null);
    }

    public void onScrollCaptureImageRequest(@dza ScrollCaptureSession scrollCaptureSession, @dza CancellationSignal cancellationSignal, @dza Rect rect, @dza Consumer<Rect> consumer) {
        gm2.launchWithCancellationSignal(this.d, cancellationSignal, new c(scrollCaptureSession, rect, consumer, null));
    }

    public void onScrollCaptureSearch(@dza CancellationSignal cancellationSignal, @dza Consumer<Rect> consumer) {
        consumer.accept(scd.toAndroidRect(this.b));
    }

    public void onScrollCaptureStart(@dza ScrollCaptureSession scrollCaptureSession, @dza CancellationSignal cancellationSignal, @dza Runnable runnable) {
        this.e.reset();
        this.f = 0;
        this.c.onSessionStarted();
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, ru7 ru7Var, uy2<? super ru7> uy2Var) {
        d dVar;
        int top;
        int bottom;
        em2 em2Var;
        ru7 ru7Var2;
        int i;
        em2 em2Var2;
        ScrollCaptureSession scrollCaptureSession2;
        int i2;
        int iMapOffsetToViewport;
        int iMapOffsetToViewport2;
        ru7 ru7VarCopy$default;
        nxa nxaVarFindCoordinatorToGetBounds$ui_release;
        Canvas canvasLockHardwareCanvas;
        if (uy2Var instanceof d) {
            dVar = (d) uy2Var;
            int i3 = dVar.C;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dVar.C = i3 - Integer.MIN_VALUE;
            } else {
                dVar = new d(uy2Var);
            }
        } else {
            dVar = new d(uy2Var);
        }
        Object obj = dVar.f;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i4 = dVar.C;
        if (i4 != 0) {
            if (i4 == 1) {
                int i5 = dVar.e;
                int i6 = dVar.d;
                ru7 ru7Var3 = (ru7) dVar.c;
                ScrollCaptureSession scrollCaptureSessionA = bm2.a(dVar.b);
                em2Var = (em2) dVar.a;
                opd.throwOnFailure(obj);
                top = i6;
                ru7Var = ru7Var3;
                bottom = i5;
                scrollCaptureSession = scrollCaptureSessionA;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = dVar.e;
                i = dVar.d;
                ru7Var2 = (ru7) dVar.c;
                ScrollCaptureSession scrollCaptureSessionA2 = bm2.a(dVar.b);
                em2Var2 = (em2) dVar.a;
                opd.throwOnFailure(obj);
                scrollCaptureSession2 = scrollCaptureSessionA2;
            }
            iMapOffsetToViewport = em2Var2.e.mapOffsetToViewport(i);
            iMapOffsetToViewport2 = em2Var2.e.mapOffsetToViewport(i2);
            ru7VarCopy$default = ru7.copy$default(ru7Var2, 0, iMapOffsetToViewport, 0, iMapOffsetToViewport2, 5, null);
            if (iMapOffsetToViewport == iMapOffsetToViewport2) {
                return ru7.e.getZero();
            }
            nxaVarFindCoordinatorToGetBounds$ui_release = em2Var2.a.findCoordinatorToGetBounds$ui_release();
            if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
                throw new IllegalStateException("Could not find coordinator for semantics node.");
            }
            canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
                cp1 cp1VarCanvas = bq.Canvas(canvasLockHardwareCanvas);
                cp1VarCanvas.translate(-ru7VarCopy$default.getLeft(), -ru7VarCopy$default.getTop());
                nxaVarFindCoordinatorToGetBounds$ui_release.draw(cp1VarCanvas, null);
                return ru7VarCopy$default.translate(0, fq9.roundToInt(em2Var2.e.getScrollAmount()));
            } finally {
                scrollCaptureSession2.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
            }
        }
        opd.throwOnFailure(obj);
        top = ru7Var.getTop();
        bottom = ru7Var.getBottom();
        ufd ufdVar = this.e;
        dVar.a = this;
        dVar.b = scrollCaptureSession;
        dVar.c = ru7Var;
        dVar.d = top;
        dVar.e = bottom;
        dVar.C = 1;
        if (ufdVar.scrollRangeIntoView(top, bottom, dVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        em2Var = this;
        e eVar = e.a;
        dVar.a = em2Var;
        dVar.b = scrollCaptureSession;
        dVar.c = ru7Var;
        dVar.d = top;
        dVar.e = bottom;
        dVar.C = 2;
        if (gia.withFrameNanos(eVar, dVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        ru7Var2 = ru7Var;
        i = top;
        em2Var2 = em2Var;
        scrollCaptureSession2 = scrollCaptureSession;
        i2 = bottom;
        iMapOffsetToViewport = em2Var2.e.mapOffsetToViewport(i);
        iMapOffsetToViewport2 = em2Var2.e.mapOffsetToViewport(i2);
        ru7VarCopy$default = ru7.copy$default(ru7Var2, 0, iMapOffsetToViewport, 0, iMapOffsetToViewport2, 5, null);
        if (iMapOffsetToViewport == iMapOffsetToViewport2) {
            return ru7.e.getZero();
        }
        nxaVarFindCoordinatorToGetBounds$ui_release = em2Var2.a.findCoordinatorToGetBounds$ui_release();
        if (nxaVarFindCoordinatorToGetBounds$ui_release != null) {
            throw new IllegalStateException("Could not find coordinator for semantics node.");
        }
        canvasLockHardwareCanvas = scrollCaptureSession2.getSurface().lockHardwareCanvas();
        canvasLockHardwareCanvas.drawColor(0, BlendMode.CLEAR);
        cp1 cp1VarCanvas2 = bq.Canvas(canvasLockHardwareCanvas);
        cp1VarCanvas2.translate(-ru7VarCopy$default.getLeft(), -ru7VarCopy$default.getTop());
        nxaVarFindCoordinatorToGetBounds$ui_release.draw(cp1VarCanvas2, null);
        return ru7VarCopy$default.translate(0, fq9.roundToInt(em2Var2.e.getScrollAmount()));
    }
}
