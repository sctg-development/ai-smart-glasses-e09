package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.media3.common.a;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class t5e implements neh, on1 {
    public static final String Q = "SceneRenderer";
    public int F;
    public SurfaceTexture H;

    @l1b
    public byte[] N;
    public final AtomicBoolean a = new AtomicBoolean();
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final pxc c = new pxc();
    public final ej6 d = new ej6();
    public final dcg<Long> e = new dcg<>();
    public final dcg<nxc> f = new dcg<>();
    public final float[] m = new float[16];
    public final float[] C = new float[16];
    public volatile int L = 0;
    public int M = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$0(SurfaceTexture surfaceTexture) {
        this.a.set(true);
    }

    private void setProjection(@l1b byte[] bArr, int i, long j) {
        byte[] bArr2 = this.N;
        int i2 = this.M;
        this.N = bArr;
        if (i == -1) {
            i = this.L;
        }
        this.M = i;
        if (i2 == i && Arrays.equals(bArr2, this.N)) {
            return;
        }
        byte[] bArr3 = this.N;
        nxc nxcVarDecode = bArr3 != null ? oxc.decode(bArr3, this.M) : null;
        if (nxcVarDecode == null || !pxc.isSupported(nxcVarDecode)) {
            nxcVarDecode = nxc.createEquirectangular(this.M);
        }
        this.f.add(j, nxcVarDecode);
    }

    public void drawFrame(float[] fArr, boolean z) {
        GLES20.glClear(16384);
        try {
            mu6.checkGlError();
        } catch (mu6.a e) {
            q49.e(Q, "Failed to draw a frame", e);
        }
        if (this.a.compareAndSet(true, false)) {
            ((SurfaceTexture) r80.checkNotNull(this.H)).updateTexImage();
            try {
                mu6.checkGlError();
            } catch (mu6.a e2) {
                q49.e(Q, "Failed to draw a frame", e2);
            }
            if (this.b.compareAndSet(true, false)) {
                mu6.setToIdentity(this.m);
            }
            long timestamp = this.H.getTimestamp();
            Long lPoll = this.e.poll(timestamp);
            if (lPoll != null) {
                this.d.pollRotationMatrix(this.m, lPoll.longValue());
            }
            nxc nxcVarPollFloor = this.f.pollFloor(timestamp);
            if (nxcVarPollFloor != null) {
                this.c.setProjection(nxcVarPollFloor);
            }
        }
        Matrix.multiplyMM(this.C, 0, fArr, 0, this.m, 0);
        this.c.draw(this.F, this.C, z);
    }

    public SurfaceTexture init() {
        try {
            GLES20.glClearColor(0.5f, 0.5f, 0.5f, 1.0f);
            mu6.checkGlError();
            this.c.init();
            mu6.checkGlError();
            this.F = mu6.createExternalTexture();
        } catch (mu6.a e) {
            q49.e(Q, "Failed to initialize the renderer", e);
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.F);
        this.H = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: s5e
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                this.a.lambda$init$0(surfaceTexture2);
            }
        });
        return this.H;
    }

    @Override // defpackage.on1
    public void onCameraMotion(long j, float[] fArr) {
        this.d.setRotation(j, fArr);
    }

    @Override // defpackage.on1
    public void onCameraMotionReset() {
        this.e.clear();
        this.d.reset();
        this.b.set(true);
    }

    @Override // defpackage.neh
    public void onVideoFrameAboutToBeRendered(long j, long j2, a aVar, @l1b MediaFormat mediaFormat) {
        this.e.add(j2, Long.valueOf(j));
        setProjection(aVar.C, aVar.D, j2);
    }

    public void setDefaultStereoMode(int i) {
        this.L = i;
    }

    public void shutdown() {
        this.c.shutdown();
    }
}
