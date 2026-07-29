package defpackage;

import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface iu6 {
    lu6 createBuffersForTexture(int i, int i2, int i3) throws mu6.a;

    EGLContext createEglContext(EGLDisplay eGLDisplay, @nu7(from = 2, to = 3) int i, int[] iArr) throws mu6.a;

    EGLSurface createEglSurface(EGLDisplay eGLDisplay, Object obj, int i, boolean z) throws mu6.a;

    EGLSurface createFocusedPlaceholderEglSurface(EGLContext eGLContext, EGLDisplay eGLDisplay) throws mu6.a;

    void release(EGLDisplay eGLDisplay) throws mu6.a;
}
