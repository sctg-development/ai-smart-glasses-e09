package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Environment;
import android.util.Log;
import androidx.media3.exoplayer.i;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nImageUpscaler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageUpscaler.kt\nwatchfun/image/ImageUpscaler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,353:1\n1549#2:354\n1620#2,3:355\n*S KotlinDebug\n*F\n+ 1 ImageUpscaler.kt\nwatchfun/image/ImageUpscaler\n*L\n185#1:354\n185#1:355,3\n*E\n"})
public final class hj7 {

    @dza
    public static final a g = new a(null);

    @dza
    public static final String h = "ImageUpscaler";

    @dza
    public static final String i = "real_esrgan_general_x4v3-real-esrgan-general-x4v3-w8a8.tflite";

    @dza
    public final Context a;

    @dza
    public final ytb b;

    @dza
    public final gj7 c;
    public boolean d;
    public boolean e;

    @k1b
    public String f;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public enum b {
        CPU,
        NNAPI,
        GPU,
        QNN,
        AUTO;

        public static final /* synthetic */ qv4 m = sv4.enumEntries(values());

        @dza
        public static qv4<b> getEntries() {
            return m;
        }
    }

    public static final class c {
        public final boolean a;

        @k1b
        public final Bitmap b;
        public final long c;

        @k1b
        public final String d;

        @k1b
        public final String e;

        public c(boolean z, @k1b Bitmap bitmap, long j, @k1b String str, @k1b String str2) {
            this.a = z;
            this.b = bitmap;
            this.c = j;
            this.d = str;
            this.e = str2;
        }

        public static /* synthetic */ c copy$default(c cVar, boolean z, Bitmap bitmap, long j, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = cVar.a;
            }
            if ((i & 2) != 0) {
                bitmap = cVar.b;
            }
            Bitmap bitmap2 = bitmap;
            if ((i & 4) != 0) {
                j = cVar.c;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                str = cVar.d;
            }
            String str3 = str;
            if ((i & 16) != 0) {
                str2 = cVar.e;
            }
            return cVar.copy(z, bitmap2, j2, str3, str2);
        }

        public final boolean component1() {
            return this.a;
        }

        @k1b
        public final Bitmap component2() {
            return this.b;
        }

        public final long component3() {
            return this.c;
        }

        @k1b
        public final String component4() {
            return this.d;
        }

        @k1b
        public final String component5() {
            return this.e;
        }

        @dza
        public final c copy(boolean z, @k1b Bitmap bitmap, long j, @k1b String str, @k1b String str2) {
            return new c(z, bitmap, j, str, str2);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.a == cVar.a && t08.areEqual(this.b, cVar.b) && this.c == cVar.c && t08.areEqual(this.d, cVar.d) && t08.areEqual(this.e, cVar.e);
        }

        @k1b
        public final String getErrorMessage() {
            return this.e;
        }

        public final long getInferenceTime() {
            return this.c;
        }

        @k1b
        public final Bitmap getOutputBitmap() {
            return this.b;
        }

        @k1b
        public final String getSavedPath() {
            return this.d;
        }

