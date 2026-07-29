package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import androidx.media3.exoplayer.s;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class p11 extends qwe<ak3, si7, zf7> implements yf7 {

    @l1b
    public final Context o;

    @l1b
    public final b p;
    public final int q;

    public class a extends si7 {
        public a() {
        }

        @Override // defpackage.bk3
        public void release() {
            p11.this.g(this);
        }
    }

    @Deprecated
    @mkh
    public interface b {
        Bitmap decode(byte[] bArr, int i) throws zf7;
    }

    public static final class c implements yf7.a {

        @l1b
        public final Context b;

        @l1b
        public final b c;
        public int d;

        @Deprecated
        public c() {
            this(null, null);
        }

        @vn1
        public c setMaxOutputSize(int i) {
            r80.checkArgument(i == -1 || i > 0);
            this.d = i;
            return this;
        }

        @Override // yf7.a
        public int supportsFormat(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str == null || !hfa.isImage(str)) {
                return s.create(0);
            }
            return x8h.isBitmapFactorySupportedMimeType(aVar.o) ? s.create(4) : s.create(1);
        }

        public c(Context context) {
            this(context, null);
        }

        @Override // yf7.a
        public p11 createImageDecoder() {
            return new p11(this.b, this.c, this.d, null);
        }

        @Deprecated
        public c(b bVar) {
            this(null, bVar);
        }

        private c(@l1b Context context, @l1b b bVar) {
            this.b = context;
            this.c = bVar;
            this.d = -1;
        }
    }

    public /* synthetic */ p11(Context context, b bVar, int i, a aVar) {
        this(context, bVar, i);
    }

    @Override // defpackage.qwe
    public ak3 b() {
        return new ak3(1);
    }

    @Override // defpackage.qwe, defpackage.wj3
    @l1b
    public /* bridge */ /* synthetic */ si7 dequeueOutputBuffer() throws zf7 {
        return (si7) super.dequeueOutputBuffer();
    }

    @Override // defpackage.wj3
    public String getName() {
        return "BitmapFactoryImageDecoder";
    }

    @Override // defpackage.qwe
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public si7 c() {
        return new a();
    }

    @Override // defpackage.qwe
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public zf7 d(Throwable th) {
        return new zf7("Unexpected decode error", th);
    }

    @Override // defpackage.qwe
    @l1b
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public zf7 e(ak3 ak3Var, si7 si7Var, boolean z) {
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(ak3Var.d);
        r80.checkState(byteBuffer.hasArray());
        r80.checkArgument(byteBuffer.arrayOffset() == 0);
        b bVar = this.p;
        if (bVar != null) {
            try {
                si7Var.e = bVar.decode(byteBuffer.array(), byteBuffer.remaining());
            } catch (zf7 e) {
                return e;
            }
        } else {
            try {
                int iMax = this.q;
                if (iMax == -1) {
                    Context context = this.o;
                    if (context != null) {
                        Point currentDisplayModeSize = x8h.getCurrentDisplayModeSize(context);
                        int i = currentDisplayModeSize.x;
                        int i2 = currentDisplayModeSize.y;
                        androidx.media3.common.a aVar = ak3Var.b;
                        if (aVar != null) {
                            int i3 = aVar.N;
                            if (i3 != -1) {
                                i *= i3;
                            }
                            int i4 = aVar.O;
                            if (i4 != -1) {
                                i2 *= i4;
                            }
                        }
                        iMax = (Math.max(i, i2) * 2) - 1;
                    } else {
                        iMax = 4096;
                    }
                }
                si7Var.e = i21.decode(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            } catch (b1c e2) {
                return new zf7("Could not decode image data with BitmapFactory.", e2);
            } catch (IOException e3) {
                return new zf7(e3);
            }
        }
        si7Var.b = ak3Var.f;
        return null;
    }

    private p11(@l1b Context context, @l1b b bVar, int i) {
        super(new ak3[1], new si7[1]);
        this.o = context;
        this.p = bVar;
        this.q = i;
    }
}
