package androidx.media3.exoplayer.video.spherical;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.WindowManager;
import defpackage.c00;
import defpackage.f4h;
import defpackage.k01;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.mu6;
import defpackage.neh;
import defpackage.on1;
import defpackage.r80;
import defpackage.t5e;
import defpackage.xzg;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class SphericalGLSurfaceView extends GLSurfaceView {
    public static final int N = 90;
    public static final float Q = 0.1f;
    public static final float g1 = 100.0f;
    public static final float h1 = 25.0f;
    public static final float i1 = 3.1415927f;

    @l1b
    public SurfaceTexture C;

    @l1b
    public Surface F;
    public boolean H;
    public boolean L;
    public boolean M;
    public final CopyOnWriteArrayList<b> a;
    public final SensorManager b;

    @l1b
    public final Sensor c;
    public final androidx.media3.exoplayer.video.spherical.a d;
    public final Handler e;
    public final androidx.media3.exoplayer.video.spherical.b f;
    public final t5e m;

    @mkh
    public final class a implements GLSurfaceView.Renderer, androidx.media3.exoplayer.video.spherical.b.a, androidx.media3.exoplayer.video.spherical.a.InterfaceC0154a {
        public float C;
        public final t5e a;
        public final float[] d;
        public final float[] e;
        public final float[] f;
        public float m;
        public final float[] b = new float[16];
        public final float[] c = new float[16];
        public final float[] F = new float[16];
        public final float[] H = new float[16];

        public a(t5e t5eVar) {
            float[] fArr = new float[16];
            this.d = fArr;
            float[] fArr2 = new float[16];
            this.e = fArr2;
            float[] fArr3 = new float[16];
            this.f = fArr3;
            this.a = t5eVar;
            mu6.setToIdentity(fArr);
            mu6.setToIdentity(fArr2);
            mu6.setToIdentity(fArr3);
            this.C = 3.1415927f;
        }

        private float calculateFieldOfViewInYDirection(float f) {
            if (f > 1.0f) {
                return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d);
            }
            return 90.0f;
        }

        @c00
        private void updatePitchMatrix() {
            Matrix.setRotateM(this.e, 0, -this.m, (float) Math.cos(this.C), (float) Math.sin(this.C), 0.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            synchronized (this) {
                Matrix.multiplyMM(this.H, 0, this.d, 0, this.f, 0);
                Matrix.multiplyMM(this.F, 0, this.e, 0, this.H, 0);
            }
            Matrix.multiplyMM(this.c, 0, this.b, 0, this.F, 0);
            this.a.drawFrame(this.c, false);
        }

        @Override // androidx.media3.exoplayer.video.spherical.a.InterfaceC0154a
        @k01
        public synchronized void onOrientationChange(float[] fArr, float f) {
            float[] fArr2 = this.d;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            this.C = -f;
            updatePitchMatrix();
        }

        @Override // androidx.media3.exoplayer.video.spherical.b.a
        @xzg
        public synchronized void onScrollChange(PointF pointF) {
            this.m = pointF.y;
            updatePitchMatrix();
            Matrix.setRotateM(this.f, 0, -pointF.x, 0.0f, 1.0f, 0.0f);
        }

        @Override // androidx.media3.exoplayer.video.spherical.b.a
        @xzg
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return SphericalGLSurfaceView.this.performClick();
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
            float f = i / i2;
            Matrix.perspectiveM(this.b, 0, calculateFieldOfViewInYDirection(f), f, 0.1f, 100.0f);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            SphericalGLSurfaceView.this.onSurfaceTextureAvailable(this.a.init());
        }
    }

    public interface b {
        void onVideoSurfaceCreated(Surface surface);

        void onVideoSurfaceDestroyed(Surface surface);
    }

    public SphericalGLSurfaceView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDetachedFromWindow$0() {
        Surface surface = this.F;
        if (surface != null) {
            Iterator<b> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().onVideoSurfaceDestroyed(surface);
            }
        }
        releaseSurface(this.C, surface);
        this.C = null;
        this.F = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSurfaceTextureAvailable$1(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = this.C;
        Surface surface = this.F;
        Surface surface2 = new Surface(surfaceTexture);
        this.C = surfaceTexture;
        this.F = surface2;
        Iterator<b> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onVideoSurfaceCreated(surface2);
        }
        releaseSurface(surfaceTexture2, surface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSurfaceTextureAvailable(final SurfaceTexture surfaceTexture) {
        this.e.post(new Runnable() { // from class: kbf
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onSurfaceTextureAvailable$1(surfaceTexture);
            }
        });
    }

    private static void releaseSurface(@l1b SurfaceTexture surfaceTexture, @l1b Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    private void updateOrientationListenerRegistration() {
        boolean z = this.H && this.L;
        Sensor sensor = this.c;
        if (sensor == null || z == this.M) {
            return;
        }
        if (z) {
            this.b.registerListener(this.d, sensor, 0);
        } else {
            this.b.unregisterListener(this.d);
        }
        this.M = z;
    }

    public void addVideoSurfaceListener(b bVar) {
        this.a.add(bVar);
    }

    public on1 getCameraMotionListener() {
        return this.m;
    }

    public neh getVideoFrameMetadataListener() {
        return this.m;
    }

    @l1b
    public Surface getVideoSurface() {
        return this.F;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.post(new Runnable() { // from class: jbf
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onDetachedFromWindow$0();
            }
        });
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.L = false;
        updateOrientationListenerRegistration();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.L = true;
        updateOrientationListenerRegistration();
    }

    public void removeVideoSurfaceListener(b bVar) {
        this.a.remove(bVar);
    }

    public void setDefaultStereoMode(int i) {
        this.m.setDefaultStereoMode(i);
    }

    public void setUseSensorRotation(boolean z) {
        this.H = z;
        updateOrientationListenerRegistration();
    }

    public SphericalGLSurfaceView(Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new CopyOnWriteArrayList<>();
        this.e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) r80.checkNotNull(context.getSystemService("sensor"));
        this.b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        t5e t5eVar = new t5e();
        this.m = t5eVar;
        a aVar = new a(t5eVar);
        androidx.media3.exoplayer.video.spherical.b bVar = new androidx.media3.exoplayer.video.spherical.b(context, aVar, 25.0f);
        this.f = bVar;
        this.d = new androidx.media3.exoplayer.video.spherical.a(((WindowManager) r80.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), bVar, aVar);
        this.H = true;
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setOnTouchListener(bVar);
    }
}
