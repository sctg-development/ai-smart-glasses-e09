package defpackage;

import android.location.GnssStatus;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
@fpd({fpd.a.LIBRARY})
public class mv6 extends lv6 {
    public final GnssStatus i;

    @smd(26)
    public static class a {
        private a() {
        }

        @la4
        public static float a(GnssStatus gnssStatus, int i) {
            return gnssStatus.getCarrierFrequencyHz(i);
        }

        @la4
        public static boolean b(GnssStatus gnssStatus, int i) {
            return gnssStatus.hasCarrierFrequencyHz(i);
        }
    }

    @smd(30)
    public static class b {
        private b() {
        }

        @la4
        public static float a(GnssStatus gnssStatus, int i) {
            return gnssStatus.getBasebandCn0DbHz(i);
        }

        @la4
        public static boolean b(GnssStatus gnssStatus, int i) {
            return gnssStatus.hasBasebandCn0DbHz(i);
        }
    }

    public mv6(Object obj) {
        this.i = (GnssStatus) fqc.checkNotNull((GnssStatus) obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mv6) {
            return this.i.equals(((mv6) obj).i);
        }
        return false;
    }

    @Override // defpackage.lv6
    public float getAzimuthDegrees(int i) {
        return this.i.getAzimuthDegrees(i);
    }

    @Override // defpackage.lv6
    public float getBasebandCn0DbHz(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            return b.a(this.i, i);
        }
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lv6
    public float getCarrierFrequencyHz(int i) {
        return a.a(this.i, i);
    }

    @Override // defpackage.lv6
    public float getCn0DbHz(int i) {
        return this.i.getCn0DbHz(i);
    }

    @Override // defpackage.lv6
    public int getConstellationType(int i) {
        return this.i.getConstellationType(i);
    }

    @Override // defpackage.lv6
    public float getElevationDegrees(int i) {
        return this.i.getElevationDegrees(i);
    }

    @Override // defpackage.lv6
    public int getSatelliteCount() {
        return this.i.getSatelliteCount();
    }

    @Override // defpackage.lv6
    public int getSvid(int i) {
        return this.i.getSvid(i);
    }

    @Override // defpackage.lv6
    public boolean hasAlmanacData(int i) {
        return this.i.hasAlmanacData(i);
    }

    @Override // defpackage.lv6
    public boolean hasBasebandCn0DbHz(int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            return b.b(this.i, i);
        }
        return false;
    }

    @Override // defpackage.lv6
    public boolean hasCarrierFrequencyHz(int i) {
        return a.b(this.i, i);
    }

    @Override // defpackage.lv6
    public boolean hasEphemerisData(int i) {
        return this.i.hasEphemerisData(i);
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    @Override // defpackage.lv6
    public boolean usedInFix(int i) {
        return this.i.usedInFix(i);
    }
}
