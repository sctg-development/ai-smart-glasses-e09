package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Log;
import com.blankj.utilcode.util.l;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class tr5 {
    public static Camera a;
    public static SurfaceTexture b;

    private tr5() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void destroy() {
        Camera camera = a;
        if (camera == null) {
            return;
        }
        camera.release();
        b = null;
        a = null;
    }

    private static boolean init() {
        if (a == null) {
            try {
                a = Camera.open(0);
                b = new SurfaceTexture(0);
            } catch (Throwable th) {
                Log.e("FlashlightUtils", "init failed: ", th);
                return false;
            }
        }
        if (a != null) {
            return true;
        }
        Log.e("FlashlightUtils", "init failed.");
        return false;
    }

    public static boolean isFlashlightEnable() {
        return l.getApp().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    public static boolean isFlashlightOn() {
        if (init()) {
            return "torch".equals(a.getParameters().getFlashMode());
        }
        return false;
    }

    public static void setFlashlightStatus(boolean z) {
        if (init()) {
            Camera.Parameters parameters = a.getParameters();
            if (!z) {
                if (ri3.e.equals(parameters.getFlashMode())) {
                    return;
                }
                parameters.setFlashMode(ri3.e);
                a.setParameters(parameters);
                return;
            }
            if ("torch".equals(parameters.getFlashMode())) {
                return;
            }
            try {
                a.setPreviewTexture(b);
                a.startPreview();
                parameters.setFlashMode("torch");
                a.setParameters(parameters);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
