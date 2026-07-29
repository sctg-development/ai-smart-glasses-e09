package defpackage;

import android.graphics.Bitmap;
import androidx.media3.exoplayer.c;
import androidx.media3.exoplayer.image.ImageOutput;
import androidx.media3.exoplayer.s;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class wi7 extends c {
    public static final String B1 = "ImageRenderer";
    public static final int C1 = 0;
    public static final int D1 = 2;
    public static final int E1 = 3;
    public static final long F1 = 30000;
    public boolean A1;
    public final yf7.a h1;
    public final ak3 i1;
    public final ArrayDeque<a> j1;
    public boolean k1;
    public boolean l1;
    public a m1;
    public long n1;
    public long o1;
    public int p1;
    public int q1;

    @l1b
    public androidx.media3.common.a r1;

    @l1b
    public yf7 s1;

    @l1b
    public ak3 t1;
    public ImageOutput u1;

    @l1b
    public Bitmap v1;
    public boolean w1;

    @l1b
    public b x1;

    @l1b
    public b y1;
    public int z1;

    public static final class a {
        public static final a c = new a(ij1.b, ij1.b);
        public final long a;
        public final long b;

        public a(long j, long j2) {
            this.a = j;
            this.b = j2;
        }
    }

    public static class b {
        public final int a;
        public final long b;
        public Bitmap c;

        public b(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public long getPresentationTimeUs() {
            return this.b;
        }

        @l1b
        public Bitmap getTileBitmap() {
            return this.c;
        }

        public int getTileIndex() {
            return this.a;
        }

        public boolean hasTileBitmap() {
            return this.c != null;
        }

        public void setTileBitmap(Bitmap bitmap) {
            this.c = bitmap;
        }
    }

    public wi7(yf7.a aVar, @l1b ImageOutput imageOutput) {
        super(4);
        this.h1 = aVar;
        this.u1 = getImageOutput(imageOutput);
        this.i1 = ak3.newNoDataInstance();
        this.m1 = a.c;
        this.j1 = new ArrayDeque<>();
        this.o1 = ij1.b;
        this.n1 = ij1.b;
        this.p1 = 0;
        this.q1 = 1;
    }

    private boolean canCreateDecoderForFormat(androidx.media3.common.a aVar) {
        int iSupportsFormat = this.h1.supportsFormat(aVar);
        return iSupportsFormat == s.create(4) || iSupportsFormat == s.create(3);
    }

    private Bitmap cropTileFromImageGrid(int i) {
        r80.checkStateNotNull(this.v1);
        int width = this.v1.getWidth() / ((androidx.media3.common.a) r80.checkStateNotNull(this.r1)).N;
        int height = this.v1.getHeight() / ((androidx.media3.common.a) r80.checkStateNotNull(this.r1)).O;
        int i2 = this.r1.N;
        return Bitmap.createBitmap(this.v1, (i % i2) * width, (i / i2) * height, width, height);
    }

    private boolean drainOutput(long j, long j2) throws p15, zf7 {
        if (this.v1 != null && this.x1 == null) {
            return false;
        }
        if (this.q1 == 0 && getState() != 2) {
            return false;
        }
        if (this.v1 == null) {
            r80.checkStateNotNull(this.s1);
            si7 si7VarDequeueOutputBuffer = this.s1.dequeueOutputBuffer();
            if (si7VarDequeueOutputBuffer == null) {
                return false;
            }
            if (((si7) r80.checkStateNotNull(si7VarDequeueOutputBuffer)).isEndOfStream()) {
                if (this.p1 == 3) {
                    releaseDecoderResources();
                    r80.checkStateNotNull(this.r1);
                    maybeInitCodec();
                } else {
                    ((si7) r80.checkStateNotNull(si7VarDequeueOutputBuffer)).release();
                    if (this.j1.isEmpty()) {
                        this.l1 = true;
                    }
                }
                return false;
            }
            r80.checkStateNotNull(si7VarDequeueOutputBuffer.e, "Non-EOS buffer came back from the decoder without bitmap.");
            this.v1 = si7VarDequeueOutputBuffer.e;
            ((si7) r80.checkStateNotNull(si7VarDequeueOutputBuffer)).release();
        }
        if (!this.w1 || this.v1 == null || this.x1 == null) {
            return false;
        }
        r80.checkStateNotNull(this.r1);
        androidx.media3.common.a aVar = this.r1;
        int i = aVar.N;
        boolean z = ((i == 1 && aVar.O == 1) || i == -1 || aVar.O == -1) ? false : true;
        if (!this.x1.hasTileBitmap()) {
            b bVar = this.x1;
            bVar.setTileBitmap(z ? cropTileFromImageGrid(bVar.getTileIndex()) : (Bitmap) r80.checkStateNotNull(this.v1));
        }
        if (!B(j, j2, (Bitmap) r80.checkStateNotNull(this.x1.getTileBitmap()), this.x1.getPresentationTimeUs())) {
            return false;
        }
        onProcessedOutputBuffer(((b) r80.checkStateNotNull(this.x1)).getPresentationTimeUs());
        this.q1 = 3;
        if (!z || ((b) r80.checkStateNotNull(this.x1)).getTileIndex() == (((androidx.media3.common.a) r80.checkStateNotNull(this.r1)).O * ((androidx.media3.common.a) r80.checkStateNotNull(this.r1)).N) - 1) {
            this.v1 = null;
        }
        this.x1 = this.y1;
        this.y1 = null;
        return true;
    }

    private boolean feedInputBuffer(long j) throws zj3 {
        if (this.w1 && this.x1 != null) {
            return false;
        }
        te6 te6VarE = e();
        yf7 yf7Var = this.s1;
        if (yf7Var == null || this.p1 == 3 || this.k1) {
            return false;
        }
        if (this.t1 == null) {
            ak3 ak3VarDequeueInputBuffer = yf7Var.dequeueInputBuffer();
            this.t1 = ak3VarDequeueInputBuffer;
            if (ak3VarDequeueInputBuffer == null) {
                return false;
            }
        }
        if (this.p1 == 2) {
            r80.checkStateNotNull(this.t1);
            this.t1.setFlags(4);
            ((yf7) r80.checkStateNotNull(this.s1)).queueInputBuffer(this.t1);
            this.t1 = null;
            this.p1 = 3;
            return false;
        }
        int iY = y(te6VarE, this.t1, 0);
        if (iY == -5) {
            this.r1 = (androidx.media3.common.a) r80.checkStateNotNull(te6VarE.b);
            this.A1 = true;
            this.p1 = 2;
            return true;
        }
        if (iY != -4) {
            if (iY == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.t1.flip();
        ByteBuffer byteBuffer = this.t1.d;
        boolean z = (byteBuffer != null && byteBuffer.remaining() > 0) || ((ak3) r80.checkStateNotNull(this.t1)).isEndOfStream();
        if (z) {
            ((ak3) r80.checkStateNotNull(this.t1)).b = this.r1;
            ((yf7) r80.checkStateNotNull(this.s1)).queueInputBuffer((ak3) r80.checkStateNotNull(this.t1));
            this.z1 = 0;
        }
        maybeAdvanceTileInfo(j, (ak3) r80.checkStateNotNull(this.t1));
        if (((ak3) r80.checkStateNotNull(this.t1)).isEndOfStream()) {
            this.k1 = true;
            this.t1 = null;
            return false;
        }
        this.o1 = Math.max(this.o1, ((ak3) r80.checkStateNotNull(this.t1)).f);
        if (z) {
            this.t1 = null;
        } else {
            ((ak3) r80.checkStateNotNull(this.t1)).clear();
        }
        return !this.w1;
    }

    private static ImageOutput getImageOutput(@l1b ImageOutput imageOutput) {
        return imageOutput == null ? ImageOutput.a : imageOutput;
    }

    private boolean isTileLastInGrid(b bVar) {
        return ((androidx.media3.common.a) r80.checkStateNotNull(this.r1)).N == -1 || this.r1.O == -1 || bVar.getTileIndex() == (((androidx.media3.common.a) r80.checkStateNotNull(this.r1)).O * this.r1.N) - 1;
    }

    private void lowerFirstFrameState(int i) {
        this.q1 = Math.min(this.q1, i);
    }

    private void maybeAdvanceTileInfo(long j, ak3 ak3Var) {
        boolean z = true;
        if (ak3Var.isEndOfStream()) {
            this.w1 = true;
            return;
        }
        b bVar = new b(this.z1, ak3Var.f);
        this.y1 = bVar;
        this.z1++;
        if (!this.w1) {
            long presentationTimeUs = bVar.getPresentationTimeUs();
            boolean z2 = presentationTimeUs - 30000 <= j && j <= 30000 + presentationTimeUs;
            b bVar2 = this.x1;
            boolean z3 = bVar2 != null && bVar2.getPresentationTimeUs() <= j && j < presentationTimeUs;
            boolean zIsTileLastInGrid = isTileLastInGrid((b) r80.checkStateNotNull(this.y1));
            if (!z2 && !z3 && !zIsTileLastInGrid) {
                z = false;
            }
            this.w1 = z;
            if (z3 && !z2) {
                return;
            }
        }
        this.x1 = this.y1;
        this.y1 = null;
    }

    private boolean maybeInitCodec() throws p15 {
        if (!A()) {
            return false;
        }
        if (!this.A1) {
            return true;
        }
        if (!canCreateDecoderForFormat((androidx.media3.common.a) r80.checkNotNull(this.r1))) {
            throw a(new zf7("Provided decoder factory can't create decoder for format."), this.r1, hhc.C1);
        }
        yf7 yf7Var = this.s1;
        if (yf7Var != null) {
            yf7Var.release();
        }
        this.s1 = this.h1.createImageDecoder();
        this.A1 = false;
        return true;
    }

    private void onProcessedOutputBuffer(long j) {
        this.n1 = j;
        while (!this.j1.isEmpty() && j >= this.j1.peek().a) {
            this.m1 = this.j1.removeFirst();
        }
    }

    private void releaseDecoderResources() {
        this.t1 = null;
        this.p1 = 0;
        this.o1 = ij1.b;
        yf7 yf7Var = this.s1;
        if (yf7Var != null) {
            yf7Var.release();
            this.s1 = null;
        }
    }

    private void setImageOutput(@l1b ImageOutput imageOutput) {
        this.u1 = getImageOutput(imageOutput);
    }

    private boolean shouldForceRender() {
        boolean z = getState() == 2;
        int i = this.q1;
        if (i == 0) {
            return z;
        }
        if (i == 1) {
            return true;
        }
        if (i == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    public boolean A() throws p15 {
        return true;
    }

    public boolean B(long j, long j2, Bitmap bitmap, long j3) throws p15 {
        long j4 = j3 - j;
        if (!shouldForceRender() && j4 >= 30000) {
            return false;
        }
        this.u1.onImageAvailable(j3 - this.m1.b, bitmap);
        return true;
    }

    @Override // androidx.media3.exoplayer.q
    public String getName() {
        return B1;
    }

    @Override // androidx.media3.exoplayer.c, androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
        if (i != 15) {
            super.handleMessage(i, obj);
        } else {
            setImageOutput(obj instanceof ImageOutput ? (ImageOutput) obj : null);
        }
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return this.l1;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        int i = this.q1;
        return i == 3 || (i == 0 && this.w1);
    }

    @Override // androidx.media3.exoplayer.c
    public void n() {
        this.r1 = null;
        this.m1 = a.c;
        this.j1.clear();
        releaseDecoderResources();
        this.u1.onDisabled();
    }

    @Override // androidx.media3.exoplayer.c
    public void o(boolean z, boolean z2) throws p15 {
        this.q1 = z2 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.c
    public void q(long j, boolean z) throws p15 {
        lowerFirstFrameState(1);
        this.l1 = false;
        this.k1 = false;
        this.v1 = null;
        this.x1 = null;
        this.y1 = null;
        this.w1 = false;
        this.t1 = null;
        yf7 yf7Var = this.s1;
        if (yf7Var != null) {
            yf7Var.flush();
        }
        this.j1.clear();
    }

    @Override // androidx.media3.exoplayer.c
    public void r() {
        releaseDecoderResources();
    }

    @Override // androidx.media3.exoplayer.q
    public void render(long j, long j2) throws p15 {
        if (this.l1) {
            return;
        }
        if (this.r1 == null) {
            te6 te6VarE = e();
            this.i1.clear();
            int iY = y(te6VarE, this.i1, 2);
            if (iY != -5) {
                if (iY == -4) {
                    r80.checkState(this.i1.isEndOfStream());
                    this.k1 = true;
                    this.l1 = true;
                    return;
                }
                return;
            }
            this.r1 = (androidx.media3.common.a) r80.checkStateNotNull(te6VarE.b);
            this.A1 = true;
        }
        if (this.s1 != null || maybeInitCodec()) {
            try {
                ggg.beginSection("drainAndFeedDecoder");
                while (drainOutput(j, j2)) {
                }
                while (feedInputBuffer(j)) {
                }
                ggg.endSection();
            } catch (zf7 e) {
                throw a(e, null, hhc.A1);
            }
        }
    }

    @Override // androidx.media3.exoplayer.s
    public int supportsFormat(androidx.media3.common.a aVar) {
        return this.h1.supportsFormat(aVar);
    }

    @Override // androidx.media3.exoplayer.c
    public void t() {
        releaseDecoderResources();
        lowerFirstFrameState(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L14;
     */
    @Override // androidx.media3.exoplayer.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w(androidx.media3.common.a[] r5, long r6, long r8, q8a.b r10) throws defpackage.p15 {
        /*
            r4 = this;
            super.w(r5, r6, r8, r10)
            wi7$a r5 = r4.m1
            long r5 = r5.b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L36
            java.util.ArrayDeque<wi7$a> r5 = r4.j1
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L29
            long r5 = r4.o1
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L36
            long r2 = r4.n1
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L29
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 < 0) goto L29
            goto L36
        L29:
            java.util.ArrayDeque<wi7$a> r5 = r4.j1
            wi7$a r6 = new wi7$a
            long r0 = r4.o1
            r6.<init>(r0, r8)
            r5.add(r6)
            goto L3d
        L36:
            wi7$a r5 = new wi7$a
            r5.<init>(r0, r8)
            r4.m1 = r5
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi7.w(androidx.media3.common.a[], long, long, q8a$b):void");
    }
}
