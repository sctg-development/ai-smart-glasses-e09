package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class no {

    @dza
    public final String a;

    @dza
    public final String b;

    @dza
    public final String c;

    @dza
    public final String d;

    @dza
    public final bvc e;

    @dza
    public final List<bvc> f;

    public no(@dza String str, @dza String str2, @dza String str3, @dza String str4, @dza bvc bvcVar, @dza List<bvc> list) {
        t08.checkNotNullParameter(str, "packageName");
        t08.checkNotNullParameter(str2, "versionName");
        t08.checkNotNullParameter(str3, "appBuildVersion");
        t08.checkNotNullParameter(str4, "deviceManufacturer");
        t08.checkNotNullParameter(bvcVar, "currentProcessDetails");
        t08.checkNotNullParameter(list, "appProcessDetails");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = bvcVar;
        this.f = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ no copy$default(no noVar, String str, String str2, String str3, String str4, bvc bvcVar, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = noVar.a;
        }
        if ((i & 2) != 0) {
            str2 = noVar.b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = noVar.c;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = noVar.d;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            bvcVar = noVar.e;
        }
        bvc bvcVar2 = bvcVar;
        if ((i & 32) != 0) {
            list = noVar.f;
        }
        return noVar.copy(str, str5, str6, str7, bvcVar2, list);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @dza
    public final String component2() {
        return this.b;
    }

    @dza
    public final String component3() {
        return this.c;
    }

    @dza
    public final String component4() {
        return this.d;
    }

    @dza
    public final bvc component5() {
        return this.e;
    }

    @dza
    public final List<bvc> component6() {
        return this.f;
    }

    @dza
    public final no copy(@dza String str, @dza String str2, @dza String str3, @dza String str4, @dza bvc bvcVar, @dza List<bvc> list) {
        t08.checkNotNullParameter(str, "packageName");
        t08.checkNotNullParameter(str2, "versionName");
        t08.checkNotNullParameter(str3, "appBuildVersion");
        t08.checkNotNullParameter(str4, "deviceManufacturer");
        t08.checkNotNullParameter(bvcVar, "currentProcessDetails");
        t08.checkNotNullParameter(list, "appProcessDetails");
        return new no(str, str2, str3, str4, bvcVar, list);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no)) {
            return false;
        }
        no noVar = (no) obj;
        return t08.areEqual(this.a, noVar.a) && t08.areEqual(this.b, noVar.b) && t08.areEqual(this.c, noVar.c) && t08.areEqual(this.d, noVar.d) && t08.areEqual(this.e, noVar.e) && t08.areEqual(this.f, noVar.f);
    }

    @dza
    public final String getAppBuildVersion() {
        return this.c;
    }

    @dza
    public final List<bvc> getAppProcessDetails() {
        return this.f;
    }

    @dza
    public final bvc getCurrentProcessDetails() {
        return this.e;
    }

    @dza
    public final String getDeviceManufacturer() {
        return this.d;
    }

    @dza
    public final String getPackageName() {
        return this.a;
    }

    @dza
    public final String getVersionName() {
        return this.b;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    @dza
    public String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + this.d + ", currentProcessDetails=" + this.e + ", appProcessDetails=" + this.f + ')';
    }
}
