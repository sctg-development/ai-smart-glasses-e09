package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import com.qualcomm.qti.QnnDelegate;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.tensorflow.lite.Delegate;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.Tensor;
import org.tensorflow.lite.gpu.CompatibilityList;
import org.tensorflow.lite.gpu.GpuDelegate;
import org.tensorflow.lite.gpu.GpuDelegateFactory;
import org.tensorflow.lite.nnapi.NnApiDelegate;
import org.tensorflow.lite.support.common.FileUtil;
import org.tensorflow.lite.support.common.TensorOperator;
import org.tensorflow.lite.support.common.ops.NormalizeOp;
import org.tensorflow.lite.support.image.ImageOperator;
import org.tensorflow.lite.support.image.ImageProcessor;
import org.tensorflow.lite.support.image.TensorImage;
import org.tensorflow.lite.support.image.ops.ResizeOp;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nImageUpscaleHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageUpscaleHelper.kt\nwatchfun/image/ImageUpscaleHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1597:1\n1433#1,2:1618\n1435#1,13:1621\n1433#1,2:1634\n1435#1,13:1637\n1433#1,2:1650\n1435#1,13:1653\n1433#1,2:1666\n1435#1,13:1669\n1#2:1598\n1#2:1620\n1#2:1636\n1#2:1652\n1#2:1668\n766#3:1599\n857#3,2:1600\n1747#3,3:1602\n1549#3:1612\n1620#3,3:1613\n1855#3,2:1616\n1549#3:1682\n1620#3,3:1683\n1855#3,2:1686\n12643#4,3:1605\n11075#4:1608\n11410#4,3:1609\n1282#4,2:1688\n1109#4,2:1690\n1282#4,2:1692\n*S KotlinDebug\n*F\n+ 1 ImageUpscaleHelper.kt\nwatchfun/image/ImageUpscaleHelper\n*L\n1395#1:1618,2\n1395#1:1621,13\n1401#1:1634,2\n1401#1:1637,13\n1409#1:1650,2\n1409#1:1653,13\n1414#1:1666,2\n1414#1:1669,13\n1395#1:1620\n1401#1:1636\n1409#1:1652\n1414#1:1668\n242#1:1599\n242#1:1600,2\n405#1:1602,3\n482#1:1612\n482#1:1613,3\n1082#1:1616,2\n1480#1:1682\n1480#1:1683,3\n1496#1:1686,2\n476#1:1605,3\n480#1:1608\n480#1:1609,3\n124#1:1688,2\n168#1:1690,2\n177#1:1692,2\n*E\n"})
public final class gj7 {

    @dza
    public static final a u = new a(null);

    @dza
    public static final String v = "ImageUpscaleHelper";

    @dza
    public static final String w = "real_esrgan_general_x4v3-real-esrgan-general-x4v3-w8a8.tflite";
    public static final int x = 1280;
    public static final float y = 0.0039215684f;
    public static final int z = 0;

    @dza
    public final Context a;

    @k1b
    public Interpreter b;

    @dza
    public c c;
    public boolean d;
    public boolean e;

    @k1b
    public NnApiDelegate f;

    @k1b
    public GpuDelegate g;

    @k1b
    public Delegate h;

    @k1b
    public String i;
    public float j;
    public int k;

    @k1b
    public MappedByteBuffer l;

    @k1b
    public String m;

    @k1b
    public List<b> n;

    @k1b
    public c o;

    @k1b
    public b p;

