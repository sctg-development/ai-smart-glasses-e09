package im.zego.zegoexpress;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.util.Log;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoUnityTexture2D {
    static final int COORDS_PER_VERTEX = 3;
    private static final String FRAGMENT_SHADER_STRING = "precision mediump float;\nvarying vec2 interp_tc;\nuniform sampler2D sTexture;\n\nvoid main() {\n    gl_FragColor = texture2D(sTexture, interp_tc);\n}\n";
    private static final String FRAGMENT_SHADER_STRING_ES3 = "#version 300 es\nprecision mediump float;\nout vec4 fragColor;\nin vec2 interp_tc;\nuniform sampler2D sTexture;\n\nvoid main() {\n    fragColor = texture(sTexture, interp_tc);\n}\n";
    private static final String VERTEX_SHADER_STRING = "varying vec2 interp_tc;\nattribute vec4 in_pos;\nattribute vec4 in_tc;\n\nuniform mat4 texMatrix;\n\nvoid main()\n{\n    gl_Position = in_pos;\n    interp_tc = (texMatrix * in_tc).xy;\n}\n";
    private static final String VERTEX_SHADER_STRING_ES3 = "#version 300 es\nout vec2 interp_tc;\nin vec4 in_pos;\nin vec4 in_tc;\n\nuniform mat4 texMatrix;\n\nvoid main()\n{\n    gl_Position = in_pos;\n    interp_tc = (texMatrix * in_tc).xy;\n}\n";
    protected ShortBuffer drawListBuffer;
    protected int esVersion;
    protected Context mContext;
    protected String mFragmentCode;
    protected int mHeight;
    protected int mTextureID;
    protected String mVertexCode;
    protected int mViewHeight;
    protected int mViewWidth;
    protected int mWidth;
    protected FloatBuffer uvBuffer;
    protected FloatBuffer vertexBuffer;
    protected FloatBuffer vertexBufferES3;
    static float[] squareCoords = {-1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 0.0f};
    static float[] squareCoordsES3 = {-1.0f, 1.0f, 0.0f, 0.0f, 0.0f, -1.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f};
    public static final String TAG = ZegoUnityUtils.class.getSimpleName();
    protected int mProgram = -1;
    protected int displayVao = 0;
    protected int displayVbo = 0;
    protected short[] drawOrder = {0, 1, 2, 0, 2, 3};
    protected final int vertexStride = 12;
    float[] uvs = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    protected int viewMode = 2;

    public ZegoUnityTexture2D(Context context, int width, int height, int esVer) {
        String.format("ZegoUnityTexture2D init", new Object[0]);
        this.mContext = context;
        this.esVersion = esVer;
        initVertex();
        initShader();
        createProgram();
        int i = this.esVersion;
        if (i == 0) {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            int i2 = iArr[0];
            this.mTextureID = i2;
            GLES20.glBindTexture(3553, i2);
            GLES20.glTexParameterf(3553, 10241, 9728.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
            GLES20.glBindTexture(3553, 0);
        } else if (i == 1) {
            int[] iArr2 = new int[1];
            GLES20.glGenTextures(1, iArr2, 0);
            int i3 = iArr2[0];
            this.mTextureID = i3;
            GLES20.glBindTexture(3553, i3);
            GLES20.glTexParameterf(3553, 10241, 9728.0f);
            GLES20.glTexParameterf(3553, 10240, 9729.0f);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
            GLES20.glBindTexture(3553, 0);
        }
        this.mWidth = width;
        this.mHeight = height;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    public void configCanvas(int srcWidth, int srcHeight, int viewWidth, int viewHeight, int viewMode) {
        float f;
        if (this.mWidth == srcWidth && this.mHeight == srcHeight && this.mViewWidth == viewWidth && this.mViewHeight == viewHeight && this.viewMode == viewMode) {
            return;
        }
        this.mWidth = srcWidth;
        this.mHeight = srcHeight;
        this.mViewWidth = viewWidth;
        this.mViewHeight = viewHeight;
        this.viewMode = viewMode;
        float f2 = srcWidth / srcHeight;
        float f3 = viewWidth / viewHeight;
        float f4 = 1.0f;
        if (viewMode == 0) {
            if (f2 > f3) {
                float f5 = f3 / f2;
                f = 1.0f;
                f4 = f5;
            } else {
                f = f2 / f3;
            }
        } else if (viewMode != 1) {
            f = 1.0f;
        } else if (f2 > f3) {
            f = f2 / f3;
        } else {
            float f6 = f3 / f2;
            f = 1.0f;
            f4 = f6;
        }
        String.format("configCanvas, height_factor:%f, width_factor:%f,frameW:%d,frameH:%d,viewW:%d,viewH:%d,viewMode:%d", Float.valueOf(f4), Float.valueOf(f), Integer.valueOf(this.mWidth), Integer.valueOf(this.mHeight), Integer.valueOf(this.mViewWidth), Integer.valueOf(this.mViewHeight), Integer.valueOf(this.viewMode));
        float f7 = -f;
        this.vertexBuffer.put(0, f7);
        this.vertexBuffer.put(1, f4);
        this.vertexBuffer.put(2, 0.0f);
        this.vertexBuffer.put(3, f7);
        float f8 = -f4;
        this.vertexBuffer.put(4, f8);
        this.vertexBuffer.put(5, 0.0f);
        this.vertexBuffer.put(6, f);
        this.vertexBuffer.put(7, f8);
        this.vertexBuffer.put(8, 0.0f);
        this.vertexBuffer.put(9, f);
        this.vertexBuffer.put(10, f4);
        this.vertexBuffer.put(11, 0.0f);
        if (this.esVersion == 1) {
            this.vertexBufferES3.put(0, f7);
            this.vertexBufferES3.put(1, f4);
            this.vertexBufferES3.put(2, 0.0f);
            this.vertexBufferES3.put(5, f7);
            this.vertexBufferES3.put(6, f8);
            this.vertexBufferES3.put(7, 0.0f);
            this.vertexBufferES3.put(10, f);
            this.vertexBufferES3.put(11, f8);
            this.vertexBufferES3.put(12, 0.0f);
            this.vertexBufferES3.put(15, f);
            this.vertexBufferES3.put(16, f4);
            this.vertexBufferES3.put(17, 0.0f);
            GLES30.glBindVertexArray(this.displayVao);
            ZegoUnityUtils.checkGlErrorES3("glBindVertexArray");
            GLES20.glBindBuffer(34962, this.displayVbo);
            ZegoUnityUtils.checkGlErrorES3("glBindBuffer");
            GLES20.glBufferData(34962, squareCoordsES3.length * 4, this.vertexBufferES3, 35044);
            ZegoUnityUtils.checkGlErrorES3("glBufferData");
            GLES20.glEnableVertexAttribArray(0);
            ZegoUnityUtils.checkGlErrorES3("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(0, 3, 5126, false, 20, 0);
            ZegoUnityUtils.checkGlErrorES3("glVertexAttribPointer");
            GLES20.glEnableVertexAttribArray(1);
            ZegoUnityUtils.checkGlErrorES3("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(1, 2, 5126, false, 20, 12);
            ZegoUnityUtils.checkGlErrorES3("glVertexAttribPointer");
            GLES20.glBindBuffer(34962, 0);
            GLES30.glBindVertexArray(0);
        }
    }

    public void createProgram() {
        int i = this.esVersion;
        if (i == 0) {
            int iGlCreateProgram = GLES20.glCreateProgram();
            this.mProgram = iGlCreateProgram;
            if (iGlCreateProgram == 0) {
                throw new RuntimeException("glCreateProgram() failed. GLES20 error: " + GLES20.glGetError());
            }
            int iLoadShader = ZegoUnityUtils.loadShader(35633, this.mVertexCode);
            int iLoadShader2 = ZegoUnityUtils.loadShader(35632, this.mFragmentCode);
            GLES20.glAttachShader(this.mProgram, iLoadShader);
            ZegoUnityUtils.checkGlError("glAttachShader vertexShader");
            GLES20.glAttachShader(this.mProgram, iLoadShader2);
            ZegoUnityUtils.checkGlError("glAttachShader fragmentShader");
            GLES20.glLinkProgram(this.mProgram);
            int[] iArr = new int[1];
            GLES20.glGetProgramiv(this.mProgram, 35714, iArr, 0);
            if (iArr[0] != 0) {
                GLES20.glDeleteShader(iLoadShader);
                GLES20.glDeleteShader(iLoadShader2);
                ZegoUnityUtils.checkGlError("Creating GlShader");
                return;
            } else {
                String strGlGetProgramInfoLog = GLES20.glGetProgramInfoLog(this.mProgram);
                Log.e(TAG, "createProgram ERROR::SHADER::VERTEX::LINKING_FAILED\n" + strGlGetProgramInfoLog);
                throw new RuntimeException(GLES20.glGetProgramInfoLog(this.mProgram));
            }
        }
        if (i == 1) {
            int iGlCreateProgram2 = GLES20.glCreateProgram();
            this.mProgram = iGlCreateProgram2;
            if (iGlCreateProgram2 == 0) {
                throw new RuntimeException("glCreateProgram() failed. GLES30 error: " + GLES20.glGetError());
            }
            int iLoadShaderES3 = ZegoUnityUtils.loadShaderES3(35633, this.mVertexCode);
            int iLoadShaderES4 = ZegoUnityUtils.loadShaderES3(35632, this.mFragmentCode);
            GLES20.glAttachShader(this.mProgram, iLoadShaderES3);
            ZegoUnityUtils.checkGlErrorES3("glAttachShader vertexShader");
            GLES20.glAttachShader(this.mProgram, iLoadShaderES4);
            ZegoUnityUtils.checkGlErrorES3("glAttachShader fragmentShader");
            GLES20.glLinkProgram(this.mProgram);
            int[] iArr2 = new int[1];
            GLES20.glGetProgramiv(this.mProgram, 35714, iArr2, 0);
            if (iArr2[0] != 0) {
                GLES20.glDeleteShader(iLoadShaderES3);
                GLES20.glDeleteShader(iLoadShaderES4);
                ZegoUnityUtils.checkGlErrorES3("Creating GlShader");
            } else {
                String strGlGetProgramInfoLog2 = GLES20.glGetProgramInfoLog(this.mProgram);
                Log.e(TAG, "createProgram ERROR::SHADER::VERTEX::LINKING_FAILED\n" + strGlGetProgramInfoLog2);
                throw new RuntimeException(GLES20.glGetProgramInfoLog(this.mProgram));
            }
        }
    }

    public void destory() {
        int i = this.mTextureID;
        if (i != 0) {
            int[] iArr = {i};
            int i2 = this.esVersion;
            if (i2 == 0 || i2 == 1) {
                GLES20.glDeleteTextures(1, iArr, 0);
            }
            this.mTextureID = 0;
        }
        int i3 = this.mProgram;
        if (i3 != -1) {
            int i4 = this.esVersion;
            if (i4 == 0 || i4 == 1) {
                GLES20.glDeleteProgram(i3);
            }
            this.mProgram = 0;
        }
    }

    public void draw(float[] mvpMatrix) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        ZegoUnityUtils.checkGlError("glClearColor1");
        GLES20.glClear(16640);
        ZegoUnityUtils.checkGlError("glClearColor2");
        GLES20.glUseProgram(this.mProgram);
        GLES20.glBindTexture(3553, this.mTextureID);
        GLES20.glBindBuffer(34963, 0);
        GLES20.glBindBuffer(34962, 0);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        ZegoUnityUtils.checkGlError("glGetAttribLocation aPosition");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        this.vertexBuffer.position(0);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 12, (Buffer) this.vertexBuffer);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        this.uvBuffer.position(0);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) this.uvBuffer);
        ZegoUnityUtils.checkGlError("glGetAttribLocation maTextureHandle");
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.mProgram, "aTexture"), 0);
        ZegoUnityUtils.checkGlError("glUniform1i mSamplerLoc");
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix"), 1, false, mvpMatrix, 0);
        ZegoUnityUtils.checkGlError("glUniformMatrix4fv mvpMatrixHandle");
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        ZegoUnityUtils.checkGlError("glDisableVertexAttribArray positionHandle");
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        ZegoUnityUtils.checkGlError("glDisableVertexAttribArray maTextureHandle");
        GLES20.glBindTexture(3553, 0);
    }

    public void drawES3(float[] mvpMatrix) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        ZegoUnityUtils.checkGlErrorES3("glClearColor1");
        GLES20.glClear(16640);
        ZegoUnityUtils.checkGlErrorES3("glClearColor2");
        GLES20.glUseProgram(this.mProgram);
        GLES20.glBindTexture(3553, this.mTextureID);
        GLES20.glBindBuffer(34963, 0);
        GLES20.glBindBuffer(34962, 0);
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
        ZegoUnityUtils.checkGlErrorES3("glGetAttribLocation aPosition");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        this.vertexBuffer.position(0);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 12, (Buffer) this.vertexBuffer);
        int iGlGetAttribLocation2 = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation2);
        this.uvBuffer.position(0);
        GLES20.glVertexAttribPointer(iGlGetAttribLocation2, 2, 5126, false, 0, (Buffer) this.uvBuffer);
        ZegoUnityUtils.checkGlErrorES3("glGetAttribLocation maTextureHandle");
        GLES20.glUniform1i(GLES20.glGetUniformLocation(this.mProgram, "aTexture"), 0);
        ZegoUnityUtils.checkGlErrorES3("glUniform1i mSamplerLoc");
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix"), 1, false, mvpMatrix, 0);
        ZegoUnityUtils.checkGlErrorES3("glUniformMatrix4fv mvpMatrixHandle");
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation);
        ZegoUnityUtils.checkGlErrorES3("glDisableVertexAttribArray positionHandle");
        GLES20.glDisableVertexAttribArray(iGlGetAttribLocation2);
        ZegoUnityUtils.checkGlErrorES3("glDisableVertexAttribArray maTextureHandle");
        GLES20.glBindTexture(3553, 0);
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getTextureID() {
        return this.mTextureID;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public void initShader() {
        int i = this.esVersion;
        if (i == 0) {
            this.mVertexCode = VERTEX_SHADER_STRING;
            this.mFragmentCode = FRAGMENT_SHADER_STRING;
        } else if (i == 1) {
            this.mVertexCode = VERTEX_SHADER_STRING_ES3;
            this.mFragmentCode = FRAGMENT_SHADER_STRING_ES3;
        }
    }

    public void initVertex() {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(squareCoords.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        this.vertexBuffer = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(squareCoords);
        this.vertexBuffer.position(0);
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(squareCoordsES3.length * 4);
        byteBufferAllocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer2 = byteBufferAllocateDirect2.asFloatBuffer();
        this.vertexBufferES3 = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(squareCoordsES3);
        this.vertexBufferES3.position(0);
        ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(this.drawOrder.length * 2);
        byteBufferAllocateDirect3.order(ByteOrder.nativeOrder());
        ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect3.asShortBuffer();
        this.drawListBuffer = shortBufferAsShortBuffer;
        shortBufferAsShortBuffer.put(this.drawOrder);
        this.drawListBuffer.position(0);
        ByteBuffer byteBufferAllocateDirect4 = ByteBuffer.allocateDirect(this.uvs.length * 4);
        byteBufferAllocateDirect4.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer3 = byteBufferAllocateDirect4.asFloatBuffer();
        this.uvBuffer = floatBufferAsFloatBuffer3;
        floatBufferAsFloatBuffer3.put(this.uvs);
        this.uvBuffer.position(0);
    }

    public void setTextureID(int textureID) {
        this.mTextureID = textureID;
    }
}
