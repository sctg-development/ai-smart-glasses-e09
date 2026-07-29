package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.media.Image;
import android.media.ImageReader;
import android.os.Looper;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayerSnapshot.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV22\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,230:1\n314#2,11:231\n*S KotlinDebug\n*F\n+ 1 LayerSnapshot.android.kt\nandroidx/compose/ui/graphics/layer/LayerSnapshotV22\n*L\n90#1:231,11\n*E\n"})
@smd(22)
public final class ii8 implements gi8 {

    @dza
    public static final ii8 a = new ii8();

    @si3(c = "androidx.compose.ui.graphics.layer.LayerSnapshotV22", f = "LayerSnapshot.android.kt", i = {0, 0, 0, 0}, l = {231}, m = "toBitmap", n = {"graphicsLayer", "looper", "reader", "$completion$iv"}, s = {"L$0", "L$1", "L$3", "L$4"})
    public static final class a extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public /* synthetic */ Object f;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.f = obj;
            this.C |= Integer.MIN_VALUE;
            return ii8.this.toBitmap(null, this);
        }
    }

    public static final class b implements ImageReader.OnImageAvailableListener {
        public final /* synthetic */ ko1<Image> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ko1<? super Image> ko1Var) {
            this.a = ko1Var;
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public final void onImageAvailable(ImageReader imageReader) {
            ko1<Image> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(imageReader.acquireLatestImage()));
        }
    }

    private ii8() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.gi8
    @k1b
    public Object toBitmap(@dza gx6 gx6Var, @dza uy2<? super Bitmap> uy2Var) throws Exception {
        a aVar;
        AutoCloseable autoCloseable;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.C = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object result = aVar.f;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.C;
        if (i2 == 0) {
            opd.throwOnFailure(result);
            long jM2098getSizeYbymL2g = gx6Var.m2098getSizeYbymL2g();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            ImageReader imageReaderNewInstance = ImageReader.newInstance(xu7.m5248getWidthimpl(jM2098getSizeYbymL2g), xu7.m5247getHeightimpl(jM2098getSizeYbymL2g), 1, 1);
            try {
                aVar.a = gx6Var;
                aVar.b = looperMyLooper;
                aVar.c = imageReaderNewInstance;
                aVar.d = imageReaderNewInstance;
                aVar.e = aVar;
                aVar.C = 1;
                mo1 mo1Var = new mo1(v08.intercepted(aVar), 1);
                mo1Var.initCancellability();
                imageReaderNewInstance.setOnImageAvailableListener(new b(mo1Var), w17.createAsync(looperMyLooper));
                Surface surface = imageReaderNewInstance.getSurface();
                Canvas canvasLockCanvas = trf.a.lockCanvas(surface);
                try {
                    canvasLockCanvas.drawColor(p92.m3839toArgb8_81llA(e92.b.m1610getBlack0d7_KjU()), PorterDuff.Mode.CLEAR);
                    gx6Var.draw$ui_graphics_release(bq.Canvas(canvasLockCanvas), null);
                    surface.unlockCanvasAndPost(canvasLockCanvas);
                    result = mo1Var.getResult();
                    if (result == w08.getCOROUTINE_SUSPENDED()) {
                        zi3.probeCoroutineSuspended(aVar);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    autoCloseable = imageReaderNewInstance;
                } catch (Throwable th) {
                    surface.unlockCanvasAndPost(canvasLockCanvas);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                autoCloseable = imageReaderNewInstance;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) aVar.c;
            try {
                opd.throwOnFailure(result);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    zg0.closeFinally(autoCloseable, th);
                    throw th4;
                }
            }
        }
        Bitmap bitmap = li8.toBitmap((Image) result);
        zg0.closeFinally(autoCloseable, null);
        return bitmap;
    }
}
