package androidx.media3.exoplayer.video.spherical;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.view.Display;
import defpackage.ej6;
import defpackage.k01;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements SensorEventListener {
    public final float[] a = new float[16];
    public final float[] b = new float[16];
    public final float[] c = new float[16];
    public final float[] d = new float[3];
    public final Display e;
    public final InterfaceC0154a[] f;
    public boolean g;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.video.spherical.a$a, reason: collision with other inner class name */
    public interface InterfaceC0154a {
        void onOrientationChange(float[] fArr, float f);
    }

    public a(Display display, InterfaceC0154a... interfaceC0154aArr) {
        this.e = display;
        this.f = interfaceC0154aArr;
    }

    private float extractRoll(float[] fArr) {
        SensorManager.remapCoordinateSystem(fArr, 1, 131, this.b);
        SensorManager.getOrientation(this.b, this.d);
        return this.d[2];
    }

    private void notifyListeners(float[] fArr, float f) {
        for (InterfaceC0154a interfaceC0154a : this.f) {
            interfaceC0154a.onOrientationChange(fArr, f);
        }
    }

    private void recenter(float[] fArr) {
        if (!this.g) {
            ej6.computeRecenterMatrix(this.c, fArr);
            this.g = true;
        }
        float[] fArr2 = this.b;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        Matrix.multiplyMM(fArr, 0, this.b, 0, this.c, 0);
    }

    private void rotateAroundZ(float[] fArr, int i) {
        if (i != 0) {
            int i2 = 129;
            int i3 = 1;
            if (i == 1) {
                i3 = 129;
                i2 = 2;
            } else if (i == 2) {
                i3 = 130;
            } else {
                if (i != 3) {
                    throw new IllegalStateException();
                }
                i2 = 130;
            }
            float[] fArr2 = this.b;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            SensorManager.remapCoordinateSystem(this.b, i2, i3, fArr);
        }
    }

    private static void rotateYtoSky(float[] fArr) {
        Matrix.rotateM(fArr, 0, 90.0f, 1.0f, 0.0f, 0.0f);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    @k01
    public void onSensorChanged(SensorEvent sensorEvent) {
        SensorManager.getRotationMatrixFromVector(this.a, sensorEvent.values);
        rotateAroundZ(this.a, this.e.getRotation());
        float fExtractRoll = extractRoll(this.a);
        rotateYtoSky(this.a);
        recenter(this.a);
        notifyListeners(this.a, fExtractRoll);
    }
}
