package defpackage;

import android.location.GnssStatus;
import android.location.GpsStatus;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public abstract class lv6 {

    @nrf({"InlinedApi"})
    public static final int a = 0;

    @nrf({"InlinedApi"})
    public static final int b = 1;

    @nrf({"InlinedApi"})
    public static final int c = 2;

    @nrf({"InlinedApi"})
    public static final int d = 3;

    @nrf({"InlinedApi"})
    public static final int e = 4;

    @nrf({"InlinedApi"})
    public static final int f = 5;

    @nrf({"InlinedApi"})
    public static final int g = 6;

    @nrf({"InlinedApi"})
    public static final int h = 7;

    public static abstract class a {
        public void onFirstFix(@nu7(from = 0) int i) {
        }

        public void onSatelliteStatusChanged(@kya lv6 lv6Var) {
        }

        public void onStarted() {
        }

        public void onStopped() {
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @kya
    @smd(24)
    public static lv6 wrap(@kya GnssStatus gnssStatus) {
        return new mv6(gnssStatus);
    }

    @it5(from = 0.0d, to = 360.0d)
    public abstract float getAzimuthDegrees(@nu7(from = 0) int i);

    @it5(from = 0.0d, to = 63.0d)
    public abstract float getBasebandCn0DbHz(@nu7(from = 0) int i);

    @it5(from = 0.0d)
    public abstract float getCarrierFrequencyHz(@nu7(from = 0) int i);

    @it5(from = 0.0d, to = 63.0d)
    public abstract float getCn0DbHz(@nu7(from = 0) int i);

    public abstract int getConstellationType(@nu7(from = 0) int i);

    @it5(from = -90.0d, to = 90.0d)
    public abstract float getElevationDegrees(@nu7(from = 0) int i);

    @nu7(from = 0)
    public abstract int getSatelliteCount();

    @nu7(from = 1, to = 200)
    public abstract int getSvid(@nu7(from = 0) int i);

    public abstract boolean hasAlmanacData(@nu7(from = 0) int i);

    public abstract boolean hasBasebandCn0DbHz(@nu7(from = 0) int i);

    public abstract boolean hasCarrierFrequencyHz(@nu7(from = 0) int i);

    public abstract boolean hasEphemerisData(@nu7(from = 0) int i);

    public abstract boolean usedInFix(@nu7(from = 0) int i);

    @kya
    @nrf({"ReferencesDeprecated"})
    public static lv6 wrap(@kya GpsStatus gpsStatus) {
        return new zv6(gpsStatus);
    }
}
