package androidx.media3.exoplayer.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import defpackage.f4h;
import defpackage.ieh;
import defpackage.ij1;
import defpackage.jeh;
import defpackage.ju6;
import defpackage.l1b;
import defpackage.mu6;
import defpackage.r80;
import defpackage.wmd;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements jeh {
    public static final String b = "VideoDecoderGLSV";
    public final a a;

    public static final class a implements GLSurfaceView.Renderer {
        public static final String Q = "varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n";
        public static final String Y = "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n";
        public ju6 C;
        public int F;
        public ieh H;
        public final GLSurfaceView a;
        public final int[] b = new int[3];
        public final int[] c = new int[3];
        public final int[] d = new int[3];
        public final int[] e = new int[3];
        public final AtomicReference<ieh> f = new AtomicReference<>();
        public final FloatBuffer[] m = new FloatBuffer[3];
        public static final float[] L = {1.164f, 1.164f, 1.164f, 0.0f, -0.392f, 2.017f, 1.596f, -0.813f, 0.0f};
        public static final float[] M = {1.164f, 1.164f, 1.164f, 0.0f, -0.213f, 2.112f, 1.793f, -0.533f, 0.0f};
        public static final float[] N = {1.168f, 1.168f, 1.168f, 0.0f, -0.188f, 2.148f, 1.683f, -0.652f, 0.0f};
        public static final String[] X = {"y_tex", "u_tex", "v_tex"};
        public static final FloatBuffer Z = mu6.createBuffer(new float[]{-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f});

        public a(GLSurfaceView gLSurfaceView) {
            this.a = gLSurfaceView;
            for (int i = 0; i < 3; i++) {
                int[] iArr = this.d;
                this.e[i] = -1;
                iArr[i] = -1;
            }
        }

        @wmd({"program"})
        private void setupTextures() {
            try {
                GLES20.glGenTextures(3, this.b, 0);
                for (int i = 0; i < 3; i++) {
                    GLES20.glUniform1i(this.C.getUniformLocation(X[i]), i);
                    GLES20.glActiveTexture(33984 + i);
                    mu6.bindTexture(3553, this.b[i], ij1.I3);
                }
                mu6.checkGlError();
            } catch (mu6.a e) {
                Log.e(VideoDecoderGLSurfaceView.b, "Failed to set up the textures", e);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onDrawFrame(GL10 gl10) {
            ieh andSet = this.f.getAndSet(null);
            if (andSet == null && this.H == null) {
                return;
            }
            if (andSet != null) {
                ieh iehVar = this.H;
                if (iehVar != null) {
                    iehVar.release();
                }
                this.H = andSet;
            }
            ieh iehVar2 = (ieh) r80.checkNotNull(this.H);
            float[] fArr = M;
            int i = iehVar2.N;
            if (i == 1) {
                fArr = L;
            } else if (i == 3) {
                fArr = N;
            }
            GLES20.glUniformMatrix3fv(this.F, 1, false, fArr, 0);
            int[] iArr = (int[]) r80.checkNotNull(iehVar2.M);
            ByteBuffer[] byteBufferArr = (ByteBuffer[]) r80.checkNotNull(iehVar2.L);
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = iehVar2.F;
                if (i2 != 0) {
                    i3 = (i3 + 1) / 2;
                }
                int i4 = i3;
                GLES20.glActiveTexture(33984 + i2);
                GLES20.glBindTexture(3553, this.b[i2]);
                GLES20.glPixelStorei(3317, 1);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i2], i4, 0, 6409, 5121, byteBufferArr[i2]);
            }
            int i5 = iehVar2.C;
            int i6 = (i5 + 1) / 2;
            int[] iArr2 = {i5, i6, i6};
            for (int i7 = 0; i7 < 3; i7++) {
                if (this.d[i7] != iArr2[i7] || this.e[i7] != iArr[i7]) {
                    r80.checkState(iArr[i7] != 0);
                    float f = iArr2[i7] / iArr[i7];
                    this.m[i7] = mu6.createBuffer(new float[]{0.0f, 0.0f, 0.0f, 1.0f, f, 0.0f, f, 1.0f});
                    GLES20.glVertexAttribPointer(this.c[i7], 2, 5126, false, 0, (Buffer) this.m[i7]);
                    this.d[i7] = iArr2[i7];
                    this.e[i7] = iArr[i7];
                }
            }
            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            try {
                mu6.checkGlError();
            } catch (mu6.a e) {
                Log.e(VideoDecoderGLSurfaceView.b, "Failed to draw a frame", e);
            }
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceChanged(GL10 gl10, int i, int i2) {
            GLES20.glViewport(0, 0, i, i2);
        }

        @Override // android.opengl.GLSurfaceView.Renderer
        public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
            try {
                ju6 ju6Var = new ju6(Q, Y);
                this.C = ju6Var;
                GLES20.glVertexAttribPointer(ju6Var.getAttributeArrayLocationAndEnable("in_pos"), 2, 5126, false, 0, (Buffer) Z);
                this.c[0] = this.C.getAttributeArrayLocationAndEnable("in_tc_y");
                this.c[1] = this.C.getAttributeArrayLocationAndEnable("in_tc_u");
                this.c[2] = this.C.getAttributeArrayLocationAndEnable("in_tc_v");
                this.F = this.C.getUniformLocation("mColorConversion");
                mu6.checkGlError();
                setupTextures();
                mu6.checkGlError();
            } catch (mu6.a e) {
                Log.e(VideoDecoderGLSurfaceView.b, "Failed to set up the textures and program", e);
            }
        }

        public void setOutputBuffer(ieh iehVar) {
            ieh andSet = this.f.getAndSet(iehVar);
            if (andSet != null) {
                andSet.release();
            }
            this.a.requestRender();
        }
    }

    public VideoDecoderGLSurfaceView(Context context) {
        this(context, null);
    }

    @Deprecated
    public jeh getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    @Override // defpackage.jeh
    public void setOutputBuffer(ieh iehVar) {
        this.a.setOutputBuffer(iehVar);
    }

    public VideoDecoderGLSurfaceView(Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a(this);
        this.a = aVar;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(aVar);
        setRenderMode(0);
    }
}
