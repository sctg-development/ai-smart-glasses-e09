package im.zego.zegoexpress;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLES30;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoUnityTextureOES extends ZegoUnityTexture2D {
    private static final String OES_FRAGMENT_SHADER_STRING = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 interp_tc;\n\nuniform samplerExternalOES oes_tex;\n\nvoid main() {\n  gl_FragColor = texture2D(oes_tex, interp_tc);\n}\n";
    private static final String OES_FRAGMENT_SHADER_STRING_ES3 = "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nout vec4 fragColor;\nin vec2 interp_tc;\n\nuniform samplerExternalOES oes_tex;\n\nvoid main() {\n  fragColor = texture(oes_tex, interp_tc);\n}\n";
    private static final String TAG = "ZegoUnityTextureOES";

    public ZegoUnityTextureOES(Context context, int width, int height, int esVer) {
        super(context, width, height, esVer);
        String.format("ZegoUnityTextureOES init", new Object[0]);
        this.mContext = context;
        initVertex();
        initShader();
        createProgram();
        int i = this.esVersion;
        if (i == 0) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i2 = iArr[0];
            this.mTextureID = i2;
            GLES20.glBindTexture(36197, i2);
            ZegoUnityUtils.checkGlError("glBindTexture mTextureID");
            GLES20.glTexParameterf(36197, 10241, 9728.0f);
            GLES20.glTexParameterf(36197, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glBindTexture(36197, 0);
        } else if (i == 1) {
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr2, 0);
            int i3 = iArr2[0];
            this.mTextureID = i3;
            GLES20.glBindTexture(36197, i3);
            ZegoUnityUtils.checkGlErrorES3("glBindTexture mTextureID");
            GLES20.glTexParameterf(36197, 10241, 9728.0f);
            GLES20.glTexParameterf(36197, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            initBuffer();
            GLES20.glBindTexture(36197, 0);
        }
        this.mWidth = width;
        this.mHeight = height;
    }

    @Override // im.zego.zegoexpress.ZegoUnityTexture2D
    public void destory() {
        int i = this.displayVbo;
        if (i != 0) {
            int[] iArr = {i};
            int i2 = this.esVersion;
            if (i2 != 0 && i2 == 1) {
                GLES20.glDeleteBuffers(1, iArr, 0);
            }
            this.displayVbo = 0;
        }
        int i3 = this.displayVao;
        if (i3 != 0) {
            int[] iArr2 = {i3};
            int i4 = this.esVersion;
            if (i4 != 0 && i4 == 1) {
                GLES30.glDeleteVertexArrays(1, iArr2, 0);
            }
            this.displayVao = 0;
        }
        int i5 = this.mTextureID;
        if (i5 != 0) {
            int[] iArr3 = {i5};
            int i6 = this.esVersion;
            if (i6 == 0 || i6 == 1) {
                GLES20.glDeleteTextures(1, iArr3, 0);
            }
            this.mTextureID = 0;
        }
    }

    @Override // im.zego.zegoexpress.ZegoUnityTexture2D
    public void draw(float[] mvpMatrix) {
        GLES20.glUseProgram(this.mProgram);
        ZegoUnityUtils.checkGlError("glUseProgram");
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        ZegoUnityUtils.checkGlError("glClearColor1");
        GLES20.glClear(16640);
        ZegoUnityUtils.checkGlError("glClearColor2");
        GLES20.glBindBuffer(34963, 0);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.mTextureID);
        ZegoUnityUtils.checkGlError("glBindTexture mTextureID");
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.mProgram, "in_pos");
        ZegoUnityUtils.checkGlError("glGetAttribLocation in_pos");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 12, (Buffer) this.vertexBuffer);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.mProgram, "in_tc");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) this.uvBuffer);
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.mProgram, "oes_tex"), 0);
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.mProgram, "texMatrix"), 1, false, mvpMatrix, 0);
        GLES20.glDrawElements(4, this.drawOrder.length, 5123, this.drawListBuffer);
        ZegoUnityUtils.checkGlError("glDrawElements");
        GLES20.glBindTexture(36197, 0);
    }

    @Override // im.zego.zegoexpress.ZegoUnityTexture2D
    public void drawES3(float[] mvpMatrix) {
        GLES20.glUseProgram(this.mProgram);
        ZegoUnityUtils.checkGlErrorES3("glUseProgram");
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        ZegoUnityUtils.checkGlErrorES3("glClearColor1");
        GLES20.glClear(16640);
        ZegoUnityUtils.checkGlErrorES3("glClearColor2");
        GLES20.glBindBuffer(34963, 0);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.mTextureID);
        ZegoUnityUtils.checkGlErrorES3("glBindTexture mTextureID");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgram, "oes_tex");
        ZegoUnityUtils.checkGlErrorES3("glGetUniformLocation tex");
        GLES20.glUniform1i(iGlGetUniformLocation, 0);
        ZegoUnityUtils.checkGlErrorES3("glUniform1i");
        int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.mProgram, "texMatrix");
        ZegoUnityUtils.checkGlErrorES3("glGetUniformLocation texM");
        GLES20.glUniformMatrix4fv(iGlGetUniformLocation2, 1, false, mvpMatrix, 0);
        ZegoUnityUtils.checkGlErrorES3("glUniformMatrix4fv");
        GLES30.glBindVertexArray(this.displayVao);
        ZegoUnityUtils.checkGlErrorES3("glBindVertexArray");
        GLES20.glDrawElements(4, this.drawOrder.length, 5123, this.drawListBuffer);
        GLES30.glBindVertexArray(0);
        ZegoUnityUtils.checkGlErrorES3("glBindVertexArray 0");
        GLES20.glBindTexture(36197, 0);
    }

    public void initBuffer() {
        int[] iArr = new int[1];
        GLES30.glGenVertexArrays(1, iArr, 0);
        this.displayVao = iArr[0];
        int[] iArr2 = new int[1];
        GLES20.glGenBuffers(1, iArr2, 0);
        this.displayVbo = iArr2[0];
    }

    @Override // im.zego.zegoexpress.ZegoUnityTexture2D
    public void initShader() {
        super.initShader();
        int i = this.esVersion;
        if (i == 0) {
            this.mFragmentCode = OES_FRAGMENT_SHADER_STRING;
        } else if (i == 1) {
            this.mFragmentCode = OES_FRAGMENT_SHADER_STRING_ES3;
        }
    }
}