        public final boolean getSuccess() {
            return this.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v11 */
        public int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            Bitmap bitmap = this.b;
            int iHashCode = (((i + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Long.hashCode(this.c)) * 31;
            String str = this.d;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.e;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @dza
        public String toString() {
            return "UpscaleResult(success=" + this.a + ", outputBitmap=" + this.b + ", inferenceTime=" + this.c + ", savedPath=" + this.d + ", errorMessage=" + this.e + ')';
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[gj7.c.values().length];
            try {
                iArr[gj7.c.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[gj7.c.NNAPI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[gj7.c.GPU.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[gj7.c.QNN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[gj7.c.AUTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
            int[] iArr2 = new int[b.values().length];
            try {
                iArr2[b.CPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[b.NNAPI.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[b.GPU.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[b.QNN.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[b.AUTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            b = iArr2;
        }
    }

    @si3(c = "watchfun.image.ImageUpscaler$saveImageToDocuments$2", f = "ImageUpscaler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super String>, Object> {
        public int a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Bitmap c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, Bitmap bitmap, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.b = str;
            this.c = bitmap;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new e(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super String> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            try {
                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS);
                if (!externalStoragePublicDirectory.exists()) {
                    externalStoragePublicDirectory.mkdirs();
                }
                File file = new File(externalStoragePublicDirectory, this.b + "_result_" + System.currentTimeMillis() + pi5.c0);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    this.c.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    fileOutputStream.flush();
                    u1h u1hVar = u1h.a;
                    g32.closeFinally(fileOutputStream, null);
                    Log.i(hj7.h, "图像已保存: " + file.getAbsolutePath());
                    return file.getAbsolutePath();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        g32.closeFinally(fileOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                Log.e(hj7.h, "保存图像失败", e);
                return null;
            }
        }
    }

    @si3(c = "watchfun.image.ImageUpscaler", f = "ImageUpscaler.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {236}, m = "simulateSmoothProgress", n = {"progressCallback", "startProgress", "endProgress", "targetDurationMs", "currentProgress", "totalProgress", "startTime"}, s = {"L$0", "F$0", "F$1", "J$0", "F$2", "F$3", "J$1"})
    public static final class f extends xy2 {
        public /* synthetic */ Object C;
        public int H;
        public float a;
        public float b;
        public float c;
        public float d;
        public long e;
        public long f;
        public Object m;

        public f(uy2<? super f> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.C = obj;
            this.H |= Integer.MIN_VALUE;
            return hj7.this.simulateSmoothProgress(0.0f, 0.0f, 0L, null, this);
        }
    }

    @si3(c = "watchfun.image.ImageUpscaler$upscaleBitmapBlocking$1", f = "ImageUpscaler.kt", i = {}, l = {uq9.y1}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends yrf implements wm6<r13, uy2<? super c>, Object> {
        public final /* synthetic */ gm6<Float, u1h> C;
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ Bitmap c;
        public final /* synthetic */ hj7 d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ float f;
        public final /* synthetic */ boolean m;

        @si3(c = "watchfun.image.ImageUpscaler$upscaleBitmapBlocking$1$progressJob$1", f = "ImageUpscaler.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ hj7 b;
            public final /* synthetic */ gm6<Float, u1h> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(hj7 hj7Var, gm6<? super Float, u1h> gm6Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = hj7Var;
                this.c = gm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    hj7 hj7Var = this.b;
                    gm6<Float, u1h> gm6Var = this.c;
                    this.a = 1;
                    if (hj7Var.simulateSmoothProgress(0.0f, 25.0f, i.M2, gm6Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(Bitmap bitmap, hj7 hj7Var, boolean z, float f, boolean z2, gm6<? super Float, u1h> gm6Var, uy2<? super g> uy2Var) {
            super(2, uy2Var);
            this.c = bitmap;
            this.d = hj7Var;
            this.e = z;
            this.f = f;
            this.m = z2;
            this.C = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            g gVar = new g(this.c, this.d, this.e, this.f, this.m, this.C, uy2Var);
            gVar.b = obj;
            return gVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super c> uy2Var) {
            return ((g) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object objUpscaleBitmapCore;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    r13 r13Var = (r13) this.b;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Starting upscale for bitmap: ");
                    sb.append(this.c.getWidth());
                    sb.append('x');
                    sb.append(this.c.getHeight());
                    bw3 bw3VarAsync$default = of1.async$default(r13Var, g84.getIO(), null, new a(this.d, this.C, null), 2, null);
                    Bitmap bitmapCopy = this.c.copy(Bitmap.Config.ARGB_8888, false);
                    if (bitmapCopy == null) {
                        s68.a.cancel$default((s68) bw3VarAsync$default, (CancellationException) null, 1, (Object) null);
                        return new c(false, null, 0L, null, "无法复制输入Bitmap");
                    }
                    hj7 hj7Var = this.d;
                    boolean z = this.e;
                    float f = this.f;
                    boolean z2 = this.m;
                    gm6<Float, u1h> gm6Var = this.C;
                    this.a = 1;
                    objUpscaleBitmapCore = hj7Var.upscaleBitmapCore(bitmapCopy, z, f, z2, bw3VarAsync$default, gm6Var, this);
                    if (objUpscaleBitmapCore == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                    objUpscaleBitmapCore = obj;
                }
                return (c) objUpscaleBitmapCore;
            } catch (Exception e) {
                Log.e(hj7.h, "Error in bitmap upscale", e);
                return new c(false, null, 0L, null, "Upscale failed: " + e.getMessage());
            }
        }
    }

    @p9f({"SMAP\nImageUpscaler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageUpscaler.kt\nwatchfun/image/ImageUpscaler$upscaleBitmapCore$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,353:1\n1#2:354\n*E\n"})
    @si3(c = "watchfun.image.ImageUpscaler$upscaleBitmapCore$2", f = "ImageUpscaler.kt", i = {0, 0, 0, 1, 1}, l = {300, 320}, m = "invokeSuspend", n = {"bitmapToProcess", "originalWidth", "originalHeight", "upscaleResult", "finalBitmap"}, s = {"L$0", "I$0", "I$1", "L$0", "L$1"})
    public static final class h extends yrf implements wm6<r13, uy2<? super c>, Object> {
        public final /* synthetic */ hj7 C;
        public final /* synthetic */ bw3<u1h> F;
        public final /* synthetic */ gm6<Float, u1h> H;
        public final /* synthetic */ boolean L;
        public final /* synthetic */ boolean M;
        public int a;
        public int b;
        public Object c;
        public Object d;
        public int e;
        public final /* synthetic */ Bitmap f;
        public final /* synthetic */ float m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(Bitmap bitmap, float f, hj7 hj7Var, bw3<u1h> bw3Var, gm6<? super Float, u1h> gm6Var, boolean z, boolean z2, uy2<? super h> uy2Var) {
            super(2, uy2Var);
            this.f = bitmap;
            this.m = f;
            this.C = hj7Var;
            this.F = bw3Var;
            this.H = gm6Var;
            this.L = z;
            this.M = z2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new h(this.f, this.m, this.C, this.F, this.H, this.L, this.M, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super c> uy2Var) {
            return ((h) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:79:0x022b A[Catch: Exception -> 0x012d, TryCatch #0 {Exception -> 0x012d, blocks: (B:74:0x0213, B:77:0x021c, B:79:0x022b, B:80:0x0232, B:52:0x01ae, B:54:0x01b9, B:55:0x01bc, B:57:0x01c2, B:60:0x01d5, B:62:0x01de, B:64:0x01e2, B:66:0x01f2, B:68:0x01fb, B:70:0x01ff, B:67:0x01f7, B:45:0x016e, B:47:0x018a, B:48:0x0193, B:36:0x0116, B:38:0x0129, B:42:0x013c, B:44:0x016a), top: B:84:0x000c }] */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Bitmap bitmap;
            String str;
            Object objProcessImage;
            int i;
            int i2;
            Bitmap bitmap2;
            Bitmap bitmapCreateBitmap;
            gj7.d dVar;
            Bitmap bitmap3;
            Bitmap bitmap4;
            Object objSaveImageToDocuments;
            Bitmap bitmap5;
            gj7.d dVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i3 = this.e;
            String str2 = hj7.h;
            boolean z = true;
            try {
                try {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            i2 = this.b;
                            i = this.a;
                            bitmap2 = (Bitmap) this.c;
                            opd.throwOnFailure(obj);
                            objProcessImage = obj;
                            str = null;
                        } else {
                            if (i3 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            bitmap5 = (Bitmap) this.d;
                            dVar2 = (gj7.d) this.c;
                            opd.throwOnFailure(obj);
                            objSaveImageToDocuments = obj;
                        }
                        str = (String) objSaveImageToDocuments;
                        bitmap4 = bitmap5;
                        dVar = dVar2;
                        String str3 = str;
                        this.f.recycle();
                        if (!t08.areEqual(bitmap4, dVar.getBitmap())) {
                            dVar.getBitmap().recycle();
                        }
                        return new c(true, bitmap4, dVar.getInferenceTime(), str3, null);
                    }
                    opd.throwOnFailure(obj);
                    int width = this.f.getWidth();
                    int height = this.f.getHeight();
                    float f = this.m;
                    if (f <= 0.0f || f >= 1.0f) {
                        bitmap = this.f;
                    } else {
                        float f2 = 1.0f - f;
                        int i4 = (int) (width * f2);
                        int i5 = (int) (height * f2);
                        Log.i(hj7.h, "缩小" + ((int) (this.m * 100)) + "%: " + width + 'x' + height + " -> " + i4 + 'x' + i5);
                        float f3 = 0.5f;
                        int i6 = 0;
                        if (f2 < 0.5f) {
                            Bitmap bitmap6 = this.f;
                            int i7 = width;
                            int i8 = height;
                            while (true) {
                                float f4 = i7 * f3;
                                if (f4 <= i4 && i8 * f3 <= i5) {
                                    break;
                                }
                                int i9 = (int) f4;
                                int i10 = (int) (i8 * 0.5f);
                                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i9, i10, Bitmap.Config.ARGB_8888);
                                t08.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
                                Canvas canvas = new Canvas(bitmapCreateBitmap2);
                                Paint paint = new Paint();
                                paint.setFilterBitmap(true);
                                paint.setAntiAlias(true);
                                String str4 = str2;
                                canvas.drawBitmap(bitmap6, new Rect(0, 0, i7, i8), new Rect(0, 0, i9, i10), paint);
                                if (!t08.areEqual(bitmap6, this.f)) {
                                    bitmap6.recycle();
                                }
                                i7 = i9;
                                i8 = i10;
                                bitmap6 = bitmapCreateBitmap2;
                                str2 = str4;
                                z = true;
                                f3 = 0.5f;
                                i6 = 0;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                            t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                            Paint paint2 = new Paint();
                            paint2.setFilterBitmap(z);
                            paint2.setAntiAlias(z);
                            canvas2.drawBitmap(bitmap6, new Rect(i6, i6, i7, i8), new Rect(i6, i6, i4, i5), paint2);
                            if (!t08.areEqual(bitmap6, this.f)) {
                                bitmap6.recycle();
                            }
                        } else {
                            bitmapCreateBitmap = Bitmap.createBitmap(i4, i5, Bitmap.Config.ARGB_8888);
                            t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                            Canvas canvas3 = new Canvas(bitmapCreateBitmap);
                            Paint paint3 = new Paint();
                            paint3.setFilterBitmap(true);
                            paint3.setAntiAlias(true);
                            canvas3.drawBitmap(this.f, new Rect(0, 0, width, height), new Rect(0, 0, i4, i5), paint3);
                        }
                        bitmap = bitmapCreateBitmap;
                    }
                    this.C.c.initializeModel(this.C.f, gj7.c.AUTO);
                    str = null;
                    s68.a.cancel$default((s68) this.F, (CancellationException) null, 1, (Object) null);
                    gm6<Float, u1h> gm6Var = this.H;
                    if (gm6Var != null) {
                        gm6Var.invoke(fb1.boxFloat(25.0f));
                    }
                    gj7 gj7Var = this.C.c;
                    gm6<Float, u1h> gm6Var2 = this.H;
                    this.c = bitmap;
                    this.a = width;
                    this.b = height;
                    this.e = 1;
                    objProcessImage = gj7Var.processImage(bitmap, gm6Var2, this);
                    if (objProcessImage == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = width;
                    i2 = height;
                    bitmap2 = bitmap;
                    dVar = (gj7.d) objProcessImage;
                    if (!t08.areEqual(bitmap2, this.f)) {
                        bitmap2.recycle();
                    }
                    if (dVar.getBitmap() == null) {
                        this.f.recycle();
                        long inferenceTime = dVar.getInferenceTime();
                        String errorMessage = dVar.getErrorMessage();
                        if (errorMessage == null) {
                            errorMessage = "超分辨率处理失败";
                        }
                        return new c(false, null, inferenceTime, null, errorMessage);
                    }
                    if (!this.L || (bitmap3 = this.C.c.resizeUpscaledImage(dVar.getBitmap(), i, i2)) == null) {
                        bitmap3 = dVar.getBitmap();
                    }
                    if (this.M) {
                        hj7 hj7Var = this.C;
                        this.c = dVar;
                        this.d = bitmap3;
                        this.e = 2;
                        objSaveImageToDocuments = hj7Var.saveImageToDocuments(bitmap3, "upscaled", this);
                        if (objSaveImageToDocuments == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bitmap5 = bitmap3;
                        dVar2 = dVar;
                        str = (String) objSaveImageToDocuments;
                        bitmap4 = bitmap5;
                        dVar = dVar2;
                    } else {
                        bitmap4 = bitmap3;
                    }
                    String str5 = str;
                    this.f.recycle();
                    if (!t08.areEqual(bitmap4, dVar.getBitmap())) {
                        dVar.getBitmap().recycle();
                    }
                    return new c(true, bitmap4, dVar.getInferenceTime(), str5, null);
                } catch (Exception e) {
                    e = e;
                    Log.e(hj7.h, "图像处理异常", e);
                    return new c(false, null, 0L, null, "处理异常: " + e.getMessage());
                }
            } catch (Exception e2) {
                e = e2;
                Log.e(hj7.h, "图像处理异常", e);
                return new c(false, null, 0L, null, "处理异常: " + e.getMessage());
            }
        }
    }

    public hj7(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.a = context;
        ytb ytbVar = new ytb(context);
        this.b = ytbVar;
        this.c = new gj7(context);
        try {
            ytbVar.validate();
            this.e = true;
            StringBuilder sb = new StringBuilder();
            sb.append("✅ SDK授权验证通过: ");
            sb.append(ytbVar.getCurrentPackageName());
        } catch (SecurityException e2) {
            this.e = false;
            Log.e(h, "❌ SDK授权验证失败: " + e2.getMessage());
            throw e2;
        }
    }

    public static /* synthetic */ boolean initializeBlocking$default(hj7 hj7Var, String str, b bVar, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            bVar = b.AUTO;
        }
        return hj7Var.initializeBlocking(str, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object saveImageToDocuments(Bitmap bitmap, String str, uy2<? super String> uy2Var) {
        return mf1.withContext(g84.getIO(), new e(str, bitmap, null), uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00cb -> B:28:0x00ce). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object simulateSmoothProgress(float r21, float r22, long r23, defpackage.gm6<? super java.lang.Float, defpackage.u1h> r25, defpackage.uy2<? super defpackage.u1h> r26) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hj7.simulateSmoothProgress(float, float, long, gm6, uy2):java.lang.Object");
    }

    private final gj7.c toHelper(b bVar) {
        int i2 = d.b[bVar.ordinal()];
        if (i2 == 1) {
            return gj7.c.CPU;
        }
        if (i2 == 2) {
            return gj7.c.NNAPI;
        }
        if (i2 == 3) {
            return gj7.c.GPU;
        }
        if (i2 == 4) {
            return gj7.c.QNN;
        }
        if (i2 == 5) {
            return gj7.c.AUTO;
        }
        throw new ixa();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ c upscaleBitmapBlocking$default(hj7 hj7Var, Bitmap bitmap, boolean z, float f2, boolean z2, gm6 gm6Var, int i2, Object obj) {
        boolean z3 = (i2 & 2) != 0 ? false : z;
        if ((i2 & 4) != 0) {
            f2 = 0.6f;
        }
        float f3 = f2;
        boolean z4 = (i2 & 8) != 0 ? false : z2;
        if ((i2 & 16) != 0) {
            gm6Var = null;
        }
        return hj7Var.upscaleBitmapBlocking(bitmap, z3, f3, z4, gm6Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object upscaleBitmapCore(Bitmap bitmap, boolean z, float f2, boolean z2, bw3<u1h> bw3Var, gm6<? super Float, u1h> gm6Var, uy2<? super c> uy2Var) {
        return mf1.withContext(g84.getIO(), new h(bitmap, f2, this, bw3Var, gm6Var, z2, z, null), uy2Var);
    }

    public final void cleanup() {
        Log.i(h, "清理图像增强器资源");
        this.c.cleanup();
        this.d = false;
        this.f = null;
    }

    @dza
    public final List<b> getAvailableDelegates() {
        b bVar;
        List<gj7.c> availableDelegates = this.c.getAvailableDelegates();
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(availableDelegates, 10));
        Iterator<T> it = availableDelegates.iterator();
        while (it.hasNext()) {
            int i2 = d.a[((gj7.c) it.next()).ordinal()];
            if (i2 == 1) {
                bVar = b.CPU;
            } else if (i2 == 2) {
                bVar = b.NNAPI;
            } else if (i2 == 3) {
                bVar = b.GPU;
            } else if (i2 == 4) {
                bVar = b.QNN;
            } else {
                if (i2 != 5) {
                    throw new ixa();
                }
                bVar = b.AUTO;
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    @gb8
    public final boolean initializeBlocking() {
        return initializeBlocking$default(this, null, null, 3, null);
    }

    @gb8
    @dza
    public final c upscaleBitmapBlocking(@dza Bitmap bitmap) {
        t08.checkNotNullParameter(bitmap, "inputBitmap");
        return upscaleBitmapBlocking$default(this, bitmap, false, 0.0f, false, null, 30, null);
    }

    @gb8
    public final boolean initializeBlocking(@k1b String str) {
        return initializeBlocking$default(this, str, null, 2, null);
    }

    @gb8
    @dza
    public final c upscaleBitmapBlocking(@dza Bitmap bitmap, boolean z) {
        t08.checkNotNullParameter(bitmap, "inputBitmap");
        return upscaleBitmapBlocking$default(this, bitmap, z, 0.0f, false, null, 28, null);
    }

    @gb8
    public final boolean initializeBlocking(@k1b String str, @dza b bVar) {
        t08.checkNotNullParameter(bVar, "delegate");
        if (this.e) {
            if (str == null) {
                str = "real_esrgan_general_x4v3-real-esrgan-general-x4v3-w8a8.tflite";
            }
            try {
                Log.i(h, "正在初始化图像增强器，模型: " + str + ", 代理: " + bVar);
                boolean zInitializeModel = this.c.initializeModel(str, toHelper(bVar));
                if (!zInitializeModel) {
                    Log.e(h, "图像增强器初始化失败");
                } else {
                    this.d = true;
                    this.f = str;
                    Log.i(h, "图像增强器初始化成功");
                }
                return zInitializeModel;
            } catch (Exception e2) {
                Log.e(h, "初始化过程中发生异常", e2);
                return false;
            }
        }
        throw new SecurityException("SDK未授权: 请使用有效的Context初始化ImageUpscaler");
    }

    @gb8
    @dza
    public final c upscaleBitmapBlocking(@dza Bitmap bitmap, boolean z, float f2) {
        t08.checkNotNullParameter(bitmap, "inputBitmap");
        return upscaleBitmapBlocking$default(this, bitmap, z, f2, false, null, 24, null);
    }

    @gb8
    @dza
    public final c upscaleBitmapBlocking(@dza Bitmap bitmap, boolean z, float f2, boolean z2) {
        t08.checkNotNullParameter(bitmap, "inputBitmap");
        return upscaleBitmapBlocking$default(this, bitmap, z, f2, z2, null, 16, null);
    }

    @gb8
    @dza
    public final c upscaleBitmapBlocking(@dza Bitmap bitmap, boolean z, float f2, boolean z2, @k1b gm6<? super Float, u1h> gm6Var) {
        t08.checkNotNullParameter(bitmap, "inputBitmap");
        if (this.e) {
            if (!this.d) {
                Log.e(h, "图像增强器未初始化，请先调用initializeBlocking()方法");
                return new c(false, null, 0L, null, "图像增强器未初始化");
            }
            return (c) nf1.runBlocking$default(null, new g(bitmap, this, z, f2, z2, gm6Var, null), 1, null);
        }
        throw new SecurityException("SDK未授权: 应用包名未在授权列表中");
    }
}
