package defpackage;

import android.graphics.Canvas;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLayerManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayerManager.android.kt\nandroidx/compose/ui/graphics/layer/LayerManager\n+ 2 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AndroidCanvas.android.kt\nandroidx/compose/ui/graphics/CanvasHolder\n+ 5 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 6 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 7 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,168:1\n1580#2:169\n1#3:170\n47#4,3:171\n50#4,2:201\n267#5,4:174\n237#5,7:178\n248#5,3:186\n251#5,2:190\n272#5,2:192\n254#5,6:194\n274#5:200\n1810#6:185\n1672#6:189\n305#7,6:203\n*S KotlinDebug\n*F\n+ 1 LayerManager.android.kt\nandroidx/compose/ui/graphics/layer/LayerManager\n*L\n82#1:169\n123#1:171,3\n123#1:201,2\n126#1:174,4\n126#1:178,7\n126#1:186,3\n126#1:190,2\n126#1:192,2\n126#1:194,6\n126#1:200\n126#1:185\n126#1:189\n132#1:203,6\n*E\n"})
public final class bi8 {

    @dza
    public static final a g = new a(null);
    public static final boolean h;

    @dza
    public final wp1 a;

    @k1b
    public ImageReader c;

    @k1b
    public ppa<gx6> e;
    public boolean f;

    @dza
    public final eqa<gx6> b = p5e.mutableScatterSetOf();

    @dza
    public final Handler d = w17.createAsync(Looper.getMainLooper(), new Handler.Callback() { // from class: ai8
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return bi8.handler$lambda$0(this.a, message);
        }
    });

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final boolean isRobolectric() {
            return bi8.h;
        }

        private a() {
        }
    }

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        h = t08.areEqual(lowerCase, "robolectric");
    }

    public bi8(@dza wp1 wp1Var) {
        this.a = wp1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handler$lambda$0(bi8 bi8Var, Message message) {
        bi8Var.persistLayers(bi8Var.b);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0092 A[LOOP:0: B:12:0x0056->B:22:0x0092, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096 A[EDGE_INSN: B:34:0x0096->B:23:0x0096 BREAK  A[LOOP:0: B:12:0x0056->B:22:0x0092], SYNTHETIC] */
    private final void persistLayers(o5e<gx6> o5eVar) {
        if (!o5eVar.isNotEmpty() || h) {
            return;
        }
        ImageReader imageReaderNewInstance = this.c;
        if (imageReaderNewInstance == null) {
            imageReaderNewInstance = ImageReader.newInstance(1, 1, 1, 3);
            imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: zh8
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    bi8.persistLayers$lambda$3$lambda$2(imageReader);
                }
            }, this.d);
            this.c = imageReaderNewInstance;
        }
        Surface surface = imageReaderNewInstance.getSurface();
        Canvas canvasLockHardwareCanvas = i49.a.lockHardwareCanvas(surface);
        this.f = true;
        wp1 wp1Var = this.a;
        Canvas internalCanvas = wp1Var.getAndroidCanvas().getInternalCanvas();
        wp1Var.getAndroidCanvas().setInternalCanvas(canvasLockHardwareCanvas);
        aq androidCanvas = wp1Var.getAndroidCanvas();
        canvasLockHardwareCanvas.save();
        int i = 0;
        canvasLockHardwareCanvas.clipRect(0, 0, 1, 1);
        Object[] objArr = o5eVar.b;
        long[] jArr = o5eVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = i; i4 < i3; i4++) {
                        if ((j & 255) < 128) {
                            ((gx6) objArr[(i2 << 3) + i4]).drawForPersistence$ui_graphics_release(androidCanvas);
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                    i = 0;
                } else if (i2 != length) {
                    break;
                    break;
                } else {
                    i2++;
                    i = 0;
                }
            }
        }
        canvasLockHardwareCanvas.restore();
        wp1Var.getAndroidCanvas().setInternalCanvas(internalCanvas);
        this.f = false;
        ppa<gx6> ppaVar = this.e;
        if (ppaVar != null && ppaVar.isNotEmpty()) {
            Object[] objArr2 = ppaVar.a;
            int i5 = ppaVar.b;
            for (int i6 = 0; i6 < i5; i6++) {
                release((gx6) objArr2[i6]);
            }
            ppaVar.clear();
        }
        surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void persistLayers$lambda$3$lambda$2(ImageReader imageReader) {
        Image imageAcquireLatestImage;
        if (imageReader == null || (imageAcquireLatestImage = imageReader.acquireLatestImage()) == null) {
            return;
        }
        imageAcquireLatestImage.close();
    }

    public final void destroy() {
        ImageReader imageReader = this.c;
        if (imageReader != null) {
            imageReader.close();
        }
        this.c = null;
    }

    @dza
    public final wp1 getCanvasHolder() {
        return this.a;
    }

    public final boolean hasImageReader() {
        return this.c != null;
    }

    public final void persist(@dza gx6 gx6Var) {
        this.b.add(gx6Var);
        if (this.d.hasMessages(0)) {
            return;
        }
        this.d.sendMessageAtFrontOfQueue(Message.obtain());
    }

    public final void release(@dza gx6 gx6Var) {
        if (!this.f) {
            if (this.b.remove(gx6Var)) {
                gx6Var.discardDisplayList$ui_graphics_release();
            }
        } else {
            ppa<gx6> ppaVar = this.e;
            if (ppaVar == null) {
                ppaVar = new ppa<>(0, 1, null);
                this.e = ppaVar;
            }
            ppaVar.add(gx6Var);
        }
    }

    public final void updateLayerPersistence() {
        destroy();
        persistLayers(this.b);
    }
}
