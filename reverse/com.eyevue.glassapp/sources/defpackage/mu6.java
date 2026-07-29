package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Build;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class mu6 {
    public static final int a = 4;

    @fpd({fpd.a.LIBRARY_GROUP})
    public static final int b = 4096;
    public static final float c = 2.0f;
    public static final long f = 0;
    public static final String g = "EGL_EXT_protected_content";
    public static final String h = "EGL_KHR_surfaceless_context";
    public static final String i = "GL_EXT_YUV_target";
    public static final String j = "EGL_EXT_gl_colorspace_bt2020_pq";
    public static final String k = "EGL_EXT_gl_colorspace_bt2020_hlg";
    public static final int[] d = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
    public static final int[] e = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};
    public static final int l = 12445;
    public static final int m = 13120;
    public static final int[] n = {l, m, 12344, 12344};
    public static final int o = 13632;
    public static final int[] p = {l, o, 12344, 12344};
    public static final int[] q = {12344};

    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    private mu6() {
    }

    private static void assertValidTextureSize(int i2, int i3) throws a {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i4 = iArr[0];
        r80.checkState(i4 > 0, "Create a OpenGL context first or run the GL methods on an OpenGL thread.");
        if (i2 < 0 || i3 < 0) {
            throw new a("width or height is less than 0");
        }
        if (i2 > i4 || i3 > i4) {
            throw new a("width or height is greater than GL_MAX_TEXTURE_SIZE " + i4);
        }
    }

    public static void awaitSyncObject(long j2) throws a {
        if (j2 == 0) {
            GLES20.glFinish();
        } else {
            GLES30.glWaitSync(j2, 0, -1L);
            checkGlError();
        }
    }

    public static void bindTexture(int i2, int i3, int i4) throws a {
        GLES20.glBindTexture(i2, i3);
        checkGlError();
        GLES20.glTexParameteri(i2, 10240, i4);
        checkGlError();
        GLES20.glTexParameteri(i2, 10241, i4);
        checkGlError();
        GLES20.glTexParameteri(i2, 10242, 33071);
        checkGlError();
        GLES20.glTexParameteri(i2, 10243, 33071);
        checkGlError();
    }

    public static void blitFrameBuffer(int i2, ku6 ku6Var, int i3, ku6 ku6Var2) throws a {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        checkGlError();
        GLES20.glBindFramebuffer(36008, i2);
        checkGlError();
        GLES20.glBindFramebuffer(36009, i3);
        checkGlError();
        GLES30.glBlitFramebuffer(ku6Var.a, ku6Var.b, ku6Var.c, ku6Var.d, ku6Var2.a, ku6Var2.b, ku6Var2.c, ku6Var2.d, 16384, ij1.I3);
        checkGlError();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        checkGlError();
    }

    private static void checkEglException(String str) throws a {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new a(str + ", error code: 0x" + Integer.toHexString(iEglGetError));
    }

    public static void checkGlError() throws a {
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z) {
                sb.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb.append("glError: ");
            sb.append(strGluErrorString);
            z = true;
        }
        if (z) {
            throw new a(sb.toString());
        }
    }

    public static void checkGlException(boolean z, String str) throws a {
        if (!z) {
            throw new a(str);
        }
    }

    public static void clearFocusedBuffers() throws a {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClear(16640);
        checkGlError();
    }

    public static float[] create4x4IdentityMatrix() {
        float[] fArr = new float[16];
        setToIdentity(fArr);
        return fArr;
    }

    public static FloatBuffer createBuffer(float[] fArr) {
        return (FloatBuffer) createBuffer(fArr.length).put(fArr).flip();
    }

    public static EGLContext createEglContext(EGLDisplay eGLDisplay) throws a {
        return createEglContext(EGL14.EGL_NO_CONTEXT, eGLDisplay, 2, d);
    }

    public static EGLSurface createEglSurface(EGLDisplay eGLDisplay, Object obj, int i2, boolean z) throws a {
        int[] iArr;
        int[] iArr2;
        if (i2 == 3 || i2 == 10) {
            iArr = d;
            iArr2 = q;
        } else {
            if (i2 != 7 && i2 != 6) {
                throw new IllegalArgumentException("Unsupported color transfer: " + i2);
            }
            iArr = e;
            if (z) {
                iArr2 = q;
            } else if (i2 == 6) {
                if (!isBt2020PqExtensionSupported()) {
                    throw new a("BT.2020 PQ OpenGL output isn't supported.");
                }
                iArr2 = n;
            } else {
                if (!isBt2020HlgExtensionSupported()) {
                    throw new a("BT.2020 HLG OpenGL output isn't supported.");
                }
                iArr2 = p;
            }
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, getEglConfig(eGLDisplay, iArr), obj, iArr2, 0);
        checkEglException("Error creating a new EGL surface");
        return eGLSurfaceEglCreateWindowSurface;
    }

    public static int createExternalTexture() throws a {
        int iGenerateTexture = generateTexture();
        bindTexture(36197, iGenerateTexture, ij1.I3);
        return iGenerateTexture;
    }

    public static int createFboForTexture(int i2) throws a {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        checkGlError();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        checkGlError();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        checkGlError();
        return iArr[0];
    }

    public static EGLSurface createFocusedPlaceholderEglSurface(EGLContext eGLContext, EGLDisplay eGLDisplay) throws a {
        EGLSurface eGLSurfaceCreatePbufferSurface = isSurfacelessContextExtensionSupported() ? EGL14.EGL_NO_SURFACE : createPbufferSurface(eGLDisplay, 1, 1, d);
        focusEglSurface(eGLDisplay, eGLContext, eGLSurfaceCreatePbufferSurface, 1, 1);
        return eGLSurfaceCreatePbufferSurface;
    }

    public static long createGlSyncFence() throws a {
        if (getContextMajorVersion() < 3) {
            return 0L;
        }
        long jGlFenceSync = GLES30.glFenceSync(37143, 0);
        checkGlError();
        GLES20.glFlush();
        checkGlError();
        return jGlFenceSync;
    }

    private static EGLSurface createPbufferSurface(EGLDisplay eGLDisplay, int i2, int i3, int[] iArr) throws a {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, getEglConfig(eGLDisplay, iArr), new int[]{12375, i2, 12374, i3, 12344}, 0);
        checkEglException("Error creating a new EGL Pbuffer surface");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    public static int createPixelBufferObject(int i2) throws a {
        int[] iArr = new int[1];
        GLES20.glGenBuffers(1, iArr, 0);
        checkGlError();
        GLES20.glBindBuffer(35051, iArr[0]);
        checkGlError();
        GLES20.glBufferData(35051, i2, null, 35049);
        checkGlError();
        GLES20.glBindBuffer(35051, 0);
        checkGlError();
        return iArr[0];
    }

    public static int createRgb10A2Texture(int i2, int i3) throws a {
        return createTextureUninitialized(i2, i3, 32857, 33640);
    }

    public static int createTexture(Bitmap bitmap) throws a {
        int iGenerateTexture = generateTexture();
        setTexture(iGenerateTexture, bitmap);
        return iGenerateTexture;
    }

    private static int createTextureUninitialized(int i2, int i3, int i4, int i5) throws a {
        assertValidTextureSize(i2, i3);
        int iGenerateTexture = generateTexture();
        bindTexture(3553, iGenerateTexture, ij1.I3);
        GLES20.glTexImage2D(3553, 0, i4, i2, i3, 0, 6408, i5, null);
        checkGlError();
        return iGenerateTexture;
    }

    public static float[] createVertexBuffer(List<float[]> list) {
        float[] fArr = new float[list.size() * 4];
        for (int i2 = 0; i2 < list.size(); i2++) {
            System.arraycopy(list.get(i2), 0, fArr, i2 * 4, 4);
        }
        return fArr;
    }

    public static void deleteBuffer(int i2) throws a {
        GLES20.glDeleteBuffers(1, new int[]{i2}, 0);
        checkGlError();
    }

    public static void deleteFbo(int i2) throws a {
        GLES20.glDeleteFramebuffers(1, new int[]{i2}, 0);
        checkGlError();
    }

    public static void deleteRbo(int i2) throws a {
        GLES20.glDeleteRenderbuffers(1, new int[]{i2}, 0);
        checkGlError();
    }

    public static void deleteSyncObject(long j2) throws a {
        deleteSyncObjectQuietly(j2);
        checkGlError();
    }

    public static void deleteSyncObjectQuietly(long j2) {
        GLES30.glDeleteSync(j2);
    }

    public static void deleteTexture(int i2) throws a {
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        checkGlError();
    }

    public static void destroyEglContext(@l1b EGLDisplay eGLDisplay, @l1b EGLContext eGLContext) throws a {
        if (eGLDisplay == null || eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        checkEglException("Error releasing context");
        if (eGLContext != null && !eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext(eGLDisplay, eGLContext);
            checkEglException("Error destroying context");
        }
        EGL14.eglReleaseThread();
        checkEglException("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        checkEglException("Error terminating display");
    }

    public static void destroyEglSurface(@l1b EGLDisplay eGLDisplay, @l1b EGLSurface eGLSurface) throws a {
        if (eGLDisplay == null || eGLDisplay.equals(EGL14.EGL_NO_DISPLAY) || eGLSurface == null || eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
            return;
        }
        EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
        checkEglException("Error destroying surface");
    }

    public static void focusEglSurface(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i2, int i3) throws a {
        focusRenderTarget(eGLDisplay, eGLContext, eGLSurface, 0, i2, i3);
    }

    public static void focusFramebuffer(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i2, int i3, int i4) throws a {
        focusRenderTarget(eGLDisplay, eGLContext, eGLSurface, i2, i3, i4);
    }

    public static void focusFramebufferUsingCurrentContext(int i2, int i3, int i4) throws a {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i2) {
            GLES20.glBindFramebuffer(36160, i2);
        }
        checkGlError();
        GLES20.glViewport(0, 0, i3, i4);
        checkGlError();
    }

    private static void focusRenderTarget(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i2, int i3, int i4) throws a {
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        checkEglException("Error making context current");
        focusFramebufferUsingCurrentContext(i2, i3, i4);
    }

    public static int generateTexture() throws a {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        checkGlError();
        return iArr[0];
    }

    public static long getContextMajorVersion() throws a {
        int[] iArr = new int[1];
        EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, iArr, 0);
        checkGlError();
        return iArr[0];
    }

    public static EGLContext getCurrentContext() {
        return EGL14.eglGetCurrentContext();
    }

    public static EGLDisplay getDefaultEglDisplay() throws a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        checkGlException(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
        checkGlException(EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
        checkGlError();
        return eGLDisplayEglGetDisplay;
    }

    private static EGLConfig getEglConfig(EGLDisplay eGLDisplay, int[] iArr) throws a {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        throw new a("eglChooseConfig failed.");
    }

    public static float[] getNormalizedCoordinateBounds() {
        return new float[]{-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public static float[] getTextureCoordinateBounds() {
        return new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    }

    public static boolean isBt2020HlgExtensionSupported() throws a {
        return isExtensionSupported(k);
    }

    public static boolean isBt2020PqExtensionSupported() throws a {
        return Build.VERSION.SDK_INT >= 33 && isExtensionSupported(j);
    }

    public static boolean isColorTransferSupported(int i2) throws a {
        if (i2 == 6) {
            return isBt2020PqExtensionSupported();
        }
        if (i2 == 7) {
            return isBt2020HlgExtensionSupported();
        }
        return true;
    }

    private static boolean isExtensionSupported(String str) throws a {
        String strEglQueryString = EGL14.eglQueryString(getDefaultEglDisplay(), 12373);
        return strEglQueryString != null && strEglQueryString.contains(str);
    }

    public static boolean isProtectedContentExtensionSupported(Context context) throws a {
        return isExtensionSupported(g);
    }

    public static boolean isSurfacelessContextExtensionSupported() throws a {
        return isExtensionSupported(h);
    }

    public static boolean isYuvTargetExtensionSupported() {
        String strGlGetString;
        if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
            try {
                EGLDisplay defaultEglDisplay = getDefaultEglDisplay();
                EGLContext eGLContextCreateEglContext = createEglContext(defaultEglDisplay);
                createFocusedPlaceholderEglSurface(eGLContextCreateEglContext, defaultEglDisplay);
                strGlGetString = GLES20.glGetString(7939);
                destroyEglContext(defaultEglDisplay, eGLContextCreateEglContext);
            } catch (a unused) {
                return false;
            }
        } else {
            strGlGetString = GLES20.glGetString(7939);
        }
        return strGlGetString != null && strGlGetString.contains(i);
    }

    @smd(24)
    public static ByteBuffer mapPixelBufferObject(int i2, int i3) throws a {
        GLES20.glBindBuffer(35051, i2);
        checkGlError();
        ByteBuffer byteBuffer = (ByteBuffer) GLES30.glMapBufferRange(35051, 0, i3, 1);
        checkGlError();
        GLES20.glBindBuffer(35051, 0);
        checkGlError();
        return byteBuffer;
    }

    @smd(24)
    public static void schedulePixelBufferRead(int i2, int i3, int i4, int i5) throws a {
        focusFramebufferUsingCurrentContext(i2, i3, i4);
        GLES20.glBindBuffer(35051, i5);
        checkGlError();
        GLES30.glReadBuffer(36064);
        GLES30.glReadPixels(0, 0, i3, i4, 6408, 5121, 0);
        checkGlError();
        GLES20.glBindBuffer(35051, 0);
        checkGlError();
    }

    public static void setTexture(int i2, Bitmap bitmap) throws a {
        assertValidTextureSize(bitmap.getWidth(), bitmap.getHeight());
        bindTexture(3553, i2, ij1.I3);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        checkGlError();
    }

    public static void setToIdentity(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }

    @smd(24)
    public static void unmapPixelBufferObject(int i2) throws a {
        GLES20.glBindBuffer(35051, i2);
        checkGlError();
        GLES30.glUnmapBuffer(35051);
        checkGlError();
        GLES20.glBindBuffer(35051, 0);
        checkGlError();
    }

    private static FloatBuffer createBuffer(int i2) {
        return ByteBuffer.allocateDirect(i2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    public static EGLContext createEglContext(EGLContext eGLContext, EGLDisplay eGLDisplay, @nu7(from = 2, to = 3) int i2, int[] iArr) throws a {
        boolean z = true;
        r80.checkArgument(Arrays.equals(iArr, d) || Arrays.equals(iArr, e));
        if (i2 != 2 && i2 != 3) {
            z = false;
        }
        r80.checkArgument(z);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, getEglConfig(eGLDisplay, iArr), eGLContext, new int[]{12440, i2, 12344}, 0);
        if (eGLContextEglCreateContext != null && !eGLContextEglCreateContext.equals(EGL14.EGL_NO_CONTEXT)) {
            checkGlError();
            return eGLContextEglCreateContext;
        }
        EGL14.eglTerminate(eGLDisplay);
        throw new a("eglCreateContext() failed to create a valid context. The device may not support EGL version " + i2);
    }

    public static int createTexture(int i2, int i3, boolean z) throws a {
        if (z) {
            return createTextureUninitialized(i2, i3, 34842, 5131);
        }
        return createTextureUninitialized(i2, i3, 6408, 5121);
    }
}
