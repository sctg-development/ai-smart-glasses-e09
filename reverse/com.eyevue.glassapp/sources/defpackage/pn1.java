package defpackage;

import androidx.media3.common.a;
import androidx.media3.exoplayer.c;
import androidx.media3.exoplayer.s;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class pn1 extends c {
    public static final String l1 = "CameraMotionRenderer";
    public static final int m1 = 100000;
    public final ak3 h1;
    public final o0c i1;

    @l1b
    public on1 j1;
    public long k1;

    public pn1() {
        super(6);
        this.h1 = new ak3(1);
        this.i1 = new o0c();
    }

    @l1b
    private float[] parseMetadata(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.i1.reset(byteBuffer.array(), byteBuffer.limit());
        this.i1.setPosition(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i = 0; i < 3; i++) {
            fArr[i] = Float.intBitsToFloat(this.i1.readLittleEndianInt());
        }
        return fArr;
    }

    private void resetListener() {
        on1 on1Var = this.j1;
        if (on1Var != null) {
            on1Var.onCameraMotionReset();
        }
    }

    @Override // androidx.media3.exoplayer.q
    public String getName() {
        return l1;
    }

    @Override // androidx.media3.exoplayer.c, androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
        if (i == 8) {
            this.j1 = (on1) obj;
        } else {
            super.handleMessage(i, obj);
        }
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return hasReadStreamToEnd();
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.c
    public void n() {
        resetListener();
    }

    @Override // androidx.media3.exoplayer.c
    public void q(long j, boolean z) {
        this.k1 = Long.MIN_VALUE;
        resetListener();
    }

    @Override // androidx.media3.exoplayer.q
    public void render(long j, long j2) {
        while (!hasReadStreamToEnd() && this.k1 < 100000 + j) {
            this.h1.clear();
            if (y(e(), this.h1, 0) != -4 || this.h1.isEndOfStream()) {
                return;
            }
            long j3 = this.h1.f;
            this.k1 = j3;
            boolean z = j3 < g();
            if (this.j1 != null && !z) {
                this.h1.flip();
                float[] metadata = parseMetadata((ByteBuffer) x8h.castNonNull(this.h1.d));
                if (metadata != null) {
                    ((on1) x8h.castNonNull(this.j1)).onCameraMotion(this.k1 - k(), metadata);
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.s
    public int supportsFormat(a aVar) {
        return hfa.L0.equals(aVar.o) ? s.create(4) : s.create(0);
    }
}
