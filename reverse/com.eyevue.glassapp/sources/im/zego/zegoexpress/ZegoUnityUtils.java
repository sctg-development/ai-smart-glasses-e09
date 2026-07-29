package im.zego.zegoexpress;

import android.opengl.GLES20;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class ZegoUnityUtils {
    public static final String TAG = "ZegoUnityUtils";

    public static void checkGlError(String op) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        Log.e(TAG, op + ": glError " + iGlGetError);
        throw new RuntimeException(op + ": glError " + iGlGetError);
    }

    public static void checkGlErrorES3(String op) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        Log.e(TAG, op + ": glError ES3 " + iGlGetError);
        throw new RuntimeException(op + ": glError ES3 " + iGlGetError);
    }

    public static int loadShader(int type, String shaderCode) {
        int iGlCreateShader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(iGlCreateShader, shaderCode);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            Log.e(TAG, "loadShader ERROR::SHADER::VERTEX::COMPILATION_FAILED\n" + strGlGetShaderInfoLog);
        }
        return iGlCreateShader;
    }

    public static int loadShaderES3(int type, String shaderCode) {
        int iGlCreateShader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(iGlCreateShader, shaderCode);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] == 0) {
            String strGlGetShaderInfoLog = GLES20.glGetShaderInfoLog(iGlCreateShader);
            Log.e(TAG, "loadShaderES3 ERROR::SHADER::VERTEX::COMPILATION_FAILED\n" + strGlGetShaderInfoLog);
        }
        return iGlCreateShader;
    }
}