    @k1b
    public int[] q;
    public float r;
    public int s;
    public volatile boolean t;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public final class b {

        @dza
        public final Interpreter a;
        public final boolean b;
        public final int[] c;
        public final int[] d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;

        @dza
        public final ByteBuffer j;

        @dza
        public final ByteBuffer k;

        @dza
        public final int[] l;

        @dza
        public final int[] m;

        @dza
        public final byte[] n;
        public final /* synthetic */ gj7 o;

        public b(@dza gj7 gj7Var, Interpreter interpreter, boolean z) {
            t08.checkNotNullParameter(interpreter, "interp");
            this.o = gj7Var;
            this.a = interpreter;
            this.b = z;
            int[] iArrShape = interpreter.getInputTensor(0).shape();
            this.c = iArrShape;
            int[] iArrShape2 = interpreter.getOutputTensor(0).shape();
            this.d = iArrShape2;
            int i = iArrShape[1] * iArrShape[2] * iArrShape[3];
            this.e = i;
            int i2 = iArrShape2[0];
            int i3 = iArrShape2[1];
            int i4 = iArrShape2[2];
            int i5 = iArrShape2[3];
            int i6 = i2 * i3 * i4 * i5;
            this.f = i6;
            this.g = i3;
            this.h = i4;
            this.i = i5;
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
            t08.checkNotNullExpressionValue(byteBufferOrder, "order(...)");
            this.j = byteBufferOrder;
            ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(i6).order(ByteOrder.nativeOrder());
            t08.checkNotNullExpressionValue(byteBufferOrder2, "order(...)");
            this.k = byteBufferOrder2;
            this.l = new int[iArrShape[1] * iArrShape[2]];
            this.m = new int[i3 * i4];
            this.n = new byte[i6];
        }

        public final void close() {
            if (this.b) {
                try {
                    this.a.close();
                } catch (Throwable unused) {
                }
            }
        }

        @dza
        public final Interpreter getInterp() {
            return this.a;
        }

        @dza
        public final Bitmap processTile(@dza Bitmap bitmap, int i, int i2) {
            t08.checkNotNullParameter(bitmap, "tile");
            bitmap.getPixels(this.l, 0, i2, 0, 0, i2, i);
            this.j.clear();
            int[] iArr = this.l;
            int i3 = i2 * i;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = iArr[i4];
                this.j.put((byte) ((i5 >>> 16) & 255));
                this.j.put((byte) ((i5 >>> 8) & 255));
                this.j.put((byte) (i5 & 255));
            }
            this.j.rewind();
            this.k.clear();
            this.a.run(this.j, this.k);
            this.k.rewind();
            this.k.get(this.n);
            return this.o.dequantToBitmap(this.n, this.g, this.h, this.i, this.m);
        }
    }

    public enum c {
        CPU,
        NNAPI,
        GPU,
        QNN,
        AUTO;

        public static final /* synthetic */ qv4 m = sv4.enumEntries(values());

        @dza
        public static qv4<c> getEntries() {
            return m;
        }
    }

    public static final class d {

        @k1b
        public final Bitmap a;
        public final long b;

        @k1b
        public final String c;

        public d(@k1b Bitmap bitmap, long j, @k1b String str) {
            this.a = bitmap;
            this.b = j;
            this.c = str;
        }

        public static /* synthetic */ d copy$default(d dVar, Bitmap bitmap, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                bitmap = dVar.a;
            }
            if ((i & 2) != 0) {
                j = dVar.b;
            }
            if ((i & 4) != 0) {
                str = dVar.c;
            }
            return dVar.copy(bitmap, j, str);
        }

        @k1b
        public final Bitmap component1() {
            return this.a;
        }

        public final long component2() {
            return this.b;
        }

        @k1b
        public final String component3() {
            return this.c;
        }

        @dza
        public final d copy(@k1b Bitmap bitmap, long j, @k1b String str) {
            return new d(bitmap, j, str);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return t08.areEqual(this.a, dVar.a) && this.b == dVar.b && t08.areEqual(this.c, dVar.c);
        }

        @k1b
        public final Bitmap getBitmap() {
            return this.a;
        }

        @k1b
        public final String getErrorMessage() {
            return this.c;
        }

        public final long getInferenceTime() {
            return this.b;
        }

        public int hashCode() {
            Bitmap bitmap = this.a;
            int iHashCode = (((bitmap == null ? 0 : bitmap.hashCode()) * 31) + Long.hashCode(this.b)) * 31;
            String str = this.c;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @dza
        public String toString() {
            return "UpscaleResult(bitmap=" + this.a + ", inferenceTime=" + this.b + ", errorMessage=" + this.c + ')';
        }
    }

    public /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.GPU.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.NNAPI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.QNN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.CPU.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[c.AUTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    @si3(c = "watchfun.image.ImageUpscaleHelper$processImage$2", f = "ImageUpscaleHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<r13, uy2<? super d>, Object> {
        public int a;
        public final /* synthetic */ Bitmap c;
        public final /* synthetic */ gm6<Float, u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Bitmap bitmap, gm6<? super Float, u1h> gm6Var, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.c = bitmap;
            this.d = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return gj7.this.new f(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super d> uy2Var) {
            return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) throws Throwable {
            Bitmap bitmapProcessTiledImage;
            Tensor inputTensor;
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            long jUptimeMillis = SystemClock.uptimeMillis();
            try {
                Interpreter interpreter = gj7.this.b;
                int[] iArrShape = (interpreter == null || (inputTensor = interpreter.getInputTensor(0)) == null) ? null : inputTensor.shape();
                if (iArrShape == null) {
                    return new d(null, 0L, "无法获取输入张量形状");
                }
                StringBuilder sb = new StringBuilder();
                sb.append("输入张量形状: ");
                String string = Arrays.toString(iArrShape);
                t08.checkNotNullExpressionValue(string, "toString(this)");
                sb.append(string);
                Log.i(gj7.v, sb.toString());
                int i = iArrShape[1];
                int i2 = iArrShape[2];
                Log.i(gj7.v, "输入图像尺寸: " + this.c.getWidth() + 'x' + this.c.getHeight());
                if (this.c.getWidth() == i2 && this.c.getHeight() == i) {
                    Log.i(gj7.v, "处理单块（精确的模型输入尺寸）");
                    bitmapProcessTiledImage = gj7.this.mainTileContext().processTile(this.c, i, i2);
                    gm6<Float, u1h> gm6Var = this.d;
                    if (gm6Var != null) {
                        gm6Var.invoke(fb1.boxFloat(100.0f));
                    }
                } else {
                    Log.i(gj7.v, (char) 23545 + this.c.getWidth() + 'x' + this.c.getHeight() + "图像使用基于瓦片的处理");
                    bitmapProcessTiledImage = gj7.this.processTiledImage(this.c, i, i2, this.d);
                }
                return new d(bitmapProcessTiledImage, SystemClock.uptimeMillis() - jUptimeMillis, null);
            } catch (Exception e) {
                Log.e(gj7.v, "图像处理失败", e);
                return new d(null, 0L, "处理失败: " + e.getMessage());
            }
        }
    }

    public static final class g {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;

        public g(int i, int i2, int i3, int i4, int i5, int i6) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
        }

        public static /* synthetic */ g copy$default(g gVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i = gVar.a;
            }
            if ((i7 & 2) != 0) {
                i2 = gVar.b;
            }
            int i8 = i2;
            if ((i7 & 4) != 0) {
                i3 = gVar.c;
            }
            int i9 = i3;
            if ((i7 & 8) != 0) {
                i4 = gVar.d;
            }
            int i10 = i4;
            if ((i7 & 16) != 0) {
                i5 = gVar.e;
            }
            int i11 = i5;
            if ((i7 & 32) != 0) {
                i6 = gVar.f;
            }
            return gVar.copy(i, i8, i9, i10, i11, i6);
        }

        public final int component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        public final int component3() {
            return this.c;
        }

        public final int component4() {
            return this.d;
        }

        public final int component5() {
            return this.e;
        }

        public final int component6() {
            return this.f;
        }

        @dza
        public final g copy(int i, int i2, int i3, int i4, int i5, int i6) {
            return new g(i, i2, i3, i4, i5, i6);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.a == gVar.a && this.b == gVar.b && this.c == gVar.c && this.d == gVar.d && this.e == gVar.e && this.f == gVar.f;
        }

        public final int getH() {
            return this.f;
        }

        public final int getStartX() {
            return this.c;
        }

        public final int getStartY() {
            return this.d;
        }

        public final int getTileX() {
            return this.a;
        }

        public final int getTileY() {
            return this.b;
        }

        public final int getW() {
            return this.e;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + Integer.hashCode(this.d)) * 31) + Integer.hashCode(this.e)) * 31) + Integer.hashCode(this.f);
        }

        @dza
        public String toString() {
            return "TileJob(tileX=" + this.a + ", tileY=" + this.b + ", startX=" + this.c + ", startY=" + this.d + ", w=" + this.e + ", h=" + this.f + ')';
        }
    }

    public gj7(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = c.CPU;
        this.j = 0.0039215684f;
        this.r = Float.NaN;
        this.s = Integer.MIN_VALUE;
    }

    private final List<b> acquireCpuTilePool() {
        List<b> list;
        if (this.o == c.CPU && (list = this.n) != null) {
            return list;
        }
        releaseTilePool();
        MappedByteBuffer mappedByteBuffer = this.l;
        if (mappedByteBuffer == null) {
            return null;
        }
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iCpuParallelInstances = cpuParallelInstances();
        try {
            ArrayList arrayList = new ArrayList(iCpuParallelInstances);
            for (int i = 0; i < iCpuParallelInstances; i++) {
                Interpreter.Options options = new Interpreter.Options();
                options.setNumThreads(1);
                options.setUseXNNPACK(true);
                arrayList.add(new b(this, new Interpreter(mappedByteBuffer, options), true));
            }
            this.n = arrayList;
            this.o = c.CPU;
            Log.i(v, "✅ 创建 CPU 并行池：" + arrayList.size() + " 个单线程解释器实例（设备核心数=" + iAvailableProcessors + (char) 65289);
            return arrayList;
        } catch (Throwable th) {
            Log.w(v, "⚠️ 创建 CPU 并行池失败，退回串行: " + th.getMessage());
            releaseTilePool();
            return null;
        }
    }

    private final String benchCacheKey(String str) {
        long length;
        try {
            length = this.a.getAssets().openFd(str).getLength();
        } catch (Exception unused) {
            length = -1;
        }
        return "best_delegate_" + Build.MODEL + '_' + str + '_' + length;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02bf A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x02c6 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x02cf A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0317 A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0339  */
    /* JADX WARN: Code duplicated, block: B:114:0x033a A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0380  */
    /* JADX WARN: Code duplicated, block: B:118:0x0383 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:127:0x03d3 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x03e0 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:156:0x04a9 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:165:0x04f9 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x04fe A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:168:0x0504 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x00d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x006c A[Catch: all -> 0x0069, TRY_ENTER, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x008f A[Catch: all -> 0x0069, TRY_LEAVE, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b4 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x013e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0141 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0161 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:57:0x017f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0191 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0198 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01a0 A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x026c  */
    /* JADX WARN: Code duplicated, block: B:92:0x026f A[Catch: all -> 0x0069, TryCatch #6 {, blocks: (B:4:0x0005, B:6:0x0014, B:12:0x0031, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:11:0x0027, B:25:0x006c, B:27:0x008f, B:33:0x00ad, B:37:0x00d2, B:48:0x0126, B:52:0x015a, B:56:0x0164, B:58:0x0181, B:60:0x0191, B:61:0x0195, B:51:0x0141, B:36:0x00b4, B:43:0x00f3, B:47:0x0120, B:46:0x00fa, B:32:0x00a3, B:42:0x00e9, B:62:0x0198, B:64:0x01a0, B:66:0x01a6, B:68:0x01ac, B:74:0x01cc, B:78:0x01f6, B:89:0x024f, B:93:0x0288, B:97:0x0292, B:99:0x02af, B:101:0x02bf, B:102:0x02c3, B:92:0x026f, B:77:0x01d3, B:84:0x0217, B:88:0x0249, B:87:0x021e, B:73:0x01c2, B:83:0x020d, B:103:0x02c6, B:105:0x02cf, B:169:0x053a, B:106:0x0317, B:111:0x0333, B:115:0x035d, B:119:0x039c, B:123:0x03a6, B:125:0x03c3, B:127:0x03d3, B:128:0x03d7, B:130:0x03e0, B:132:0x03e8, B:138:0x0406, B:142:0x0430, B:153:0x0489, B:157:0x04c2, B:161:0x04cc, B:163:0x04e9, B:165:0x04f9, B:156:0x04a9, B:141:0x040d, B:148:0x0451, B:152:0x0483, B:151:0x0458, B:137:0x03fc, B:147:0x0447, B:166:0x04fe, B:168:0x0504, B:118:0x0383, B:114:0x033a, B:110:0x0329, B:70:0x01b2, B:29:0x0093, B:144:0x0437, B:8:0x001b, B:107:0x0319, B:39:0x00d9, B:134:0x03ec, B:80:0x01fd), top: B:186:0x0005, inners: #0, #1, #2, #3, #4, #5, #7, #8 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x02ad  */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x033a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00b4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00fa, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, gj7$c] */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, gj7$c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, gj7$c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [T, gj7$c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v26, types: [T, gj7$c, java.lang.Object] */
    private final synchronized c benchmarkBestDelegate(String str, boolean z2) {
        gdd.h hVar;
        ?? r0;
        gdd.d dVar;
        ?? r8;
        Object objM3125constructorimpl;
        Throwable thM3128exceptionOrNullimpl;
        double dDoubleValue;
        String str2;
        c cVar;
        String str3;
        Object objM3125constructorimpl2;
        double dDoubleValue2;
        String str4;
        String str5;
        Object objM3125constructorimpl3;
        Object objM3125constructorimpl4;
        double dDoubleValue3;
        String str6;
        String str7;
        Object objM3125constructorimpl5;
        ?? r9;
        Object objM3125constructorimpl6;
        Throwable thM3128exceptionOrNullimpl2;
        double dDoubleValue4;
        String str8;
        String str9;
        Object objM3125constructorimpl7;
        Throwable thM3128exceptionOrNullimpl3;
        Object objM3125constructorimpl8;
        SharedPreferences sharedPreferences = this.a.getSharedPreferences("wq_upscaler_bench", 0);
        String strBenchCacheKey = benchCacheKey(str);
        if (z2) {
            Log.i(v, "🏁 开始代理基准测试（首次运行，结果会被缓存）...");
            hVar = new gdd.h();
            r0 = c.CPU;
            hVar.a = r0;
            dVar = new gdd.d();
            dVar.a = Double.MAX_VALUE;
            if (isQnnDelegateSupported()) {
                if (dVar.a > 100.0d) {
                    if (dVar.a <= 100.0d) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("🏁 已找到足够快的代理 ");
                        sb.append(hVar.a);
                        sb.append((char) 65288);
                        yjf yjfVar = yjf.a;
                        String str10 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str10, "format(format, *args)");
                        sb.append(str10);
                        sb.append(" ≤ ");
                        sb.append(100.0d);
                        sb.append("ms），跳过其余基准");
                        Log.i(v, sb.toString());
                    } else {
                        r8 = c.CPU;
                        lpd.a aVar = lpd.b;
                        objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                        thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                        if (thM3128exceptionOrNullimpl == null) {
                            Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                            objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                        }
                        dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("🏁 代理 ");
                        sb2.append((Object) r8);
                        sb2.append(" 等效单 tile 耗时: ");
                        if (dDoubleValue == Double.MAX_VALUE) {
                            str2 = "失败";
                        } else {
                            yjf yjfVar2 = yjf.a;
                            str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                            t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                        }
                        sb2.append(str2);
                        cVar = c.CPU;
                        if (r8 == cVar) {
                            str3 = "";
                        } else {
                            str3 = "";
                        }
                        sb2.append(str3);
                        Log.i(v, sb2.toString());
                        if (dDoubleValue < dVar.a) {
                            dVar.a = dDoubleValue;
                            hVar.a = r8;
                        }
                        benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                        if (!isGpuDelegateSupported()) {
                            if (isGpuDelegateSupported()) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("🏁 已有快速代理（");
                                yjf yjfVar3 = yjf.a;
                                String str11 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                                t08.checkNotNullExpressionValue(str11, "format(format, *args)");
                                sb3.append(str11);
                                sb3.append("），跳过 GPU kernel 编译基准");
                                Log.i(v, sb3.toString());
                            }
                        } else if (isGpuDelegateSupported()) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("🏁 已有快速代理（");
                            yjf yjfVar4 = yjf.a;
                            String str12 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                            t08.checkNotNullExpressionValue(str12, "format(format, *args)");
                            sb4.append(str12);
                            sb4.append("），跳过 GPU kernel 编译基准");
                            Log.i(v, sb4.toString());
                        }
                    }
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("🏆 基准测试结果：最快代理 = ");
                    sb5.append(hVar.a);
                    sb5.append((char) 65288);
                    yjf yjfVar5 = yjf.a;
                    String str13 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str13, "format(format, *args)");
                    sb5.append(str13);
                    sb5.append("/tile 等效），已缓存");
                    Log.i(v, sb5.toString());
                    sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
                    return (c) hVar.a;
                }
                if (dVar.a <= 100.0d) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("🏁 已找到足够快的代理 ");
                    sb6.append(hVar.a);
                    sb6.append((char) 65288);
                    yjf yjfVar6 = yjf.a;
                    String str14 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str14, "format(format, *args)");
                    sb6.append(str14);
                    sb6.append(" ≤ ");
                    sb6.append(100.0d);
                    sb6.append("ms），跳过其余基准");
                    Log.i(v, sb6.toString());
                } else {
                    r8 = c.CPU;
                    lpd.a aVar2 = lpd.b;
                    objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                    thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                    if (thM3128exceptionOrNullimpl == null) {
                        Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                        objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                    }
                    dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("🏁 代理 ");
                    sb7.append((Object) r8);
                    sb7.append(" 等效单 tile 耗时: ");
                    if (dDoubleValue == Double.MAX_VALUE) {
                        str2 = "失败";
                    } else {
                        yjf yjfVar7 = yjf.a;
                        str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                    }
                    sb7.append(str2);
                    cVar = c.CPU;
                    if (r8 == cVar) {
                        str3 = "";
                    } else {
                        str3 = "";
                    }
                    sb7.append(str3);
                    Log.i(v, sb7.toString());
                    if (dDoubleValue < dVar.a) {
                        dVar.a = dDoubleValue;
                        hVar.a = r8;
                    }
                    benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                    if (!isGpuDelegateSupported()) {
                        if (isGpuDelegateSupported()) {
                            StringBuilder sb8 = new StringBuilder();
                            sb8.append("🏁 已有快速代理（");
                            yjf yjfVar8 = yjf.a;
                            String str15 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                            t08.checkNotNullExpressionValue(str15, "format(format, *args)");
                            sb8.append(str15);
                            sb8.append("），跳过 GPU kernel 编译基准");
                            Log.i(v, sb8.toString());
                        }
                    } else if (isGpuDelegateSupported()) {
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append("🏁 已有快速代理（");
                        yjf yjfVar9 = yjf.a;
                        String str16 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str16, "format(format, *args)");
                        sb9.append(str16);
                        sb9.append("），跳过 GPU kernel 编译基准");
                        Log.i(v, sb9.toString());
                    }
                }
                StringBuilder sb10 = new StringBuilder();
                sb10.append("🏆 基准测试结果：最快代理 = ");
                sb10.append(hVar.a);
                sb10.append((char) 65288);
                yjf yjfVar10 = yjf.a;
                String str17 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str17, "format(format, *args)");
                sb10.append(str17);
                sb10.append("/tile 等效），已缓存");
                Log.i(v, sb10.toString());
                sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
                return (c) hVar.a;
            }
            r9 = c.QNN;
            if (r9 == r0) {
                lpd.a aVar3 = lpd.b;
                objM3125constructorimpl7 = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                thM3128exceptionOrNullimpl3 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl7);
                if (thM3128exceptionOrNullimpl3 != null) {
                    Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl3.getMessage());
                    objM3125constructorimpl7 = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue4 = ((Number) objM3125constructorimpl7).doubleValue();
                StringBuilder sb11 = new StringBuilder();
                sb11.append("🏁 代理 ");
                sb11.append((Object) r9);
                sb11.append(" 等效单 tile 耗时: ");
                if (dDoubleValue4 == Double.MAX_VALUE) {
                    str8 = "失败";
                } else {
                    yjf yjfVar11 = yjf.a;
                    str8 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue4)}, 1));
                    t08.checkNotNullExpressionValue(str8, "format(format, *args)");
                }
                sb11.append(str8);
                if (r9 == c.CPU) {
                    str9 = "";
                } else {
                    str9 = "";
                }
                sb11.append(str9);
                Log.i(v, sb11.toString());
                if (dDoubleValue4 < dVar.a) {
                    dVar.a = dDoubleValue4;
                    hVar.a = r9;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
            } else {
                lpd.a aVar4 = lpd.b;
                objM3125constructorimpl6 = lpd.m3125constructorimpl(Double.valueOf(measureDelegateTileMs(str, r9)));
                thM3128exceptionOrNullimpl2 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl6);
                if (thM3128exceptionOrNullimpl2 != null) {
                    Log.w(v, "基准测试 " + ((Object) r9) + " 失败，跳过: " + thM3128exceptionOrNullimpl2.getMessage());
                    objM3125constructorimpl6 = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue4 = ((Number) objM3125constructorimpl6).doubleValue();
                StringBuilder sb12 = new StringBuilder();
                sb12.append("🏁 代理 ");
                sb12.append((Object) r9);
                sb12.append(" 等效单 tile 耗时: ");
                if (dDoubleValue4 == Double.MAX_VALUE) {
                    str8 = "失败";
                } else {
                    yjf yjfVar12 = yjf.a;
                    str8 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue4)}, 1));
                    t08.checkNotNullExpressionValue(str8, "format(format, *args)");
                }
                sb12.append(str8);
                if (r9 == c.CPU) {
                    str9 = "";
                } else {
                    str9 = "";
                }
                sb12.append(str9);
                Log.i(v, sb12.toString());
                if (dDoubleValue4 < dVar.a) {
                    dVar.a = dDoubleValue4;
                    hVar.a = r9;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
            }
            if (dVar.a > 100.0d) {
                if (dVar.a <= 100.0d) {
                    StringBuilder sb13 = new StringBuilder();
                    sb13.append("🏁 已找到足够快的代理 ");
                    sb13.append(hVar.a);
                    sb13.append((char) 65288);
                    yjf yjfVar13 = yjf.a;
                    String str18 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str18, "format(format, *args)");
                    sb13.append(str18);
                    sb13.append(" ≤ ");
                    sb13.append(100.0d);
                    sb13.append("ms），跳过其余基准");
                    Log.i(v, sb13.toString());
                } else {
                    r8 = c.CPU;
                    lpd.a aVar5 = lpd.b;
                    objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                    thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                    if (thM3128exceptionOrNullimpl == null) {
                        Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                        objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                    }
                    dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append("🏁 代理 ");
                    sb14.append((Object) r8);
                    sb14.append(" 等效单 tile 耗时: ");
                    if (dDoubleValue == Double.MAX_VALUE) {
                        str2 = "失败";
                    } else {
                        yjf yjfVar14 = yjf.a;
                        str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                    }
                    sb14.append(str2);
                    cVar = c.CPU;
                    if (r8 == cVar) {
                        str3 = "";
                    } else {
                        str3 = "";
                    }
                    sb14.append(str3);
                    Log.i(v, sb14.toString());
                    if (dDoubleValue < dVar.a) {
                        dVar.a = dDoubleValue;
                        hVar.a = r8;
                    }
                    benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                    if (!isGpuDelegateSupported()) {
                        if (isGpuDelegateSupported()) {
                            StringBuilder sb15 = new StringBuilder();
                            sb15.append("🏁 已有快速代理（");
                            yjf yjfVar15 = yjf.a;
                            String str19 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                            t08.checkNotNullExpressionValue(str19, "format(format, *args)");
                            sb15.append(str19);
                            sb15.append("），跳过 GPU kernel 编译基准");
                            Log.i(v, sb15.toString());
                        }
                    } else if (isGpuDelegateSupported()) {
                        StringBuilder sb16 = new StringBuilder();
                        sb16.append("🏁 已有快速代理（");
                        yjf yjfVar16 = yjf.a;
                        String str110 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str110, "format(format, *args)");
                        sb16.append(str110);
                        sb16.append("），跳过 GPU kernel 编译基准");
                        Log.i(v, sb16.toString());
                    }
                }
                StringBuilder sb17 = new StringBuilder();
                sb17.append("🏆 基准测试结果：最快代理 = ");
                sb17.append(hVar.a);
                sb17.append((char) 65288);
                yjf yjfVar17 = yjf.a;
                String str111 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str111, "format(format, *args)");
                sb17.append(str111);
                sb17.append("/tile 等效），已缓存");
                Log.i(v, sb17.toString());
                sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
                return (c) hVar.a;
            }
            if (dVar.a <= 100.0d) {
                StringBuilder sb18 = new StringBuilder();
                sb18.append("🏁 已找到足够快的代理 ");
                sb18.append(hVar.a);
                sb18.append((char) 65288);
                yjf yjfVar18 = yjf.a;
                String str112 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str112, "format(format, *args)");
                sb18.append(str112);
                sb18.append(" ≤ ");
                sb18.append(100.0d);
                sb18.append("ms），跳过其余基准");
                Log.i(v, sb18.toString());
            } else {
                r8 = c.CPU;
                lpd.a aVar6 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                if (thM3128exceptionOrNullimpl == null) {
                    Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                    objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                StringBuilder sb19 = new StringBuilder();
                sb19.append("🏁 代理 ");
                sb19.append((Object) r8);
                sb19.append(" 等效单 tile 耗时: ");
                if (dDoubleValue == Double.MAX_VALUE) {
                    str2 = "失败";
                } else {
                    yjf yjfVar19 = yjf.a;
                    str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                    t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                }
                sb19.append(str2);
                cVar = c.CPU;
                if (r8 == cVar) {
                    str3 = "";
                } else {
                    str3 = "";
                }
                sb19.append(str3);
                Log.i(v, sb19.toString());
                if (dDoubleValue < dVar.a) {
                    dVar.a = dDoubleValue;
                    hVar.a = r8;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                if (!isGpuDelegateSupported()) {
                    if (isGpuDelegateSupported()) {
                        StringBuilder sb110 = new StringBuilder();
                        sb110.append("🏁 已有快速代理（");
                        yjf yjfVar110 = yjf.a;
                        String str113 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str113, "format(format, *args)");
                        sb110.append(str113);
                        sb110.append("），跳过 GPU kernel 编译基准");
                        Log.i(v, sb110.toString());
                    }
                } else if (isGpuDelegateSupported()) {
                    StringBuilder sb111 = new StringBuilder();
                    sb111.append("🏁 已有快速代理（");
                    yjf yjfVar111 = yjf.a;
                    String str114 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str114, "format(format, *args)");
                    sb111.append(str114);
                    sb111.append("），跳过 GPU kernel 编译基准");
                    Log.i(v, sb111.toString());
                }
            }
            StringBuilder sb112 = new StringBuilder();
            sb112.append("🏆 基准测试结果：最快代理 = ");
            sb112.append(hVar.a);
            sb112.append((char) 65288);
            yjf yjfVar112 = yjf.a;
            String str115 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
            t08.checkNotNullExpressionValue(str115, "format(format, *args)");
            sb112.append(str115);
            sb112.append("/tile 等效），已缓存");
            Log.i(v, sb112.toString());
            sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
            return (c) hVar.a;
        }
        Object obj = null;
        String string = sharedPreferences.getString(strBenchCacheKey, null);
        if (string == null) {
            Log.i(v, "🏁 开始代理基准测试（首次运行，结果会被缓存）...");
            hVar = new gdd.h();
            r0 = c.CPU;
            hVar.a = r0;
            dVar = new gdd.d();
            dVar.a = Double.MAX_VALUE;
            if (isQnnDelegateSupported()) {
                if (dVar.a > 100.0d) {
                    if (dVar.a <= 100.0d) {
                        StringBuilder sb113 = new StringBuilder();
                        sb113.append("🏁 已找到足够快的代理 ");
                        sb113.append(hVar.a);
                        sb113.append((char) 65288);
                        yjf yjfVar113 = yjf.a;
                        String str116 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str116, "format(format, *args)");
                        sb113.append(str116);
                        sb113.append(" ≤ ");
                        sb113.append(100.0d);
                        sb113.append("ms），跳过其余基准");
                        Log.i(v, sb113.toString());
                    } else {
                        r8 = c.CPU;
                        lpd.a aVar7 = lpd.b;
                        objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                        thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                        if (thM3128exceptionOrNullimpl == null) {
                            Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                            objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                        }
                        dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                        StringBuilder sb114 = new StringBuilder();
                        sb114.append("🏁 代理 ");
                        sb114.append((Object) r8);
                        sb114.append(" 等效单 tile 耗时: ");
                        if (dDoubleValue == Double.MAX_VALUE) {
                            str2 = "失败";
                        } else {
                            yjf yjfVar114 = yjf.a;
                            str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                            t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                        }
                        sb114.append(str2);
                        cVar = c.CPU;
                        if (r8 == cVar) {
                            str3 = "";
                        } else {
                            str3 = "";
                        }
                        sb114.append(str3);
                        Log.i(v, sb114.toString());
                        if (dDoubleValue < dVar.a) {
                            dVar.a = dDoubleValue;
                            hVar.a = r8;
                        }
                        benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                        if (!isGpuDelegateSupported()) {
                            if (isGpuDelegateSupported()) {
                                StringBuilder sb115 = new StringBuilder();
                                sb115.append("🏁 已有快速代理（");
                                yjf yjfVar115 = yjf.a;
                                String str117 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                                t08.checkNotNullExpressionValue(str117, "format(format, *args)");
                                sb115.append(str117);
                                sb115.append("），跳过 GPU kernel 编译基准");
                                Log.i(v, sb115.toString());
                            }
                        } else if (isGpuDelegateSupported()) {
                            StringBuilder sb116 = new StringBuilder();
                            sb116.append("🏁 已有快速代理（");
                            yjf yjfVar116 = yjf.a;
                            String str118 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                            t08.checkNotNullExpressionValue(str118, "format(format, *args)");
                            sb116.append(str118);
                            sb116.append("），跳过 GPU kernel 编译基准");
                            Log.i(v, sb116.toString());
                        }
                    }
                    StringBuilder sb117 = new StringBuilder();
                    sb117.append("🏆 基准测试结果：最快代理 = ");
                    sb117.append(hVar.a);
                    sb117.append((char) 65288);
                    yjf yjfVar117 = yjf.a;
                    String str119 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str119, "format(format, *args)");
                    sb117.append(str119);
                    sb117.append("/tile 等效），已缓存");
                    Log.i(v, sb117.toString());
                    sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
                    return (c) hVar.a;
                }
                if (dVar.a <= 100.0d) {
                    StringBuilder sb118 = new StringBuilder();
                    sb118.append("🏁 已找到足够快的代理 ");
                    sb118.append(hVar.a);
                    sb118.append((char) 65288);
                    yjf yjfVar118 = yjf.a;
                    String str1110 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str1110, "format(format, *args)");
                    sb118.append(str1110);
                    sb118.append(" ≤ ");
                    sb118.append(100.0d);
                    sb118.append("ms），跳过其余基准");
                    Log.i(v, sb118.toString());
                } else {
                    r8 = c.CPU;
                    lpd.a aVar8 = lpd.b;
                    objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                    thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                    if (thM3128exceptionOrNullimpl == null) {
                        Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                        objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                    }
                    dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                    StringBuilder sb119 = new StringBuilder();
                    sb119.append("🏁 代理 ");
                    sb119.append((Object) r8);
                    sb119.append(" 等效单 tile 耗时: ");
                    if (dDoubleValue == Double.MAX_VALUE) {
                        str2 = "失败";
                    } else {
                        yjf yjfVar119 = yjf.a;
                        str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                    }
                    sb119.append(str2);
                    cVar = c.CPU;
                    if (r8 == cVar) {
                        str3 = "";
                    } else {
                        str3 = "";
                    }
                    sb119.append(str3);
                    Log.i(v, sb119.toString());
                    if (dDoubleValue < dVar.a) {
                        dVar.a = dDoubleValue;
                        hVar.a = r8;
                    }
                    benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                    if (!isGpuDelegateSupported()) {
                        if (isGpuDelegateSupported()) {
                            StringBuilder sb1110 = new StringBuilder();
                            sb1110.append("🏁 已有快速代理（");
                            yjf yjfVar1110 = yjf.a;
                            String str1111 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                            t08.checkNotNullExpressionValue(str1111, "format(format, *args)");
                            sb1110.append(str1111);
                            sb1110.append("），跳过 GPU kernel 编译基准");
                            Log.i(v, sb1110.toString());
                        }
                    } else if (isGpuDelegateSupported()) {
                        StringBuilder sb1111 = new StringBuilder();
                        sb1111.append("🏁 已有快速代理（");
                        yjf yjfVar1111 = yjf.a;
                        String str1112 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str1112, "format(format, *args)");
                        sb1111.append(str1112);
                        sb1111.append("），跳过 GPU kernel 编译基准");
                        Log.i(v, sb1111.toString());
                    }
                }
                StringBuilder sb1112 = new StringBuilder();
                sb1112.append("🏆 基准测试结果：最快代理 = ");
                sb1112.append(hVar.a);
                sb1112.append((char) 65288);
                yjf yjfVar1112 = yjf.a;
                String str1113 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str1113, "format(format, *args)");
                sb1112.append(str1113);
                sb1112.append("/tile 等效），已缓存");
                Log.i(v, sb1112.toString());
                sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
                return (c) hVar.a;
            }
            r9 = c.QNN;
            if (r9 == r0) {
                lpd.a aVar9 = lpd.b;
                objM3125constructorimpl7 = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                thM3128exceptionOrNullimpl3 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl7);
                if (thM3128exceptionOrNullimpl3 != null) {
                    Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl3.getMessage());
                    objM3125constructorimpl7 = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue4 = ((Number) objM3125constructorimpl7).doubleValue();
                StringBuilder sb120 = new StringBuilder();
                sb120.append("🏁 代理 ");
                sb120.append((Object) r9);
                sb120.append(" 等效单 tile 耗时: ");
                if (dDoubleValue4 == Double.MAX_VALUE) {
                    str8 = "失败";
                } else {
                    yjf yjfVar120 = yjf.a;
                    str8 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue4)}, 1));
                    t08.checkNotNullExpressionValue(str8, "format(format, *args)");
                }
                sb120.append(str8);
                if (r9 == c.CPU) {
                    str9 = "";
                } else {
                    str9 = "";
                }
                sb120.append(str9);
                Log.i(v, sb120.toString());
                if (dDoubleValue4 < dVar.a) {
                    dVar.a = dDoubleValue4;
                    hVar.a = r9;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
            } else {
                lpd.a aVar10 = lpd.b;
                objM3125constructorimpl6 = lpd.m3125constructorimpl(Double.valueOf(measureDelegateTileMs(str, r9)));
                thM3128exceptionOrNullimpl2 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl6);
                if (thM3128exceptionOrNullimpl2 != null) {
                    Log.w(v, "基准测试 " + ((Object) r9) + " 失败，跳过: " + thM3128exceptionOrNullimpl2.getMessage());
                    objM3125constructorimpl6 = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue4 = ((Number) objM3125constructorimpl6).doubleValue();
                StringBuilder sb121 = new StringBuilder();
                sb121.append("🏁 代理 ");
                sb121.append((Object) r9);
                sb121.append(" 等效单 tile 耗时: ");
                if (dDoubleValue4 == Double.MAX_VALUE) {
                    str8 = "失败";
                } else {
                    yjf yjfVar121 = yjf.a;
                    str8 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue4)}, 1));
                    t08.checkNotNullExpressionValue(str8, "format(format, *args)");
                }
                sb121.append(str8);
                if (r9 == c.CPU) {
                    str9 = "";
                } else {
                    str9 = "";
                }
                sb121.append(str9);
                Log.i(v, sb121.toString());
                if (dDoubleValue4 < dVar.a) {
                    dVar.a = dDoubleValue4;
                    hVar.a = r9;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
            }
            if (dVar.a > 100.0d) {
                if (dVar.a <= 100.0d) {
                    StringBuilder sb1113 = new StringBuilder();
                    sb1113.append("🏁 已找到足够快的代理 ");
                    sb1113.append(hVar.a);
                    sb1113.append((char) 65288);
                    yjf yjfVar1113 = yjf.a;
                    String str1114 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str1114, "format(format, *args)");
                    sb1113.append(str1114);
                    sb1113.append(" ≤ ");
                    sb1113.append(100.0d);
                    sb1113.append("ms），跳过其余基准");
                    Log.i(v, sb1113.toString());
                } else {
                    r8 = c.CPU;
                    lpd.a aVar11 = lpd.b;
                    objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                    thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                    if (thM3128exceptionOrNullimpl == null) {
                        Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                        objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                    }
                    dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                    StringBuilder sb1114 = new StringBuilder();
                    sb1114.append("🏁 代理 ");
                    sb1114.append((Object) r8);
                    sb1114.append(" 等效单 tile 耗时: ");
                    if (dDoubleValue == Double.MAX_VALUE) {
                        str2 = "失败";
                    } else {
                        yjf yjfVar1114 = yjf.a;
                        str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                    }
                    sb1114.append(str2);
                    cVar = c.CPU;
                    if (r8 == cVar) {
                        str3 = "";
                    } else {
                        str3 = "";
                    }
                    sb1114.append(str3);
                    Log.i(v, sb1114.toString());
                    if (dDoubleValue < dVar.a) {
                        dVar.a = dDoubleValue;
                        hVar.a = r8;
                    }
                    benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                    if (!isGpuDelegateSupported()) {
                        if (isGpuDelegateSupported()) {
                            StringBuilder sb1115 = new StringBuilder();
                            sb1115.append("🏁 已有快速代理（");
                            yjf yjfVar1115 = yjf.a;
                            String str1115 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                            t08.checkNotNullExpressionValue(str1115, "format(format, *args)");
                            sb1115.append(str1115);
                            sb1115.append("），跳过 GPU kernel 编译基准");
                            Log.i(v, sb1115.toString());
                        }
                    } else if (isGpuDelegateSupported()) {
                        StringBuilder sb1116 = new StringBuilder();
                        sb1116.append("🏁 已有快速代理（");
                        yjf yjfVar1116 = yjf.a;
                        String str1116 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str1116, "format(format, *args)");
                        sb1116.append(str1116);
                        sb1116.append("），跳过 GPU kernel 编译基准");
                        Log.i(v, sb1116.toString());
                    }
                }
                StringBuilder sb1117 = new StringBuilder();
                sb1117.append("🏆 基准测试结果：最快代理 = ");
                sb1117.append(hVar.a);
                sb1117.append((char) 65288);
                yjf yjfVar1117 = yjf.a;
                String str1117 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str1117, "format(format, *args)");
                sb1117.append(str1117);
                sb1117.append("/tile 等效），已缓存");
                Log.i(v, sb1117.toString());
                sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
                return (c) hVar.a;
            }
            if (dVar.a <= 100.0d) {
                StringBuilder sb1118 = new StringBuilder();
                sb1118.append("🏁 已找到足够快的代理 ");
                sb1118.append(hVar.a);
                sb1118.append((char) 65288);
                yjf yjfVar1118 = yjf.a;
                String str1118 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str1118, "format(format, *args)");
                sb1118.append(str1118);
                sb1118.append(" ≤ ");
                sb1118.append(100.0d);
                sb1118.append("ms），跳过其余基准");
                Log.i(v, sb1118.toString());
            } else {
                r8 = c.CPU;
                lpd.a aVar12 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                if (thM3128exceptionOrNullimpl == null) {
                    Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                    objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                StringBuilder sb1119 = new StringBuilder();
                sb1119.append("🏁 代理 ");
                sb1119.append((Object) r8);
                sb1119.append(" 等效单 tile 耗时: ");
                if (dDoubleValue == Double.MAX_VALUE) {
                    str2 = "失败";
                } else {
                    yjf yjfVar1119 = yjf.a;
                    str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                    t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                }
                sb1119.append(str2);
                cVar = c.CPU;
                if (r8 == cVar) {
                    str3 = "";
                } else {
                    str3 = "";
                }
                sb1119.append(str3);
                Log.i(v, sb1119.toString());
                if (dDoubleValue < dVar.a) {
                    dVar.a = dDoubleValue;
                    hVar.a = r8;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                if (!isGpuDelegateSupported()) {
                    if (isGpuDelegateSupported()) {
                        StringBuilder sb11110 = new StringBuilder();
                        sb11110.append("🏁 已有快速代理（");
                        yjf yjfVar11110 = yjf.a;
                        String str1119 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str1119, "format(format, *args)");
                        sb11110.append(str1119);
                        sb11110.append("），跳过 GPU kernel 编译基准");
                        Log.i(v, sb11110.toString());
                    }
                } else if (isGpuDelegateSupported()) {
                    StringBuilder sb11111 = new StringBuilder();
                    sb11111.append("🏁 已有快速代理（");
                    yjf yjfVar11111 = yjf.a;
                    String str11110 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str11110, "format(format, *args)");
                    sb11111.append(str11110);
                    sb11111.append("），跳过 GPU kernel 编译基准");
                    Log.i(v, sb11111.toString());
                }
            }
            StringBuilder sb11112 = new StringBuilder();
            sb11112.append("🏆 基准测试结果：最快代理 = ");
            sb11112.append(hVar.a);
            sb11112.append((char) 65288);
            yjf yjfVar11112 = yjf.a;
            String str11111 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
            t08.checkNotNullExpressionValue(str11111, "format(format, *args)");
            sb11112.append(str11111);
            sb11112.append("/tile 等效），已缓存");
            Log.i(v, sb11112.toString());
            sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
            return (c) hVar.a;
        }
        try {
            lpd.a aVar13 = lpd.b;
            objM3125constructorimpl8 = lpd.m3125constructorimpl(c.valueOf(string));
        } catch (Throwable th) {
            lpd.a aVar14 = lpd.b;
            objM3125constructorimpl8 = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        if (!lpd.m3131isFailureimpl(objM3125constructorimpl8)) {
            obj = objM3125constructorimpl8;
        }
        c cVar2 = (c) obj;
        if (cVar2 != null && cVar2 != c.AUTO) {
            Log.i(v, "⚡ 使用已缓存的最佳代理: " + cVar2 + "（设备=" + Build.MODEL + (char) 65289);
            return cVar2;
        }
        Log.i(v, "🏁 开始代理基准测试（首次运行，结果会被缓存）...");
        hVar = new gdd.h();
        r0 = c.CPU;
        hVar.a = r0;
        dVar = new gdd.d();
        dVar.a = Double.MAX_VALUE;
        if (isQnnDelegateSupported()) {
            r9 = c.QNN;
            if (r9 == r0) {
                try {
                    lpd.a aVar15 = lpd.b;
                    objM3125constructorimpl7 = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                } catch (Throwable th2) {
                    lpd.a aVar16 = lpd.b;
                    objM3125constructorimpl7 = lpd.m3125constructorimpl(opd.createFailure(th2));
                }
                thM3128exceptionOrNullimpl3 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl7);
                if (thM3128exceptionOrNullimpl3 != null) {
                    Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl3.getMessage());
                    objM3125constructorimpl7 = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue4 = ((Number) objM3125constructorimpl7).doubleValue();
                StringBuilder sb122 = new StringBuilder();
                sb122.append("🏁 代理 ");
                sb122.append((Object) r9);
                sb122.append(" 等效单 tile 耗时: ");
                if (dDoubleValue4 == Double.MAX_VALUE) {
                    str8 = "失败";
                } else {
                    yjf yjfVar122 = yjf.a;
                    str8 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue4)}, 1));
                    t08.checkNotNullExpressionValue(str8, "format(format, *args)");
                }
                sb122.append(str8);
                if (r9 == c.CPU || dDoubleValue4 == Double.MAX_VALUE) {
                    str9 = "";
                } else {
                    str9 = " (实测 " + cpuParallelInstances() + " 路并行真实吞吐)";
                }
                sb122.append(str9);
                Log.i(v, sb122.toString());
                if (dDoubleValue4 < dVar.a) {
                    dVar.a = dDoubleValue4;
                    hVar.a = r9;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
            } else {
                try {
                    lpd.a aVar17 = lpd.b;
                    objM3125constructorimpl6 = lpd.m3125constructorimpl(Double.valueOf(measureDelegateTileMs(str, r9)));
                } catch (Throwable th3) {
                    lpd.a aVar18 = lpd.b;
                    objM3125constructorimpl6 = lpd.m3125constructorimpl(opd.createFailure(th3));
                }
                thM3128exceptionOrNullimpl2 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl6);
                if (thM3128exceptionOrNullimpl2 != null) {
                    Log.w(v, "基准测试 " + ((Object) r9) + " 失败，跳过: " + thM3128exceptionOrNullimpl2.getMessage());
                    objM3125constructorimpl6 = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue4 = ((Number) objM3125constructorimpl6).doubleValue();
                StringBuilder sb123 = new StringBuilder();
                sb123.append("🏁 代理 ");
                sb123.append((Object) r9);
                sb123.append(" 等效单 tile 耗时: ");
                if (dDoubleValue4 == Double.MAX_VALUE) {
                    str8 = "失败";
                } else {
                    yjf yjfVar123 = yjf.a;
                    str8 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue4)}, 1));
                    t08.checkNotNullExpressionValue(str8, "format(format, *args)");
                }
                sb123.append(str8);
                if (r9 == c.CPU) {
                    str9 = "";
                } else {
                    str9 = "";
                }
                sb123.append(str9);
                Log.i(v, sb123.toString());
                if (dDoubleValue4 < dVar.a) {
                    dVar.a = dDoubleValue4;
                    hVar.a = r9;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
            }
            if (dVar.a > 100.0d) {
                if (dVar.a <= 100.0d) {
                    StringBuilder sb11113 = new StringBuilder();
                    sb11113.append("🏁 已找到足够快的代理 ");
                    sb11113.append(hVar.a);
                    sb11113.append((char) 65288);
                    yjf yjfVar11113 = yjf.a;
                    String str11112 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str11112, "format(format, *args)");
                    sb11113.append(str11112);
                    sb11113.append(" ≤ ");
                    sb11113.append(100.0d);
                    sb11113.append("ms），跳过其余基准");
                    Log.i(v, sb11113.toString());
                } else {
                    r8 = c.CPU;
                    lpd.a aVar19 = lpd.b;
                    objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                    thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                    if (thM3128exceptionOrNullimpl == null) {
                        Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                        objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                    }
                    dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                    StringBuilder sb11114 = new StringBuilder();
                    sb11114.append("🏁 代理 ");
                    sb11114.append((Object) r8);
                    sb11114.append(" 等效单 tile 耗时: ");
                    if (dDoubleValue == Double.MAX_VALUE) {
                        str2 = "失败";
                    } else {
                        yjf yjfVar11114 = yjf.a;
                        str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                    }
                    sb11114.append(str2);
                    cVar = c.CPU;
                    if (r8 == cVar) {
                        str3 = "";
                    } else {
                        str3 = "";
                    }
                    sb11114.append(str3);
                    Log.i(v, sb11114.toString());
                    if (dDoubleValue < dVar.a) {
                        dVar.a = dDoubleValue;
                        hVar.a = r8;
                    }
                    benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                    if (!isGpuDelegateSupported()) {
                        if (isGpuDelegateSupported()) {
                            StringBuilder sb11115 = new StringBuilder();
                            sb11115.append("🏁 已有快速代理（");
                            yjf yjfVar11115 = yjf.a;
                            String str11113 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                            t08.checkNotNullExpressionValue(str11113, "format(format, *args)");
                            sb11115.append(str11113);
                            sb11115.append("），跳过 GPU kernel 编译基准");
                            Log.i(v, sb11115.toString());
                        }
                    } else if (isGpuDelegateSupported()) {
                        StringBuilder sb11116 = new StringBuilder();
                        sb11116.append("🏁 已有快速代理（");
                        yjf yjfVar11116 = yjf.a;
                        String str11114 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str11114, "format(format, *args)");
                        sb11116.append(str11114);
                        sb11116.append("），跳过 GPU kernel 编译基准");
                        Log.i(v, sb11116.toString());
                    }
                }
                StringBuilder sb11117 = new StringBuilder();
                sb11117.append("🏆 基准测试结果：最快代理 = ");
                sb11117.append(hVar.a);
                sb11117.append((char) 65288);
                yjf yjfVar11117 = yjf.a;
                String str11115 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str11115, "format(format, *args)");
                sb11117.append(str11115);
                sb11117.append("/tile 等效），已缓存");
                Log.i(v, sb11117.toString());
                sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
                return (c) hVar.a;
            }
            if (dVar.a <= 100.0d) {
                StringBuilder sb11118 = new StringBuilder();
                sb11118.append("🏁 已找到足够快的代理 ");
                sb11118.append(hVar.a);
                sb11118.append((char) 65288);
                yjf yjfVar11118 = yjf.a;
                String str11116 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str11116, "format(format, *args)");
                sb11118.append(str11116);
                sb11118.append(" ≤ ");
                sb11118.append(100.0d);
                sb11118.append("ms），跳过其余基准");
                Log.i(v, sb11118.toString());
            } else {
                r8 = c.CPU;
                lpd.a aVar110 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                if (thM3128exceptionOrNullimpl == null) {
                    Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                    objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                StringBuilder sb11119 = new StringBuilder();
                sb11119.append("🏁 代理 ");
                sb11119.append((Object) r8);
                sb11119.append(" 等效单 tile 耗时: ");
                if (dDoubleValue == Double.MAX_VALUE) {
                    str2 = "失败";
                } else {
                    yjf yjfVar11119 = yjf.a;
                    str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                    t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                }
                sb11119.append(str2);
                cVar = c.CPU;
                if (r8 == cVar) {
                    str3 = "";
                } else {
                    str3 = "";
                }
                sb11119.append(str3);
                Log.i(v, sb11119.toString());
                if (dDoubleValue < dVar.a) {
                    dVar.a = dDoubleValue;
                    hVar.a = r8;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                if (!isGpuDelegateSupported()) {
                    if (isGpuDelegateSupported()) {
                        StringBuilder sb111110 = new StringBuilder();
                        sb111110.append("🏁 已有快速代理（");
                        yjf yjfVar111110 = yjf.a;
                        String str11117 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                        t08.checkNotNullExpressionValue(str11117, "format(format, *args)");
                        sb111110.append(str11117);
                        sb111110.append("），跳过 GPU kernel 编译基准");
                        Log.i(v, sb111110.toString());
                    }
                } else if (isGpuDelegateSupported()) {
                    StringBuilder sb111111 = new StringBuilder();
                    sb111111.append("🏁 已有快速代理（");
                    yjf yjfVar111111 = yjf.a;
                    String str11118 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str11118, "format(format, *args)");
                    sb111111.append(str11118);
                    sb111111.append("），跳过 GPU kernel 编译基准");
                    Log.i(v, sb111111.toString());
                }
            }
            StringBuilder sb111112 = new StringBuilder();
            sb111112.append("🏆 基准测试结果：最快代理 = ");
            sb111112.append(hVar.a);
            sb111112.append((char) 65288);
            yjf yjfVar111112 = yjf.a;
            String str11119 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
            t08.checkNotNullExpressionValue(str11119, "format(format, *args)");
            sb111112.append(str11119);
            sb111112.append("/tile 等效），已缓存");
            Log.i(v, sb111112.toString());
            sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
            return (c) hVar.a;
        }
        if (dVar.a > 100.0d || Build.VERSION.SDK_INT < 27 || isKnownProblematicDevice()) {
            if (dVar.a <= 100.0d) {
                StringBuilder sb111113 = new StringBuilder();
                sb111113.append("🏁 已找到足够快的代理 ");
                sb111113.append(hVar.a);
                sb111113.append((char) 65288);
                yjf yjfVar111113 = yjf.a;
                String str111110 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str111110, "format(format, *args)");
                sb111113.append(str111110);
                sb111113.append(" ≤ ");
                sb111113.append(100.0d);
                sb111113.append("ms），跳过其余基准");
                Log.i(v, sb111113.toString());
            } else {
                r8 = c.CPU;
                try {
                    lpd.a aVar111 = lpd.b;
                    objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                } catch (Throwable th4) {
                    lpd.a aVar20 = lpd.b;
                    objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th4));
                }
                thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
                if (thM3128exceptionOrNullimpl == null) {
                    Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                    objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
                }
                dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
                StringBuilder sb111114 = new StringBuilder();
                sb111114.append("🏁 代理 ");
                sb111114.append((Object) r8);
                sb111114.append(" 等效单 tile 耗时: ");
                if (dDoubleValue == Double.MAX_VALUE) {
                    str2 = "失败";
                } else {
                    yjf yjfVar111114 = yjf.a;
                    str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                    t08.checkNotNullExpressionValue(str2, "format(format, *args)");
                }
                sb111114.append(str2);
                cVar = c.CPU;
                if (r8 == cVar || dDoubleValue == Double.MAX_VALUE) {
                    str3 = "";
                } else {
                    str3 = " (实测 " + cpuParallelInstances() + " 路并行真实吞吐)";
                }
                sb111114.append(str3);
                Log.i(v, sb111114.toString());
                if (dDoubleValue < dVar.a) {
                    dVar.a = dDoubleValue;
                    hVar.a = r8;
                }
                benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
                if (!isGpuDelegateSupported() && dVar.a > 120.0d) {
                    ?? r10 = c.GPU;
                    if (r10 == cVar) {
                        try {
                            lpd.a aVar21 = lpd.b;
                            objM3125constructorimpl2 = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
                        } catch (Throwable th5) {
                            lpd.a aVar22 = lpd.b;
                            objM3125constructorimpl2 = lpd.m3125constructorimpl(opd.createFailure(th5));
                        }
                        Throwable thM3128exceptionOrNullimpl4 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl2);
                        if (thM3128exceptionOrNullimpl4 != null) {
                            Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl4.getMessage());
                            objM3125constructorimpl2 = Double.valueOf(Double.MAX_VALUE);
                        }
                        dDoubleValue2 = ((Number) objM3125constructorimpl2).doubleValue();
                        StringBuilder sb20 = new StringBuilder();
                        sb20.append("🏁 代理 ");
                        sb20.append((Object) r10);
                        sb20.append(" 等效单 tile 耗时: ");
                        if (dDoubleValue2 == Double.MAX_VALUE) {
                            str4 = "失败";
                        } else {
                            yjf yjfVar20 = yjf.a;
                            str4 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
                            t08.checkNotNullExpressionValue(str4, "format(format, *args)");
                        }
                        sb20.append(str4);
                        if (r10 == c.CPU || dDoubleValue2 == Double.MAX_VALUE) {
                            str5 = "";
                        } else {
                            str5 = " (实测 " + cpuParallelInstances() + " 路并行真实吞吐)";
                        }
                        sb20.append(str5);
                        Log.i(v, sb20.toString());
                        if (dDoubleValue2 < dVar.a) {
                            dVar.a = dDoubleValue2;
                            hVar.a = r10;
                        }
                    } else {
                        try {
                            lpd.a aVar23 = lpd.b;
                            objM3125constructorimpl3 = lpd.m3125constructorimpl(Double.valueOf(measureDelegateTileMs(str, r10)));
                        } catch (Throwable th6) {
                            lpd.a aVar24 = lpd.b;
                            objM3125constructorimpl3 = lpd.m3125constructorimpl(opd.createFailure(th6));
                        }
                        Throwable thM3128exceptionOrNullimpl5 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl3);
                        if (thM3128exceptionOrNullimpl5 != null) {
                            Log.w(v, "基准测试 " + ((Object) r10) + " 失败，跳过: " + thM3128exceptionOrNullimpl5.getMessage());
                            objM3125constructorimpl3 = Double.valueOf(Double.MAX_VALUE);
                        }
                        dDoubleValue2 = ((Number) objM3125constructorimpl3).doubleValue();
                        StringBuilder sb21 = new StringBuilder();
                        sb21.append("🏁 代理 ");
                        sb21.append((Object) r10);
                        sb21.append(" 等效单 tile 耗时: ");
                        if (dDoubleValue2 == Double.MAX_VALUE) {
                            str4 = "失败";
                        } else {
                            yjf yjfVar21 = yjf.a;
                            str4 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue2)}, 1));
                            t08.checkNotNullExpressionValue(str4, "format(format, *args)");
                        }
                        sb21.append(str4);
                        if (r10 == c.CPU) {
                            str5 = "";
                        } else {
                            str5 = "";
                        }
                        sb21.append(str5);
                        Log.i(v, sb21.toString());
                        if (dDoubleValue2 < dVar.a) {
                            dVar.a = dDoubleValue2;
                            hVar.a = r10;
                        }
                    }
                } else if (isGpuDelegateSupported()) {
                    StringBuilder sb111115 = new StringBuilder();
                    sb111115.append("🏁 已有快速代理（");
                    yjf yjfVar111115 = yjf.a;
                    String str111111 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str111111, "format(format, *args)");
                    sb111115.append(str111111);
                    sb111115.append("），跳过 GPU kernel 编译基准");
                    Log.i(v, sb111115.toString());
                }
            }
            StringBuilder sb111116 = new StringBuilder();
            sb111116.append("🏆 基准测试结果：最快代理 = ");
            sb111116.append(hVar.a);
            sb111116.append((char) 65288);
            yjf yjfVar111116 = yjf.a;
            String str111112 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
            t08.checkNotNullExpressionValue(str111112, "format(format, *args)");
            sb111116.append(str111112);
            sb111116.append("/tile 等效），已缓存");
            Log.i(v, sb111116.toString());
            sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
            return (c) hVar.a;
        }
        ?? r7 = c.NNAPI;
        if (r7 == c.CPU) {
            try {
                lpd.a aVar25 = lpd.b;
                objM3125constructorimpl5 = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
            } catch (Throwable th7) {
                lpd.a aVar26 = lpd.b;
                objM3125constructorimpl5 = lpd.m3125constructorimpl(opd.createFailure(th7));
            }
            Throwable thM3128exceptionOrNullimpl6 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl5);
            if (thM3128exceptionOrNullimpl6 != null) {
                Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl6.getMessage());
                objM3125constructorimpl5 = Double.valueOf(Double.MAX_VALUE);
            }
            dDoubleValue3 = ((Number) objM3125constructorimpl5).doubleValue();
            StringBuilder sb22 = new StringBuilder();
            sb22.append("🏁 代理 ");
            sb22.append((Object) r7);
            sb22.append(" 等效单 tile 耗时: ");
            if (dDoubleValue3 == Double.MAX_VALUE) {
                str6 = "失败";
            } else {
                yjf yjfVar22 = yjf.a;
                str6 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                t08.checkNotNullExpressionValue(str6, "format(format, *args)");
            }
            sb22.append(str6);
            if (r7 == c.CPU || dDoubleValue3 == Double.MAX_VALUE) {
                str7 = "";
            } else {
                str7 = " (实测 " + cpuParallelInstances() + " 路并行真实吞吐)";
            }
            sb22.append(str7);
            Log.i(v, sb22.toString());
            if (dDoubleValue3 < dVar.a) {
                dVar.a = dDoubleValue3;
                hVar.a = r7;
            }
            benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
        } else {
            try {
                lpd.a aVar27 = lpd.b;
                objM3125constructorimpl4 = lpd.m3125constructorimpl(Double.valueOf(measureDelegateTileMs(str, r7)));
            } catch (Throwable th8) {
                lpd.a aVar28 = lpd.b;
                objM3125constructorimpl4 = lpd.m3125constructorimpl(opd.createFailure(th8));
            }
            Throwable thM3128exceptionOrNullimpl7 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl4);
            if (thM3128exceptionOrNullimpl7 != null) {
                Log.w(v, "基准测试 " + ((Object) r7) + " 失败，跳过: " + thM3128exceptionOrNullimpl7.getMessage());
                objM3125constructorimpl4 = Double.valueOf(Double.MAX_VALUE);
            }
            dDoubleValue3 = ((Number) objM3125constructorimpl4).doubleValue();
            StringBuilder sb23 = new StringBuilder();
            sb23.append("🏁 代理 ");
            sb23.append((Object) r7);
            sb23.append(" 等效单 tile 耗时: ");
            if (dDoubleValue3 == Double.MAX_VALUE) {
                str6 = "失败";
            } else {
                yjf yjfVar23 = yjf.a;
                str6 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue3)}, 1));
                t08.checkNotNullExpressionValue(str6, "format(format, *args)");
            }
            sb23.append(str6);
            if (r7 == c.CPU) {
                str7 = "";
            } else {
                str7 = "";
            }
            sb23.append(str7);
            Log.i(v, sb23.toString());
            if (dDoubleValue3 < dVar.a) {
                dVar.a = dDoubleValue3;
                hVar.a = r7;
            }
            benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
        }
        if (dVar.a <= 100.0d) {
            StringBuilder sb111117 = new StringBuilder();
            sb111117.append("🏁 已找到足够快的代理 ");
            sb111117.append(hVar.a);
            sb111117.append((char) 65288);
            yjf yjfVar111117 = yjf.a;
            String str111113 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
            t08.checkNotNullExpressionValue(str111113, "format(format, *args)");
            sb111117.append(str111113);
            sb111117.append(" ≤ ");
            sb111117.append(100.0d);
            sb111117.append("ms），跳过其余基准");
            Log.i(v, sb111117.toString());
        } else {
            r8 = c.CPU;
            lpd.a aVar112 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
            thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
            if (thM3128exceptionOrNullimpl == null) {
                Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
                objM3125constructorimpl = Double.valueOf(Double.MAX_VALUE);
            }
            dDoubleValue = ((Number) objM3125constructorimpl).doubleValue();
            StringBuilder sb111118 = new StringBuilder();
            sb111118.append("🏁 代理 ");
            sb111118.append((Object) r8);
            sb111118.append(" 等效单 tile 耗时: ");
            if (dDoubleValue == Double.MAX_VALUE) {
                str2 = "失败";
            } else {
                yjf yjfVar111118 = yjf.a;
                str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                t08.checkNotNullExpressionValue(str2, "format(format, *args)");
            }
            sb111118.append(str2);
            cVar = c.CPU;
            if (r8 == cVar) {
                str3 = "";
            } else {
                str3 = "";
            }
            sb111118.append(str3);
            Log.i(v, sb111118.toString());
            if (dDoubleValue < dVar.a) {
                dVar.a = dDoubleValue;
                hVar.a = r8;
            }
            benchmarkBestDelegate$persistBestSoFar(hVar, dVar, sharedPreferences, strBenchCacheKey);
            if (!isGpuDelegateSupported()) {
                if (isGpuDelegateSupported()) {
                    StringBuilder sb111119 = new StringBuilder();
                    sb111119.append("🏁 已有快速代理（");
                    yjf yjfVar111119 = yjf.a;
                    String str111114 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                    t08.checkNotNullExpressionValue(str111114, "format(format, *args)");
                    sb111119.append(str111114);
                    sb111119.append("），跳过 GPU kernel 编译基准");
                    Log.i(v, sb111119.toString());
                }
            } else if (isGpuDelegateSupported()) {
                StringBuilder sb1111110 = new StringBuilder();
                sb1111110.append("🏁 已有快速代理（");
                yjf yjfVar1111110 = yjf.a;
                String str111115 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
                t08.checkNotNullExpressionValue(str111115, "format(format, *args)");
                sb1111110.append(str111115);
                sb1111110.append("），跳过 GPU kernel 编译基准");
                Log.i(v, sb1111110.toString());
            }
        }
        StringBuilder sb1111111 = new StringBuilder();
        sb1111111.append("🏆 基准测试结果：最快代理 = ");
        sb1111111.append(hVar.a);
        sb1111111.append((char) 65288);
        yjf yjfVar1111111 = yjf.a;
        String str111116 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
        t08.checkNotNullExpressionValue(str111116, "format(format, *args)");
        sb1111111.append(str111116);
        sb1111111.append("/tile 等效），已缓存");
        Log.i(v, sb1111111.toString());
        sharedPreferences.edit().putString(strBenchCacheKey, ((c) hVar.a).name()).apply();
        return (c) hVar.a;
        throw th;
    }

    private static final void benchmarkBestDelegate$persistBestSoFar(gdd.h<c> hVar, gdd.d dVar, SharedPreferences sharedPreferences, String str) {
        if (hVar.a == c.AUTO || dVar.a == Double.MAX_VALUE) {
            return;
        }
        sharedPreferences.edit().putString(str, hVar.a.name()).apply();
        StringBuilder sb = new StringBuilder();
        sb.append("💾 已写入阶段性最优代理: ");
        sb.append(hVar.a);
        sb.append((char) 65288);
        yjf yjfVar = yjf.a;
        String str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dVar.a)}, 1));
        t08.checkNotNullExpressionValue(str2, "format(format, *args)");
        sb.append(str2);
        sb.append("/tile 等效）");
        Log.i(v, sb.toString());
    }

    private final Interpreter.Options buildInterpreterOptions(c cVar) {
        Interpreter.Options options = new Interpreter.Options();
        int i = e.a[cVar.ordinal()];
        if (i == 1) {
            GpuDelegate gpuDelegateCreateGpuDelegate = createGpuDelegate();
            if (gpuDelegateCreateGpuDelegate != null) {
                this.g = gpuDelegateCreateGpuDelegate;
                options.addDelegate((Delegate) gpuDelegateCreateGpuDelegate);
                options.setNumThreads(4);
            } else {
                Log.w(v, "⚠️ GpuDelegate 创建为空，回退到 CPU+XNNPACK 配置");
                options.setNumThreads(4);
                options.setUseXNNPACK(true);
            }
        } else if (i == 2) {
            options.setNumThreads(4);
            NnApiDelegate nnApiDelegateE = e(this, null, 1, null);
            if (nnApiDelegateE != null) {
                this.f = nnApiDelegateE;
                options.addDelegate((Delegate) nnApiDelegateE);
            } else {
                options.setUseNNAPI(true);
            }
        } else if (i == 3) {
            Delegate delegateCreateQnnDelegate = createQnnDelegate();
            if (delegateCreateQnnDelegate != null) {
                this.h = delegateCreateQnnDelegate;
                options.addDelegate(delegateCreateQnnDelegate);
                options.setNumThreads(4);
            } else {
                Log.w(v, "⚠️ QnnDelegate 创建为空，回退到 NNAPI 配置");
                options.setNumThreads(4);
                options.setUseNNAPI(true);
            }
        } else if (i == 4 || i == 5) {
            options.setNumThreads(4);
            options.setUseXNNPACK(true);
        }
        return options;
    }

    private final void closeGpuDelegateIfNeeded() {
        try {
            GpuDelegate gpuDelegate = this.g;
            if (gpuDelegate != null) {
                gpuDelegate.close();
            }
        } catch (Throwable th) {
            try {
                Log.w(v, "释放 GpuDelegate 异常: " + th.getMessage());
            } finally {
                this.g = null;
            }
        }
    }

    private final void closeNnApiDelegateIfNeeded() {
        try {
            NnApiDelegate nnApiDelegate = this.f;
            if (nnApiDelegate != null) {
                nnApiDelegate.close();
            }
        } catch (Throwable th) {
            try {
                Log.w(v, "释放 NnApiDelegate 异常: " + th.getMessage());
            } finally {
                this.f = null;
            }
        }
    }

    private final void closeQnnDelegateIfNeeded() {
        try {
            Delegate delegate = this.h;
            if (delegate != null) {
                try {
                    lpd.a aVar = lpd.b;
                    lpd.m3125constructorimpl(delegate.getClass().getMethod("close", null).invoke(delegate, null));
                } catch (Throwable th) {
                    lpd.a aVar2 = lpd.b;
                    lpd.m3125constructorimpl(opd.createFailure(th));
                }
            }
        } catch (Throwable th2) {
            try {
                Log.w(v, "释放 QnnDelegate 异常: " + th2.getMessage());
            } finally {
                this.h = null;
            }
        }
    }

    private final int cpuParallelInstances() {
        return y6d.coerceIn(Runtime.getRuntime().availableProcessors(), 2, 4);
    }

    private final GpuDelegate createGpuDelegate() {
        try {
            String strGpuCacheDir = gpuCacheDir();
            GpuDelegateFactory.Options options = new GpuDelegateFactory.Options();
            options.setQuantizedModelsAllowed(true);
            options.setInferencePreference(1);
            options.setSerializationParams(strGpuCacheDir, "gpu_" + loadedModelToken());
            Log.i(v, "🗄️ 启用 GPU 序列化缓存目录: " + strGpuCacheDir);
            return new GpuDelegate(options);
        } catch (Throwable th) {
            Log.w(v, "⚠️ 启用 GPU 序列化缓存失败，回退到无缓存模式: " + th.getMessage());
            try {
                GpuDelegate.Options options2 = new GpuDelegate.Options();
                options2.setQuantizedModelsAllowed(true);
                options2.setInferencePreference(1);
                return new GpuDelegate(options2);
            } catch (Throwable th2) {
                Log.e(v, "❌ 创建 GpuDelegate 失败: " + th2.getMessage(), th2);
                return null;
            }
        }
    }

    private final NnApiDelegate createNnApiDelegate(String str) {
        try {
            Object objNewInstance = NnApiDelegate.Options.class.getDeclaredConstructor(null).newInstance(null);
            try {
                lpd.a aVar = lpd.b;
                lpd.m3125constructorimpl(NnApiDelegate.Options.class.getMethod("setAllowFp16", Boolean.TYPE).invoke(objNewInstance, Boolean.TRUE));
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th));
            }
            try {
                lpd.a aVar3 = lpd.b;
                lpd.m3125constructorimpl(NnApiDelegate.Options.class.getMethod("setExecutionPreference", Integer.TYPE).invoke(objNewInstance, 1));
            } catch (Throwable th2) {
                lpd.a aVar4 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th2));
            }
            if (str != null && str.length() != 0) {
                try {
                    lpd.a aVar5 = lpd.b;
                    lpd.m3125constructorimpl(NnApiDelegate.Options.class.getMethod("setAcceleratorName", String.class).invoke(objNewInstance, str));
                } catch (Throwable th3) {
                    lpd.a aVar6 = lpd.b;
                    lpd.m3125constructorimpl(opd.createFailure(th3));
                }
            }
            Object objNewInstance2 = NnApiDelegate.class.getConstructor(NnApiDelegate.Options.class).newInstance(objNewInstance);
            t08.checkNotNull(objNewInstance2, "null cannot be cast to non-null type org.tensorflow.lite.nnapi.NnApiDelegate");
            return (NnApiDelegate) objNewInstance2;
        } catch (Throwable th4) {
            Log.w(v, "⚠️ 创建 NnApiDelegate(options) 失败，回退默认 NNAPI: " + th4.getMessage());
            return null;
        }
    }

    private final Bitmap createPaddedTile(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width == i && height == i2) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        if (width < i) {
            canvas.drawBitmap(bitmap, new Rect(width - 1, 0, width, height), new Rect(width, 0, i, height), (Paint) null);
        }
        if (height < i2) {
            canvas.drawBitmap(bitmapCreateBitmap, new Rect(0, height - 1, i, height), new Rect(0, height, i, i2), (Paint) null);
        }
        return bitmapCreateBitmap;
    }

    private final Delegate createQnnDelegate() {
        try {
            Class<?> cls = Class.forName("com.qualcomm.qti.QnnDelegate");
            Class<?> cls2 = Class.forName("com.qualcomm.qti.QnnDelegate$a");
            Object objNewInstance = QnnDelegate.Options.class.getDeclaredConstructor(null).newInstance(null);
            String strResolveQnnBackendDir = resolveQnnBackendDir();
            try {
                lpd.a aVar = lpd.b;
                lpd.m3125constructorimpl(QnnDelegate.Options.class.getMethod("setSkelLibraryDir", String.class).invoke(objNewInstance, strResolveQnnBackendDir));
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th));
            }
            try {
                lpd.a aVar3 = lpd.b;
                lpd.m3125constructorimpl(QnnDelegate.Options.class.getMethod("setLogLevel", Class.forName("com.qualcomm.qti.QnnDelegate$Options$n")).invoke(objNewInstance, createQnnDelegate$enumVal("com.qualcomm.qti.QnnDelegate$Options$LogLevel", "LOG_LEVEL_WARN")));
            } catch (Throwable th2) {
                lpd.a aVar4 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th2));
            }
            try {
                lpd.a aVar5 = lpd.b;
                lpd.m3125constructorimpl(QnnDelegate.Options.class.getMethod("setCacheDir", String.class).invoke(objNewInstance, qnnCacheDir()));
            } catch (Throwable th3) {
                lpd.a aVar6 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th3));
            }
            try {
                lpd.a aVar7 = lpd.b;
                lpd.m3125constructorimpl(QnnDelegate.Options.class.getMethod("setModelToken", String.class).invoke(objNewInstance, "qnn_" + loadedModelToken()));
            } catch (Throwable th4) {
                lpd.a aVar8 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th4));
            }
            boolean zCreateQnnDelegate$checkCap = createQnnDelegate$checkCap(cls, cls2, "HTP_RUNTIME_FP16");
            boolean zCreateQnnDelegate$checkCap2 = createQnnDelegate$checkCap(cls, cls2, "HTP_RUNTIME_QUANTIZED");
            if (!zCreateQnnDelegate$checkCap && !zCreateQnnDelegate$checkCap2) {
                Log.w(v, "⚠️ 设备不支持 QNN HTP 后端，放弃 QNN");
                return null;
            }
            Log.i(v, "🚀 QNN 使用 HTP_BACKEND（Hexagon HTP）");
            createQnnDelegate$setEnum(QnnDelegate.Options.class, objNewInstance, "setBackendType", "com.qualcomm.qti.QnnDelegate$Options$BackendType", "HTP_BACKEND");
            try {
                lpd.a aVar9 = lpd.b;
                createQnnDelegate$setEnum(QnnDelegate.Options.class, objNewInstance, "setHtpUseConvHmx", "com.qualcomm.qti.QnnDelegate$Options$HtpUseConvHmx", "HTP_CONV_HMX_ON");
                lpd.m3125constructorimpl(u1h.a);
            } catch (Throwable th5) {
                lpd.a aVar10 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th5));
            }
            try {
                lpd.a aVar11 = lpd.b;
                createQnnDelegate$setEnum(QnnDelegate.Options.class, objNewInstance, "setHtpPerformanceMode", "com.qualcomm.qti.QnnDelegate$Options$HtpPerformanceMode", "HTP_PERFORMANCE_BURST");
                lpd.m3125constructorimpl(u1h.a);
            } catch (Throwable th6) {
                lpd.a aVar12 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th6));
            }
            if (zCreateQnnDelegate$checkCap) {
                try {
                    lpd.a aVar13 = lpd.b;
                    createQnnDelegate$setEnum(QnnDelegate.Options.class, objNewInstance, "setHtpPrecision", "com.qualcomm.qti.QnnDelegate$Options$HtpPrecision", "HTP_PRECISION_FP16");
                    lpd.m3125constructorimpl(u1h.a);
                } catch (Throwable th7) {
                    lpd.a aVar14 = lpd.b;
                    lpd.m3125constructorimpl(opd.createFailure(th7));
                }
            }
            Object objNewInstance2 = cls.getConstructor(QnnDelegate.Options.class).newInstance(objNewInstance);
            Log.i(v, "🚀 成功创建 QNN Delegate");
            t08.checkNotNull(objNewInstance2, "null cannot be cast to non-null type org.tensorflow.lite.Delegate");
            return (Delegate) objNewInstance2;
        } catch (Throwable th8) {
            Log.w(v, "⚠️ 创建 QNN Delegate 失败，将回退其他代理: " + th8.getMessage());
            return null;
        }
    }

    private static final boolean createQnnDelegate$checkCap(Class<?> cls, Class<?> cls2, String str) {
        Object obj;
        try {
            Method method = cls.getMethod("checkCapability", cls2);
            t08.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>");
            Object[] enumConstants = cls2.getEnumConstants();
            t08.checkNotNullExpressionValue(enumConstants, "getEnumConstants(...)");
            int length = enumConstants.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                obj = enumConstants[i];
                if (t08.areEqual(((Enum) obj).name(), str)) {
                    break;
                }
                i++;
            }
            Enum r4 = (Enum) obj;
            if (r4 == null) {
                return false;
            }
            Object objInvoke = method.invoke(null, r4);
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static final Object createQnnDelegate$enumVal(String str, String str2) throws ClassNotFoundException {
        Class<?> cls = Class.forName(str);
        t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>");
        Object[] enumConstants = cls.getEnumConstants();
        t08.checkNotNullExpressionValue(enumConstants, "getEnumConstants(...)");
        for (Object obj : enumConstants) {
            if (t08.areEqual(((Enum) obj).name(), str2)) {
                t08.checkNotNullExpressionValue(obj, "first(...)");
                return obj;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    private static final void createQnnDelegate$setEnum(Class<?> cls, Object obj, String str, String str2, String str3) throws IllegalAccessException, InvocationTargetException {
        cls.getMethod(str, Class.forName(str2)).invoke(obj, createQnnDelegate$enumVal(str2, str3));
    }

    public static /* synthetic */ c d(gj7 gj7Var, String str, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return gj7Var.benchmarkBestDelegate(str, z2);
    }

    private final int[] dequantLut() {
        int[] iArr = this.q;
        if (iArr != null && this.r == this.j && this.s == this.k) {
            return iArr;
        }
        int[] iArr2 = new int[256];
        for (int i = 0; i < 256; i++) {
            iArr2[i] = y6d.coerceIn((int) ((y6d.coerceIn(this.j * (i - this.k), 0.0f, 1.0f) * 255.0f) + 0.5f), 0, 255);
        }
        this.q = iArr2;
        this.r = this.j;
        this.s = this.k;
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap dequantToBitmap(byte[] bArr, int i, int i2, int i3, int[] iArr) {
        int[] iArrDequantLut = dequantLut();
        int i4 = i2 * i;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            iArr[i5] = (iArrDequantLut[bArr[i6] & 255] << 16) | (-16777216) | (iArrDequantLut[bArr[i6 + 1] & 255] << 8) | iArrDequantLut[bArr[i6 + 2] & 255];
            i5++;
            i6 += i3;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
        t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        bitmapCreateBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i);
        return bitmapCreateBitmap;
    }

    public static /* synthetic */ NnApiDelegate e(gj7 gj7Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return gj7Var.createNnApiDelegate(str);
    }

    private final void evaluateCandidate(c cVar, String str, wm6<? super c, ? super Double, u1h> wm6Var) {
        Object objM3125constructorimpl;
        double dDoubleValue;
        String str2;
        String str3;
        Object objM3125constructorimpl2;
        c cVar2 = c.CPU;
        Object objValueOf = Double.valueOf(Double.MAX_VALUE);
        if (cVar == cVar2) {
            try {
                lpd.a aVar = lpd.b;
                objM3125constructorimpl2 = lpd.m3125constructorimpl(Double.valueOf(measureCpuParallelTileMs(str)));
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl2 = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl2);
            if (thM3128exceptionOrNullimpl == null) {
                objValueOf = objM3125constructorimpl2;
            } else {
                Log.w(v, "基准测试 CPU 并行失败，跳过: " + thM3128exceptionOrNullimpl.getMessage());
            }
            dDoubleValue = ((Number) objValueOf).doubleValue();
        } else {
            try {
                lpd.a aVar3 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(Double.valueOf(measureDelegateTileMs(str, cVar)));
            } catch (Throwable th2) {
                lpd.a aVar4 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th2));
            }
            Throwable thM3128exceptionOrNullimpl2 = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl);
            if (thM3128exceptionOrNullimpl2 == null) {
                objValueOf = objM3125constructorimpl;
            } else {
                Log.w(v, "基准测试 " + cVar + " 失败，跳过: " + thM3128exceptionOrNullimpl2.getMessage());
            }
            dDoubleValue = ((Number) objValueOf).doubleValue();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("🏁 代理 ");
        sb.append(cVar);
        sb.append(" 等效单 tile 耗时: ");
        if (dDoubleValue == Double.MAX_VALUE) {
            str2 = "失败";
        } else {
            yjf yjfVar = yjf.a;
            str2 = String.format("%.1fms", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
            t08.checkNotNullExpressionValue(str2, "format(format, *args)");
        }
        sb.append(str2);
        if (cVar != c.CPU || dDoubleValue == Double.MAX_VALUE) {
            str3 = "";
        } else {
            str3 = " (实测 " + cpuParallelInstances() + " 路并行真实吞吐)";
        }
        sb.append(str3);
        Log.i(v, sb.toString());
        wm6Var.invoke(cVar, Double.valueOf(dDoubleValue));
    }

    private final Bitmap extractRelevantPortion(Bitmap bitmap, int i, int i2) {
        int i3 = i * 4;
        int i4 = i2 * 4;
        if (bitmap.getWidth() == i3 && bitmap.getHeight() == i4) {
            return bitmap;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, Math.min(i3, bitmap.getWidth()), Math.min(i4, bitmap.getHeight()));
        t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Bitmap f(gj7 gj7Var, Bitmap bitmap, int i, int i2, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            gm6Var = null;
        }
        return gj7Var.processTiledImage(bitmap, i, i2, gm6Var);
    }

    private final String gpuCacheDir() {
        File file = new File(this.a.getCacheDir(), "tflite_gpu_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        t08.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public static /* synthetic */ boolean initializeModel$default(gj7 gj7Var, String str, c cVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            cVar = c.GPU;
        }
        return gj7Var.initializeModel(str, cVar);
    }

    private final boolean isGpuDelegateSupported() {
        try {
            CompatibilityList compatibilityList = new CompatibilityList();
            boolean zIsDelegateSupportedOnThisDevice = compatibilityList.isDelegateSupportedOnThisDevice();
            compatibilityList.close();
            return zIsDelegateSupportedOnThisDevice;
        } catch (Throwable th) {
            Log.w(v, "⚠️ GPU 兼容性检测失败: " + th.getMessage());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0011  */
    private final boolean isKnownProblematicDevice() {
        String upperCase;
        String str = Build.MODEL;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            t08.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (upperCase == null) {
                upperCase = "";
            }
        } else {
            upperCase = "";
        }
        List listEmptyList = t82.emptyList();
        if ((listEmptyList instanceof Collection) && listEmptyList.isEmpty()) {
            return false;
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            if (zlf.contains$default((CharSequence) upperCase, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isNNAPISupported() {
        try {
            MappedByteBuffer mappedByteBufferLoadMappedFile = FileUtil.loadMappedFile(this.a, "real_esrgan_general_x4v3-real-esrgan-general-x4v3-w8a8.tflite");
            t08.checkNotNullExpressionValue(mappedByteBufferLoadMappedFile, "loadMappedFile(...)");
            Interpreter.Options options = new Interpreter.Options();
            options.setNumThreads(1);
            options.setUseNNAPI(true);
            new Interpreter(mappedByteBufferLoadMappedFile, options).close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean isQnnDelegateSupported() {
        boolean z2 = false;
        try {
            Class<?> cls = Class.forName("com.qualcomm.qti.QnnDelegate");
            Class<?> cls2 = Class.forName("com.qualcomm.qti.QnnDelegate$a");
            Method method = cls.getMethod("checkCapability", cls2);
            if (isQnnDelegateSupported$cap(cls2, this, method, "HTP_RUNTIME_QUANTIZED") || isQnnDelegateSupported$cap(cls2, this, method, "HTP_RUNTIME_FP16")) {
                Log.i(v, "🚀 检测到 QNN HTP 能力可用");
                z2 = true;
            } else if (isQnnDelegateSupported$cap(cls2, this, method, "DSP_RUNTIME")) {
                Log.i(v, "ℹ️ 设备仅支持旧版 QNN DSP（从 app 沙箱不安全），跳过 QNN，使用 NNAPI 即可经系统驱动用到 DSP");
            }
        } catch (ClassNotFoundException unused) {
        } catch (Throwable th) {
            Log.w(v, "⚠️ QNN 兼容性检测异常: " + th.getMessage());
        }
        return z2;
    }

    private static final boolean isQnnDelegateSupported$cap(Class<?> cls, gj7 gj7Var, Method method, String str) {
        Object obj;
        Object objM3125constructorimpl;
        t08.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out kotlin.Enum<*>>");
        Object[] enumConstants = cls.getEnumConstants();
        t08.checkNotNullExpressionValue(enumConstants, "getEnumConstants(...)");
        int length = enumConstants.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i];
            if (t08.areEqual(((Enum) obj).name(), str)) {
                break;
            }
            i++;
        }
        Enum r3 = (Enum) obj;
        if (r3 == null) {
            return false;
        }
        try {
            lpd.a aVar = lpd.b;
            Object objInvoke = method.invoke(null, r3);
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            objM3125constructorimpl = lpd.m3125constructorimpl(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        Boolean bool2 = Boolean.FALSE;
        if (lpd.m3131isFailureimpl(objM3125constructorimpl)) {
            objM3125constructorimpl = bool2;
        }
        return ((Boolean) objM3125constructorimpl).booleanValue();
    }

    private final String loadedModelToken() {
        String str = this.m;
        if (str == null && (str = this.i) == null) {
            str = "real_esrgan_general_x4v3-real-esrgan-general-x4v3-w8a8.tflite";
        }
        return new med("[^A-Za-z0-9_.-]").replace(str, j43.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b mainTileContext() {
        b bVar = this.p;
        if (bVar != null && bVar.getInterp() == this.b) {
            return bVar;
        }
        Interpreter interpreter = this.b;
        t08.checkNotNull(interpreter);
        b bVar2 = new b(this, interpreter, false);
        this.p = bVar2;
        return bVar2;
    }

    private final double measureCpuParallelTileMs(String str) throws IOException {
        MappedByteBuffer mappedByteBufferLoadMappedFile = FileUtil.loadMappedFile(this.a, str);
        t08.checkNotNullExpressionValue(mappedByteBufferLoadMappedFile, "loadMappedFile(...)");
        int iCpuParallelInstances = cpuParallelInstances();
        final int i = iCpuParallelInstances * 2;
        final ArrayList<Interpreter> arrayList = new ArrayList(iCpuParallelInstances);
        for (int i2 = 0; i2 < iCpuParallelInstances; i2++) {
            try {
                Interpreter.Options options = new Interpreter.Options();
                options.setNumThreads(1);
                options.setUseXNNPACK(true);
                arrayList.add(new Interpreter(mappedByteBufferLoadMappedFile, options));
            } catch (Throwable th) {
                for (Interpreter interpreter : arrayList) {
                    try {
                        lpd.a aVar = lpd.b;
                        interpreter.close();
                        lpd.m3125constructorimpl(u1h.a);
                    } catch (Throwable th2) {
                        lpd.a aVar2 = lpd.b;
                        lpd.m3125constructorimpl(opd.createFailure(th2));
                    }
                }
                throw th;
            }
        }
        int[] iArrShape = ((Interpreter) arrayList.get(0)).getInputTensor(0).shape();
        int[] iArrShape2 = ((Interpreter) arrayList.get(0)).getOutputTensor(0).shape();
        int i3 = iArrShape[1] * iArrShape[2] * iArrShape[3];
        int i4 = iArrShape2[0] * iArrShape2[1] * iArrShape2[2] * iArrShape2[3];
        final ByteBuffer[] byteBufferArr = new ByteBuffer[iCpuParallelInstances];
        for (int i5 = 0; i5 < iCpuParallelInstances; i5++) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
            for (int i6 = 0; i6 < i3; i6++) {
                byteBufferOrder.put((byte) (i6 & 255));
            }
            u1h u1hVar = u1h.a;
            byteBufferArr[i5] = byteBufferOrder;
        }
        final ByteBuffer[] byteBufferArr2 = new ByteBuffer[iCpuParallelInstances];
        for (int i7 = 0; i7 < iCpuParallelInstances; i7++) {
            byteBufferArr2[i7] = ByteBuffer.allocateDirect(i4).order(ByteOrder.nativeOrder());
        }
        for (int i8 = 0; i8 < iCpuParallelInstances; i8++) {
            byteBufferArr[i8].rewind();
            byteBufferArr2[i8].rewind();
            ((Interpreter) arrayList.get(i8)).run(byteBufferArr[i8], byteBufferArr2[i8]);
        }
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(iCpuParallelInstances);
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        long jNanoTime = System.nanoTime();
        lu7 lu7VarUntil = y6d.until(0, iCpuParallelInstances);
        ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil, 10));
        Iterator<Integer> it = lu7VarUntil.iterator();
        while (it.hasNext()) {
            final int iNextInt = ((ut7) it).nextInt();
            Iterator<Integer> it2 = it;
            ArrayList arrayList3 = arrayList2;
            arrayList3.add(new Callable() { // from class: ej7
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return gj7.measureCpuParallelTileMs$lambda$53$lambda$52(atomicInteger, i, byteBufferArr, iNextInt, byteBufferArr2, arrayList);
                }
            });
            arrayList2 = arrayList3;
            it = it2;
        }
        executorServiceNewFixedThreadPool.invokeAll(arrayList2);
        executorServiceNewFixedThreadPool.shutdown();
        double dNanoTime = ((System.nanoTime() - jNanoTime) / 1000000.0d) / ((double) i);
        for (Interpreter interpreter2 : arrayList) {
            try {
                lpd.a aVar3 = lpd.b;
                interpreter2.close();
                lpd.m3125constructorimpl(u1h.a);
            } catch (Throwable th3) {
                lpd.a aVar4 = lpd.b;
                lpd.m3125constructorimpl(opd.createFailure(th3));
            }
        }
        return dNanoTime;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h measureCpuParallelTileMs$lambda$53$lambda$52(AtomicInteger atomicInteger, int i, ByteBuffer[] byteBufferArr, int i2, ByteBuffer[] byteBufferArr2, ArrayList arrayList) {
        t08.checkNotNullParameter(atomicInteger, "$nextJob");
        t08.checkNotNullParameter(byteBufferArr, "$inputs");
        t08.checkNotNullParameter(byteBufferArr2, "$outputs");
        t08.checkNotNullParameter(arrayList, "$interps");
        while (atomicInteger.getAndIncrement() < i) {
            byteBufferArr[i2].rewind();
            byteBufferArr2[i2].rewind();
            ((Interpreter) arrayList.get(i2)).run(byteBufferArr[i2], byteBufferArr2[i2]);
        }
        return u1h.a;
    }

    private final double measureDelegateTileMs(String str, c cVar) throws Throwable {
        GpuDelegate gpuDelegateCreateGpuDelegate;
        Delegate delegate;
        Interpreter interpreter;
        MappedByteBuffer mappedByteBufferLoadMappedFile = FileUtil.loadMappedFile(this.a, str);
        t08.checkNotNullExpressionValue(mappedByteBufferLoadMappedFile, "loadMappedFile(...)");
        Interpreter.Options options = new Interpreter.Options();
        int i = e.a[cVar.ordinal()];
        double d2 = Double.MAX_VALUE;
        if (i != 1) {
            if (i == 2) {
                options.setNumThreads(2);
                options.setUseNNAPI(true);
            } else if (i != 3) {
                options.setNumThreads(4);
                options.setUseXNNPACK(true);
            } else {
                Delegate delegateCreateQnnDelegate = createQnnDelegate();
                if (delegateCreateQnnDelegate == null) {
                    return Double.MAX_VALUE;
                }
                options.addDelegate(delegateCreateQnnDelegate);
                options.setNumThreads(2);
                delegate = delegateCreateQnnDelegate;
                gpuDelegateCreateGpuDelegate = null;
            }
            gpuDelegateCreateGpuDelegate = null;
            delegate = null;
        } else {
            gpuDelegateCreateGpuDelegate = createGpuDelegate();
            if (gpuDelegateCreateGpuDelegate == null) {
                return Double.MAX_VALUE;
            }
            options.addDelegate((Delegate) gpuDelegateCreateGpuDelegate);
            options.setNumThreads(2);
            delegate = null;
        }
        try {
            interpreter = new Interpreter(mappedByteBufferLoadMappedFile, options);
            try {
                int[] iArrShape = interpreter.getInputTensor(0).shape();
                int[] iArrShape2 = interpreter.getOutputTensor(0).shape();
                int i2 = iArrShape[1] * iArrShape[2] * iArrShape[3];
                int i3 = iArrShape2[0] * iArrShape2[1] * iArrShape2[2] * iArrShape2[3];
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i2).order(ByteOrder.nativeOrder());
                ByteBuffer byteBufferOrder2 = ByteBuffer.allocateDirect(i3).order(ByteOrder.nativeOrder());
                for (int i4 = 0; i4 < i2; i4++) {
                    byteBufferOrder.put((byte) (i4 & 255));
                }
                byteBufferOrder.rewind();
                byteBufferOrder2.rewind();
                interpreter.run(byteBufferOrder, byteBufferOrder2);
                for (int i5 = 0; i5 < 2; i5++) {
                    byteBufferOrder.rewind();
                    byteBufferOrder2.rewind();
                    long jNanoTime = System.nanoTime();
                    interpreter.run(byteBufferOrder, byteBufferOrder2);
                    double dNanoTime = (System.nanoTime() - jNanoTime) / 1000000.0d;
                    if (dNanoTime < d2) {
                        d2 = dNanoTime;
                    }
                }
                interpreter.close();
                if (gpuDelegateCreateGpuDelegate != null) {
                    try {
                        gpuDelegateCreateGpuDelegate.close();
                    } catch (Throwable unused) {
                    }
                }
                if (delegate != null) {
                    try {
                        delegate.getClass().getMethod("close", null).invoke(delegate, null);
                    } catch (Throwable unused2) {
                    }
                }
                return d2;
            } catch (Throwable th) {
                th = th;
                if (interpreter != null) {
                    interpreter.close();
                }
                if (gpuDelegateCreateGpuDelegate != null) {
                    try {
                        gpuDelegateCreateGpuDelegate.close();
                    } catch (Throwable unused3) {
                    }
                }
                if (delegate == null) {
                    throw th;
                }
                try {
                    delegate.getClass().getMethod("close", null).invoke(delegate, null);
                    throw th;
                } catch (Throwable unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            interpreter = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object processImage$default(gj7 gj7Var, Bitmap bitmap, gm6 gm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 2) != 0) {
            gm6Var = null;
        }
        return gj7Var.processImage(bitmap, gm6Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap processTiledImage(final Bitmap bitmap, final int i, int i2, final gm6<? super Float, u1h> gm6Var) throws Throwable {
        List<b> listListOf;
        String str;
        Bitmap bitmap2;
        ExecutorService executorService;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width * 4, height * 4, Bitmap.Config.ARGB_8888);
        t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        final Canvas canvas = new Canvas(bitmapCreateBitmap);
        int i3 = i - 16;
        int iMax = Math.max(1, (((width - 16) + i3) - 1) / i3);
        int iMax2 = Math.max(1, (((height - 16) + i3) - 1) / i3);
        int i4 = iMax * iMax2;
        ArrayList<g> arrayList = new ArrayList(i4);
        for (int i5 = 0; i5 < iMax2; i5++) {
            for (int i6 = 0; i6 < iMax; i6++) {
                int iMax3 = Math.max(0, i6 * i3);
                int iMax4 = Math.max(0, i5 * i3);
                int iMin = Math.min(width, iMax3 + i) - iMax3;
                int iMin2 = Math.min(height, iMax4 + i) - iMax4;
                if (iMin >= 32 && iMin2 >= 32) {
                    arrayList.add(new g(i6, i5, iMax3, iMax4, iMin, iMin2));
                }
            }
        }
        String str2 = "处理" + iMax + 'x' + iMax2 + "个重叠瓦片（有效" + arrayList.size() + tqh.j + i4 + "），重叠=16px，图像" + width + 'x' + height + "，代理=" + this.c;
        String str3 = v;
        Log.i(v, str2);
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final int iCoerceAtLeast = y6d.coerceAtLeast(arrayList.size(), 1);
        if (this.c != c.CPU || (listListOf = acquireCpuTilePool()) == null) {
            listListOf = s82.listOf(mainTileContext());
        }
        if (listListOf.size() <= 1 || arrayList.size() <= 1) {
            str = v;
            bitmap2 = bitmapCreateBitmap;
            b bVarMainTileContext = (b) d92.firstOrNull((List) listListOf);
            if (bVarMainTileContext == null) {
                bVarMainTileContext = mainTileContext();
            }
            b bVar = bVarMainTileContext;
            for (g gVar : arrayList) {
                t08.checkNotNull(gVar);
                processTiledImage$runJob(bitmap, this, i, bitmap2, atomicInteger, gm6Var, iCoerceAtLeast, canvas, bVar, gVar);
            }
        } else {
            Log.i(v, "🧵 并行处理：" + listListOf.size() + " 个 worker（代理=" + this.c + "，含 CPU 辅助）处理 " + arrayList.size() + " 个 tile");
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(listListOf.size());
            try {
                AtomicInteger atomicInteger2 = new AtomicInteger(0);
                ArrayList arrayList2 = new ArrayList(listListOf.size());
                for (final b bVar2 : listListOf) {
                    final AtomicInteger atomicInteger3 = atomicInteger2;
                    final ArrayList arrayList3 = arrayList;
                    ArrayList arrayList4 = arrayList2;
                    AtomicInteger atomicInteger4 = atomicInteger2;
                    final Bitmap bitmap3 = bitmapCreateBitmap;
                    Bitmap bitmap4 = bitmapCreateBitmap;
                    executorService = executorServiceNewFixedThreadPool;
                    String str4 = str3;
                    ArrayList arrayList5 = arrayList;
                    try {
                        arrayList4.add(new Callable() { // from class: fj7
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return gj7.processTiledImage$lambda$31(atomicInteger3, arrayList3, bVar2, bitmap, this, i, bitmap3, atomicInteger, gm6Var, iCoerceAtLeast, canvas);
                            }
                        });
                        arrayList2 = arrayList4;
                        executorServiceNewFixedThreadPool = executorService;
                        atomicInteger2 = atomicInteger4;
                        arrayList = arrayList5;
                        str3 = str4;
                        bitmapCreateBitmap = bitmap4;
                    } catch (Throwable th) {
                        th = th;
                        executorService.shutdown();
                        throw th;
                    }
                }
                str = str3;
                bitmap2 = bitmapCreateBitmap;
                executorService = executorServiceNewFixedThreadPool;
                executorService.invokeAll(arrayList2);
                executorService.shutdown();
            } catch (Throwable th2) {
                th = th2;
                executorService = executorServiceNewFixedThreadPool;
            }
        }
        Log.i(str, "瓦片处理完成。输出尺寸: " + bitmap2.getWidth() + 'x' + bitmap2.getHeight());
        return bitmap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h processTiledImage$lambda$31(AtomicInteger atomicInteger, ArrayList arrayList, b bVar, Bitmap bitmap, gj7 gj7Var, int i, Bitmap bitmap2, AtomicInteger atomicInteger2, gm6 gm6Var, int i2, Canvas canvas) {
        t08.checkNotNullParameter(atomicInteger, "$nextJob");
        t08.checkNotNullParameter(arrayList, "$jobs");
        t08.checkNotNullParameter(bVar, "$ctx");
        t08.checkNotNullParameter(bitmap, "$bitmap");
        t08.checkNotNullParameter(gj7Var, "this$0");
        t08.checkNotNullParameter(bitmap2, "$outputBitmap");
        t08.checkNotNullParameter(atomicInteger2, "$processed");
        t08.checkNotNullParameter(canvas, "$outputCanvas");
        while (true) {
            int andIncrement = atomicInteger.getAndIncrement();
            if (andIncrement >= arrayList.size()) {
                return u1h.a;
            }
            Object obj = arrayList.get(andIncrement);
            t08.checkNotNullExpressionValue(obj, "get(...)");
            processTiledImage$runJob(bitmap, gj7Var, i, bitmap2, atomicInteger2, gm6Var, i2, canvas, bVar, (g) obj);
        }
    }

    private static final void processTiledImage$runJob(Bitmap bitmap, gj7 gj7Var, int i, Bitmap bitmap2, AtomicInteger atomicInteger, gm6<? super Float, u1h> gm6Var, int i2, Canvas canvas, b bVar, g gVar) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, gVar.getStartX(), gVar.getStartY(), gVar.getW(), gVar.getH());
        t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Bitmap bitmapCreatePaddedTile = gj7Var.createPaddedTile(bitmapCreateBitmap, i, i);
        Bitmap bitmapProcessTile = bVar.processTile(bitmapCreatePaddedTile, i, i);
        Bitmap bitmapExtractRelevantPortion = gj7Var.extractRelevantPortion(bitmapProcessTile, gVar.getW(), gVar.getH());
        float startX = gVar.getStartX() * 4;
        float startY = gVar.getStartY() * 4;
        synchronized (bitmap2) {
            canvas.drawBitmap(bitmapExtractRelevantPortion, startX, startY, (Paint) null);
            u1h u1hVar = u1h.a;
        }
        if (!t08.areEqual(bitmapCreateBitmap, bitmapCreatePaddedTile)) {
            bitmapCreateBitmap.recycle();
        }
        if (!t08.areEqual(bitmapCreatePaddedTile, bitmapProcessTile)) {
            bitmapCreatePaddedTile.recycle();
        }
        if (!t08.areEqual(bitmapExtractRelevantPortion, bitmapProcessTile)) {
            bitmapExtractRelevantPortion.recycle();
        }
        bitmapProcessTile.recycle();
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        if (gm6Var != null) {
            gm6Var.invoke(Float.valueOf(((iIncrementAndGet / i2) * 75.0f) + 25.0f));
        }
    }

    private final String qnnCacheDir() {
        File file = new File(this.a.getCacheDir(), "qnn_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        t08.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    private final c quickStartDelegate() {
        return (Build.VERSION.SDK_INT < 27 || isKnownProblematicDevice()) ? c.CPU : c.NNAPI;
    }

    private final c readCachedBestDelegate(String str) {
        Object objM3125constructorimpl;
        String string = this.a.getSharedPreferences("wq_upscaler_bench", 0).getString(benchCacheKey(str), null);
        if (string == null) {
            return null;
        }
        try {
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(c.valueOf(string));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        if (lpd.m3131isFailureimpl(objM3125constructorimpl)) {
            objM3125constructorimpl = null;
        }
        c cVar = (c) objM3125constructorimpl;
        if (cVar == null || cVar == c.AUTO) {
            return null;
        }
        return cVar;
    }

    private final void readOutputQuantizationParams() {
        try {
            Interpreter interpreter = this.b;
            Tensor outputTensor = interpreter != null ? interpreter.getOutputTensor(0) : null;
            Tensor.QuantizationParams quantizationParams = outputTensor != null ? outputTensor.quantizationParams() : null;
            if (quantizationParams == null || quantizationParams.getScale() <= 0.0f) {
                this.j = 0.0039215684f;
                this.k = 0;
                Log.w(v, "⚠️ 模型未提供有效量化参数，使用默认值: scale=" + this.j + ", zeroPoint=" + this.k);
                return;
            }
            this.j = quantizationParams.getScale();
            this.k = quantizationParams.getZeroPoint();
            Log.i(v, "📐 动态读取输出量化参数: scale=" + this.j + ", zeroPoint=" + this.k);
        } catch (Exception e2) {
            this.j = 0.0039215684f;
            this.k = 0;
            Log.w(v, "⚠️ 读取量化参数异常，使用默认值: " + e2.getMessage());
        }
    }

    private final void releaseTilePool() {
        List<b> list = this.n;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((b) it.next()).close();
            }
        }
        this.n = null;
        this.o = null;
    }

    private final c resolveDelegate(c cVar) {
        if (cVar == c.AUTO) {
            String str = this.i;
            if (str == null && (str = this.m) == null) {
                str = "real_esrgan_general_x4v3-real-esrgan-general-x4v3-w8a8.tflite";
            }
            cVar = readCachedBestDelegate(str);
            if (cVar == null) {
                cVar = this.b != null ? this.c : quickStartDelegate();
            }
        }
        if (cVar == c.QNN && !isQnnDelegateSupported()) {
            cVar = c.NNAPI;
        }
        if (cVar == c.GPU && !isGpuDelegateSupported()) {
            cVar = c.NNAPI;
        }
        return (cVar == c.NNAPI && isKnownProblematicDevice()) ? c.CPU : cVar;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0103 A[Catch: all -> 0x0047, TryCatch #4 {all -> 0x0047, blocks: (B:12:0x0037, B:15:0x003e, B:17:0x0042, B:20:0x004a, B:21:0x0055, B:23:0x005d, B:25:0x006f, B:26:0x0073, B:28:0x0079, B:30:0x007d, B:32:0x008e, B:42:0x00c6, B:45:0x00cf, B:51:0x00f6, B:54:0x00fd, B:92:0x01e5, B:56:0x0103, B:57:0x0107, B:59:0x010d, B:83:0x0174, B:85:0x017a, B:82:0x016a, B:91:0x01b2, B:90:0x01a9, B:50:0x00ec, B:41:0x00bc, B:11:0x002d, B:60:0x0114, B:64:0x0148, B:80:0x0166, B:81:0x0169, B:77:0x0163, B:61:0x0134, B:63:0x0145, B:75:0x015f, B:76:0x0162, B:3:0x000f, B:5:0x001d, B:9:0x0028, B:87:0x019d, B:47:0x00df, B:33:0x0091, B:35:0x00a9, B:39:0x00b3, B:38:0x00b0), top: B:99:0x000f, inners: #1, #2, #5, #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #4 {all -> 0x0047, blocks: (B:12:0x0037, B:15:0x003e, B:17:0x0042, B:20:0x004a, B:21:0x0055, B:23:0x005d, B:25:0x006f, B:26:0x0073, B:28:0x0079, B:30:0x007d, B:32:0x008e, B:42:0x00c6, B:45:0x00cf, B:51:0x00f6, B:54:0x00fd, B:92:0x01e5, B:56:0x0103, B:57:0x0107, B:59:0x010d, B:83:0x0174, B:85:0x017a, B:82:0x016a, B:91:0x01b2, B:90:0x01a9, B:50:0x00ec, B:41:0x00bc, B:11:0x002d, B:60:0x0114, B:64:0x0148, B:80:0x0166, B:81:0x0169, B:77:0x0163, B:61:0x0134, B:63:0x0145, B:75:0x015f, B:76:0x0162, B:3:0x000f, B:5:0x001d, B:9:0x0028, B:87:0x019d, B:47:0x00df, B:33:0x0091, B:35:0x00a9, B:39:0x00b3, B:38:0x00b0), top: B:99:0x000f, inners: #1, #2, #5, #7, #9 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x017a A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #4 {all -> 0x0047, blocks: (B:12:0x0037, B:15:0x003e, B:17:0x0042, B:20:0x004a, B:21:0x0055, B:23:0x005d, B:25:0x006f, B:26:0x0073, B:28:0x0079, B:30:0x007d, B:32:0x008e, B:42:0x00c6, B:45:0x00cf, B:51:0x00f6, B:54:0x00fd, B:92:0x01e5, B:56:0x0103, B:57:0x0107, B:59:0x010d, B:83:0x0174, B:85:0x017a, B:82:0x016a, B:91:0x01b2, B:90:0x01a9, B:50:0x00ec, B:41:0x00bc, B:11:0x002d, B:60:0x0114, B:64:0x0148, B:80:0x0166, B:81:0x0169, B:77:0x0163, B:61:0x0134, B:63:0x0145, B:75:0x015f, B:76:0x0162, B:3:0x000f, B:5:0x001d, B:9:0x0028, B:87:0x019d, B:47:0x00df, B:33:0x0091, B:35:0x00a9, B:39:0x00b3, B:38:0x00b0), top: B:99:0x000f, inners: #1, #2, #5, #7, #9 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x017a, please report this as an issue */
    private final String resolveQnnBackendDir() {
        Object objM3125constructorimpl;
        ArrayList<String> arrayList;
        Iterator it;
        int i;
        Object objM3125constructorimpl2;
        Object objM3125constructorimpl3;
        Object objM3125constructorimpl4;
        Throwable thM3128exceptionOrNullimpl;
        InputStream inputStreamOpen;
        FileOutputStream fileOutputStream;
        List list;
        String str = this.a.getApplicationInfo().nativeLibraryDir;
        try {
            try {
                lpd.a aVar = lpd.b;
                String[] list2 = this.a.getAssets().list("qnn_htp");
                if (list2 != null) {
                    t08.checkNotNull(list2);
                    list = a80.toList(list2);
                } else {
                    list = null;
                }
                objM3125constructorimpl = lpd.m3125constructorimpl(list);
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    String str2 = (String) next;
                    t08.checkNotNull(str2);
                    if (ulf.endsWith$default(str2, ".so", false, 2, null)) {
                        arrayList.add(next);
                    }
                }
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            if (lpd.m3131isFailureimpl(objM3125constructorimpl)) {
                objM3125constructorimpl = null;
            }
            List listEmptyList = (List) objM3125constructorimpl;
            if (listEmptyList == null) {
                listEmptyList = t82.emptyList();
            }
            arrayList = new ArrayList();
            it = listEmptyList.iterator();
            if (arrayList.isEmpty()) {
                t08.checkNotNull(str);
                return str;
            }
            File file = new File(this.a.getFilesDir(), "qnn_htp");
            if (!file.exists()) {
                file.mkdirs();
            }
            try {
                lpd.a aVar3 = lpd.b;
                PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
                objM3125constructorimpl2 = lpd.m3125constructorimpl(String.valueOf(Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode));
            } catch (Throwable th2) {
                lpd.a aVar4 = lpd.b;
                objM3125constructorimpl2 = lpd.m3125constructorimpl(opd.createFailure(th2));
            }
            if (lpd.m3131isFailureimpl(objM3125constructorimpl2)) {
                objM3125constructorimpl2 = u33.l;
            }
            String str3 = (String) objM3125constructorimpl2;
            File file2 = new File(file, ".version");
            if (file2.exists()) {
                try {
                    lpd.a aVar5 = lpd.b;
                    objM3125constructorimpl3 = lpd.m3125constructorimpl(kj5.readText$default(file2, null, 1, null));
                } catch (Throwable th3) {
                    lpd.a aVar6 = lpd.b;
                    objM3125constructorimpl3 = lpd.m3125constructorimpl(opd.createFailure(th3));
                }
                if (lpd.m3131isFailureimpl(objM3125constructorimpl3)) {
                    objM3125constructorimpl3 = null;
                }
                if (!t08.areEqual(objM3125constructorimpl3, str3)) {
                    for (String str4 : arrayList) {
                        try {
                            lpd.a aVar7 = lpd.b;
                            inputStreamOpen = this.a.getAssets().open("qnn_htp" + tqh.j + str4);
                            try {
                                fileOutputStream = new FileOutputStream(new File(file, str4));
                                try {
                                    t08.checkNotNull(inputStreamOpen);
                                    long jCopyTo$default = ti1.copyTo$default(inputStreamOpen, fileOutputStream, i, 2, null);
                                    g32.closeFinally(fileOutputStream, null);
                                    g32.closeFinally(inputStreamOpen, null);
                                    objM3125constructorimpl4 = lpd.m3125constructorimpl(Long.valueOf(jCopyTo$default));
                                    thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl4);
                                    if (thM3128exceptionOrNullimpl != null) {
                                        Log.w(v, "解压 QNN 后端库失败: " + str4 + ": " + thM3128exceptionOrNullimpl.getMessage());
                                    }
                                    i = 0;
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        g32.closeFinally(fileOutputStream, th4);
                                        throw th5;
                                    }
                                }
                            } catch (Throwable th6) {
                                try {
                                    throw th6;
                                } catch (Throwable th7) {
                                    g32.closeFinally(inputStreamOpen, th6);
                                    throw th7;
                                }
                            }
                        } catch (Throwable th8) {
                            lpd.a aVar8 = lpd.b;
                            objM3125constructorimpl4 = lpd.m3125constructorimpl(opd.createFailure(th8));
                            thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl4);
                            if (thM3128exceptionOrNullimpl != null) {
                                Log.w(v, "解压 QNN 后端库失败: " + str4 + ": " + thM3128exceptionOrNullimpl.getMessage());
                            }
                            i = 0;
                        }
                    }
                    try {
                        lpd.a aVar9 = lpd.b;
                        kj5.writeText$default(file2, str3, null, 2, null);
                        lpd.m3125constructorimpl(u1h.a);
                    } catch (Throwable th9) {
                        lpd.a aVar10 = lpd.b;
                        lpd.m3125constructorimpl(opd.createFailure(th9));
                    }
                    Log.i(v, "QNN 后端库已解压到 " + file.getAbsolutePath() + (char) 65288 + arrayList.size() + " 个库, ver=" + str3 + (char) 65289);
                }
            } else {
                while (r12.hasNext()) {
                    lpd.a aVar11 = lpd.b;
                    inputStreamOpen = this.a.getAssets().open("qnn_htp" + tqh.j + str4);
                    fileOutputStream = new FileOutputStream(new File(file, str4));
                    t08.checkNotNull(inputStreamOpen);
                    long jCopyTo$default2 = ti1.copyTo$default(inputStreamOpen, fileOutputStream, i, 2, null);
                    g32.closeFinally(fileOutputStream, null);
                    g32.closeFinally(inputStreamOpen, null);
                    objM3125constructorimpl4 = lpd.m3125constructorimpl(Long.valueOf(jCopyTo$default2));
                    thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(objM3125constructorimpl4);
                    if (thM3128exceptionOrNullimpl != null) {
                        Log.w(v, "解压 QNN 后端库失败: " + str4 + ": " + thM3128exceptionOrNullimpl.getMessage());
                    }
                    i = 0;
                }
                lpd.a aVar12 = lpd.b;
                kj5.writeText$default(file2, str3, null, 2, null);
                lpd.m3125constructorimpl(u1h.a);
                Log.i(v, "QNN 后端库已解压到 " + file.getAbsolutePath() + (char) 65288 + arrayList.size() + " 个库, ver=" + str3 + (char) 65289);
            }
            String absolutePath = file.getAbsolutePath();
            t08.checkNotNull(absolutePath);
            return absolutePath;
        } catch (Throwable th10) {
            Log.w(v, "解析 QNN 后端目录失败，回退 nativeLibraryDir: " + th10.getMessage());
            t08.checkNotNull(str);
            return str;
        }
    }

    private final void scheduleBackgroundBenchmark(final String str) {
        if (this.t) {
            return;
        }
        this.t = true;
        Thread thread = new Thread(new Runnable() { // from class: dj7
            @Override // java.lang.Runnable
            public final void run() {
                gj7.scheduleBackgroundBenchmark$lambda$38(this.a, str);
            }
        });
        thread.setDaemon(true);
        thread.setName("wq-bench");
        thread.setPriority(1);
        thread.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleBackgroundBenchmark$lambda$38(gj7 gj7Var, String str) {
        t08.checkNotNullParameter(gj7Var, "this$0");
        t08.checkNotNullParameter(str, "$modelPath");
        try {
            Log.i(v, "🧪 后台开始基准测试（不阻塞 UI），完成后写入缓存，下次启动生效");
            gj7Var.benchmarkBestDelegate(str, true);
        } catch (Throwable th) {
            Log.w(v, "后台基准测试异常: " + th.getMessage());
        }
    }

    private final boolean testNnapiQuality() {
        boolean z2;
        boolean z3;
        if (this.d) {
            return this.e;
        }
        try {
            Log.i(v, "🔬 开始NNAPI质量测试...");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888);
            t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            for (int i = 0; i < 128; i++) {
                for (int i2 = 0; i2 < 128; i2++) {
                    int i3 = ((i2 + i) / 2) % 256;
                    paint.setColor(Color.rgb(i3, i3, i3));
                    canvas.drawPoint(i2, i, paint);
                }
            }
            TensorImage tensorImageProcess = new ImageProcessor.Builder().add((ImageOperator) new ResizeOp(128, 128, ResizeOp.ResizeMethod.BILINEAR)).add((TensorOperator) new NormalizeOp(0.0f, 255.0f)).build().process(TensorImage.fromBitmap(bitmapCreateBitmap));
            Interpreter interpreter = this.b;
            t08.checkNotNull(interpreter);
            int[] iArrShape = interpreter.getOutputTensor(0).shape();
            t08.checkNotNull(iArrShape);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iArrShape[0] * iArrShape[1] * iArrShape[2] * iArrShape[3]);
            Interpreter interpreter2 = this.b;
            t08.checkNotNull(interpreter2);
            int[] iArrShape2 = interpreter2.getInputTensor(0).shape();
            int i4 = iArrShape2[1] * iArrShape2[2] * iArrShape2[3];
            ByteBuffer byteBufferOrder = tensorImageProcess.getBuffer().asReadOnlyBuffer().order(ByteOrder.nativeOrder());
            byteBufferOrder.rewind();
            FloatBuffer floatBufferAsFloatBuffer = byteBufferOrder.asFloatBuffer();
            int iRemaining = floatBufferAsFloatBuffer.remaining();
            float[] fArr = new float[iRemaining];
            floatBufferAsFloatBuffer.get(fArr);
            byte[] bArr = new byte[i4];
            int iMin = Math.min(iRemaining, i4);
            for (int i5 = 0; i5 < iMin; i5++) {
                bArr[i5] = (byte) y6d.coerceIn((int) (y6d.coerceIn(fArr[i5], 0.0f, 1.0f) * 255.0f), 0, 255);
            }
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i4);
            byteBufferAllocateDirect.put(bArr);
            byteBufferAllocateDirect.rewind();
            Interpreter interpreter3 = this.b;
            if (interpreter3 != null) {
                interpreter3.run(byteBufferAllocateDirect, byteBufferAllocate);
            }
            byteBufferAllocate.rewind();
            int iRemaining2 = byteBufferAllocate.remaining();
            byte[] bArr2 = new byte[iRemaining2];
            byteBufferAllocate.get(bArr2);
            int i6 = 0;
            for (int i7 = 0; i7 < iRemaining2; i7++) {
                if ((bArr2[i7] & 255) != 0) {
                    i6++;
                }
            }
            float f2 = (i6 / iRemaining2) * 100;
            ArrayList arrayList = new ArrayList(iRemaining2);
            for (int i8 = 0; i8 < iRemaining2; i8++) {
                arrayList.add(Float.valueOf(bArr2[i8] & 255));
            }
            float fAverageOfFloat = (float) d92.averageOfFloat(arrayList);
            ArrayList arrayList2 = new ArrayList(u82.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                float fFloatValue = ((Number) it.next()).floatValue() - fAverageOfFloat;
                arrayList2.add(Float.valueOf(fFloatValue * fFloatValue));
            }
            double dSqrt = Math.sqrt(d92.averageOfFloat(arrayList2));
            StringBuilder sb = new StringBuilder();
            sb.append("📊 NNAPI测试结果 - 非零像素: ");
            yjf yjfVar = yjf.a;
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
            t08.checkNotNullExpressionValue(str, "format(format, *args)");
            sb.append(str);
            sb.append("%, 标准差: ");
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dSqrt)}, 1));
            t08.checkNotNullExpressionValue(str2, "format(format, *args)");
            sb.append(str2);
            Log.i(v, sb.toString());
            if (f2 <= 50.0f || dSqrt <= 10.0d) {
                z2 = false;
                z3 = true;
            } else {
                z3 = true;
                z2 = true;
            }
            this.d = z3;
            this.e = z2;
            if (z2) {
                Log.i(v, "✅ NNAPI质量测试通过，输出有效");
            } else {
                Log.w(v, "⚠️ NNAPI质量测试失败，输出无效或质量差");
            }
            return z2;
        } catch (Exception e2) {
            Log.e(v, "❌ NNAPI质量测试异常: " + e2.getMessage(), e2);
            this.d = true;
            this.e = false;
            return false;
        }
    }

    public final void cleanup() {
        releaseTilePool();
        this.p = null;
        Interpreter interpreter = this.b;
        if (interpreter != null) {
            interpreter.close();
        }
        this.b = null;
        closeGpuDelegateIfNeeded();
        closeQnnDelegateIfNeeded();
        closeNnApiDelegateIfNeeded();
        this.l = null;
        this.i = null;
        this.q = null;
    }

    @dza
    public final List<c> getAvailableDelegates() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.CPU);
        if (Build.VERSION.SDK_INT >= 27 && isNNAPISupported()) {
            arrayList.add(c.NNAPI);
        }
        if (isGpuDelegateSupported()) {
            arrayList.add(c.GPU);
        }
        return arrayList;
    }

    public final boolean initializeModel(@k1b String str, @dza c cVar) {
        String string;
        String string2;
        Tensor outputTensor;
        Tensor inputTensor;
        t08.checkNotNullParameter(cVar, "delegate");
        if (str == null) {
            str = "real_esrgan_general_x4v3-real-esrgan-general-x4v3-w8a8.tflite";
        }
        if (this.b != null && t08.areEqual(this.i, str) && this.c == resolveDelegate(cVar)) {
            Log.i(v, "♻️ 复用已加载的模型（" + str + " / " + this.c + "），跳过重复初始化");
            return true;
        }
        Interpreter interpreter = this.b;
        if (interpreter != null) {
            interpreter.close();
        }
        closeGpuDelegateIfNeeded();
        closeQnnDelegateIfNeeded();
        closeNnApiDelegateIfNeeded();
        this.d = false;
        this.e = false;
        this.i = null;
        this.m = str;
        try {
            MappedByteBuffer mappedByteBufferLoadMappedFile = FileUtil.loadMappedFile(this.a, str);
            t08.checkNotNullExpressionValue(mappedByteBufferLoadMappedFile, "loadMappedFile(...)");
            this.l = mappedByteBufferLoadMappedFile;
            Log.i(v, "成功创建TFLite缓冲区，模型: " + str);
            Log.i(v, "设备信息: " + Build.MANUFACTURER + ' ' + Build.MODEL + ", Android " + Build.VERSION.RELEASE);
            StringBuilder sb = new StringBuilder();
            sb.append("请求的代理类型: ");
            sb.append(cVar);
            Log.i(v, sb.toString());
            if (cVar == c.AUTO) {
                cVar = readCachedBestDelegate(str);
                if (cVar != null) {
                    Log.i(v, "🤖 AUTO 使用已缓存最优代理: " + cVar);
                } else {
                    cVar = quickStartDelegate();
                    Log.i(v, "🤖 AUTO 首启：先用快速代理 " + cVar + " 即时启动，后台异步基准测试最优代理");
                    scheduleBackgroundBenchmark(str);
                }
            }
            if (cVar == c.QNN && !isQnnDelegateSupported()) {
                Log.w(v, "⚠️ 当前设备/环境不支持 QNN，自动降级为 NNAPI");
                cVar = c.NNAPI;
            }
            if (cVar == c.GPU && !isGpuDelegateSupported()) {
                Log.w(v, "⚠️ 当前设备不支持 TFLite GPU 加速，自动降级为 NNAPI");
                cVar = c.NNAPI;
            }
            c cVar2 = c.NNAPI;
            if (cVar == cVar2 && isKnownProblematicDevice()) {
                Log.w(v, "⚠️ 检测到已知NNAPI问题设备，自动切换到CPU模式");
                cVar = c.CPU;
            }
            Interpreter.Options optionsBuildInterpreterOptions = buildInterpreterOptions(cVar);
            try {
                this.c = cVar;
                this.b = new Interpreter(mappedByteBufferLoadMappedFile, optionsBuildInterpreterOptions);
                Log.i(v, "✅ 成功初始化TFLite解释器，使用代理: " + cVar);
                Interpreter interpreter2 = this.b;
                int[] iArrShape = (interpreter2 == null || (inputTensor = interpreter2.getInputTensor(0)) == null) ? null : inputTensor.shape();
                Interpreter interpreter3 = this.b;
                int[] iArrShape2 = (interpreter3 == null || (outputTensor = interpreter3.getOutputTensor(0)) == null) ? null : outputTensor.shape();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("模型输入形状: ");
                if (iArrShape != null) {
                    string = Arrays.toString(iArrShape);
                    t08.checkNotNullExpressionValue(string, "toString(this)");
                } else {
                    string = null;
                }
                sb2.append(string);
                sb2.append(", 输出形状: ");
                if (iArrShape2 != null) {
                    string2 = Arrays.toString(iArrShape2);
                    t08.checkNotNullExpressionValue(string2, "toString(this)");
                } else {
                    string2 = null;
                }
                sb2.append(string2);
                Log.i(v, sb2.toString());
                if (cVar == cVar2 && !testNnapiQuality()) {
                    Log.w(v, "⚠️ NNAPI质量测试失败，自动回退到CPU模式");
                    Interpreter interpreter4 = this.b;
                    if (interpreter4 != null) {
                        interpreter4.close();
                    }
                    c cVar3 = c.CPU;
                    this.c = cVar3;
                    this.b = new Interpreter(mappedByteBufferLoadMappedFile, buildInterpreterOptions(cVar3));
                    Log.i(v, "✅ 成功回退到CPU模式");
                }
            } catch (Exception e2) {
                Log.e(v, "❌ 使用代理 " + cVar + " 初始化失败: " + e2.getMessage(), e2);
                int i = e.a[cVar.ordinal()];
                if (i == 1) {
                    Log.w(v, "⚠️ GPU 初始化失败，尝试回退到 NNAPI");
                    closeGpuDelegateIfNeeded();
                    try {
                        c cVar4 = c.NNAPI;
                        this.c = cVar4;
                        this.b = new Interpreter(mappedByteBufferLoadMappedFile, buildInterpreterOptions(cVar4));
                        Log.i(v, "✅ 成功回退到 NNAPI 模式");
                        if (!testNnapiQuality()) {
                            Log.w(v, "⚠️ NNAPI质量测试失败，再回退到 CPU");
                            Interpreter interpreter5 = this.b;
                            if (interpreter5 != null) {
                                interpreter5.close();
                            }
                            c cVar5 = c.CPU;
                            this.c = cVar5;
                            this.b = new Interpreter(mappedByteBufferLoadMappedFile, buildInterpreterOptions(cVar5));
                            Log.i(v, "✅ 成功回退到 CPU 模式");
                        }
                    } catch (Exception e3) {
                        Log.w(v, "⚠️ NNAPI 也失败，最终回退到 CPU: " + e3.getMessage());
                        c cVar6 = c.CPU;
                        this.c = cVar6;
                        this.b = new Interpreter(mappedByteBufferLoadMappedFile, buildInterpreterOptions(cVar6));
                        Log.i(v, "✅ 成功回退到 CPU 模式");
                    }
                } else {
                    if (i != 2) {
                        throw e2;
                    }
                    Log.w(v, "⚠️ NNAPI不支持或初始化失败，尝试回退到CPU模式");
                    c cVar7 = c.CPU;
                    this.c = cVar7;
                    this.b = new Interpreter(mappedByteBufferLoadMappedFile, buildInterpreterOptions(cVar7));
                    Log.i(v, "✅ 成功回退到CPU模式");
                }
            }
            readOutputQuantizationParams();
            dequantLut();
            releaseTilePool();
            this.p = null;
            this.i = str;
            return true;
        } catch (Exception e4) {
            Log.e(v, "❌ TensorFlow Lite初始化完全失败: " + e4.getMessage(), e4);
            return false;
        }
    }

    @k1b
    public final Object processImage(@dza Bitmap bitmap, @k1b gm6<? super Float, u1h> gm6Var, @dza uy2<? super d> uy2Var) {
        return this.b == null ? new d(null, 0L, "模型未初始化") : mf1.withContext(g84.getIO(), new f(bitmap, gm6Var, null), uy2Var);
    }

    @k1b
    public final Bitmap resizeTo512(@dza Bitmap bitmap) {
        t08.checkNotNullParameter(bitmap, "bitmap");
        try {
            if (bitmap.getWidth() <= 512) {
                return null;
            }
            return Bitmap.createScaledBitmap(bitmap, 512, (int) (512 * (bitmap.getHeight() / bitmap.getWidth())), true);
        } catch (Exception e2) {
            Log.e(v, "调整图像尺寸失败", e2);
            return null;
        }
    }

    @k1b
    public final Bitmap resizeUpscaledImage(@dza Bitmap bitmap, int i, int i2) {
        t08.checkNotNullParameter(bitmap, "upscaledBitmap");
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Log.i(v, "恢复图像尺寸：从" + width + 'x' + height + (char) 21040 + i + 'x' + i2);
            if (width == i && height == i2) {
                Log.i(v, "尺寸已匹配，无需调整");
                return bitmap;
            }
            if (i <= width && i2 <= height) {
                Log.i(v, "使用高质量多步降采样算法");
                Bitmap bitmap2 = bitmap;
                while (true) {
                    if (width <= i && height <= i2) {
                        break;
                    }
                    int iMax = width > i ? Math.max(i, (int) (((double) width) * 0.5d)) : width;
                    int iMax2 = height > i2 ? Math.max(i2, (int) (((double) height) * 0.5d)) : height;
                    StringBuilder sb = new StringBuilder();
                    sb.append("降采样步骤: ");
                    sb.append(width);
                    sb.append('x');
                    sb.append(height);
                    sb.append(" -> ");
                    sb.append(iMax);
                    sb.append('x');
                    sb.append(iMax2);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMax, iMax2, Bitmap.Config.ARGB_8888);
                    t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    Paint paint = new Paint();
                    paint.setFilterBitmap(true);
                    paint.setAntiAlias(true);
                    paint.setDither(false);
                    canvas.drawBitmap(bitmap2, new Rect(0, 0, width, height), new Rect(0, 0, iMax, iMax2), paint);
                    if (!t08.areEqual(bitmap2, bitmap)) {
                        bitmap2.recycle();
                    }
                    if (iMax == i && iMax2 == i2) {
                        height = iMax2;
                        bitmap2 = bitmapCreateBitmap;
                        width = iMax;
                        break;
                    }
                    height = iMax2;
                    bitmap2 = bitmapCreateBitmap;
                    width = iMax;
                }
                if (width != i || height != i2) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("最后微调: ");
                    sb2.append(width);
                    sb2.append('x');
                    sb2.append(height);
                    sb2.append(" -> ");
                    sb2.append(i);
                    sb2.append('x');
                    sb2.append(i2);
                    Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    t08.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
                    Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                    Paint paint2 = new Paint();
                    paint2.setFilterBitmap(true);
                    paint2.setAntiAlias(true);
                    paint2.setDither(false);
                    canvas2.drawBitmap(bitmap2, new Rect(0, 0, width, height), new Rect(0, 0, i, i2), paint2);
                    if (!t08.areEqual(bitmap2, bitmap)) {
                        bitmap2.recycle();
                    }
                    bitmap2 = bitmapCreateBitmap2;
                }
                Log.i(v, "✅ 高质量降采样完成: " + i + 'x' + i2);
                return bitmap2;
            }
            Log.i(v, "执行放大操作（不推荐，可能降低质量）");
            return Bitmap.createScaledBitmap(bitmap, i, i2, true);
        } catch (Exception e2) {
            Log.e(v, "调整放大图像尺寸失败", e2);
            return null;
        }
    }
}
