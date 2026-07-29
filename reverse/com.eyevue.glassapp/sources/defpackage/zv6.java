package defpackage;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class zv6 extends lv6 {
    public static final int n = 0;
    public static final int o = 32;
    public static final int p = 33;
    public static final int q = 64;
    public static final int r = -87;
    public static final int s = 64;
    public static final int t = 24;
    public static final int u = 193;
    public static final int v = 200;
    public static final int w = 200;
    public static final int x = 35;
    public final GpsStatus i;

    @k07("mWrapped")
    public int j;

    @k07("mWrapped")
    public Iterator<GpsSatellite> k;

    @k07("mWrapped")
    public int l;

    @k07("mWrapped")
    public GpsSatellite m;

    public zv6(GpsStatus gpsStatus) {
        GpsStatus gpsStatus2 = (GpsStatus) fqc.checkNotNull(gpsStatus);
        this.i = gpsStatus2;
        this.j = -1;
        this.k = gpsStatus2.getSatellites().iterator();
        this.l = -1;
        this.m = null;
    }

    private static int getConstellationFromPrn(int i) {
        if (i > 0 && i <= 32) {
            return 1;
        }
        if (i >= 33 && i <= 64) {
            return 2;
        }
        if (i > 64 && i <= 88) {
            return 3;
        }
        if (i <= 200 || i > 235) {
            return (i < 193 || i > 200) ? 0 : 4;
        }
        return 5;
    }

    private GpsSatellite getSatellite(int i) {
        GpsSatellite gpsSatellite;
        synchronized (this.i) {
            try {
                if (i < this.l) {
                    this.k = this.i.getSatellites().iterator();
                    this.l = -1;
                }
                while (true) {
                    int i2 = this.l;
                    if (i2 >= i) {
                        break;
                    }
                    this.l = i2 + 1;
                    if (!this.k.hasNext()) {
                        this.m = null;
                        break;
                    }
                    this.m = this.k.next();
                }
                gpsSatellite = this.m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return (GpsSatellite) fqc.checkNotNull(gpsSatellite);
    }

    private static int getSvidFromPrn(int i) {
        int constellationFromPrn = getConstellationFromPrn(i);
        if (constellationFromPrn == 2) {
            return i + 87;
        }
        if (constellationFromPrn != 3) {
            return constellationFromPrn != 5 ? i : i - 200;
        }
        return i - 64;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zv6) {
            return this.i.equals(((zv6) obj).i);
        }
        return false;
    }

    @Override // defpackage.lv6
    public float getAzimuthDegrees(int i) {
        return getSatellite(i).getAzimuth();
    }

    @Override // defpackage.lv6
    public float getBasebandCn0DbHz(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lv6
    public float getCarrierFrequencyHz(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lv6
    public float getCn0DbHz(int i) {
        return getSatellite(i).getSnr();
    }

    @Override // defpackage.lv6
    public int getConstellationType(int i) {
        return getConstellationFromPrn(getSatellite(i).getPrn());
    }

    @Override // defpackage.lv6
    public float getElevationDegrees(int i) {
        return getSatellite(i).getElevation();
    }

    @Override // defpackage.lv6
    public int getSatelliteCount() {
        int i;
        synchronized (this.i) {
            try {
                if (this.j == -1) {
                    for (GpsSatellite gpsSatellite : this.i.getSatellites()) {
                        this.j++;
                    }
                    this.j++;
                }
                i = this.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    @Override // defpackage.lv6
    public int getSvid(int i) {
        return getSvidFromPrn(getSatellite(i).getPrn());
    }

    @Override // defpackage.lv6
    public boolean hasAlmanacData(int i) {
        return getSatellite(i).hasAlmanac();
    }

    @Override // defpackage.lv6
    public boolean hasBasebandCn0DbHz(int i) {
        return false;
    }

    @Override // defpackage.lv6
    public boolean hasCarrierFrequencyHz(int i) {
        return false;
    }

    @Override // defpackage.lv6
    public boolean hasEphemerisData(int i) {
        return getSatellite(i).hasEphemeris();
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    @Override // defpackage.lv6
    public boolean usedInFix(int i) {
        return getSatellite(i).usedInFix();
    }
}
