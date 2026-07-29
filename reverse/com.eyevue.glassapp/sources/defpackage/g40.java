package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class g40 {

    @dza
    public final String a;

    @dza
    public final String b;

    @dza
    public final String c;

    @dza
    public final String d;

    @dza
    public final u49 e;

    @dza
    public final no f;

    public g40(@dza String str, @dza String str2, @dza String str3, @dza String str4, @dza u49 u49Var, @dza no noVar) {
        t08.checkNotNullParameter(str, "appId");
        t08.checkNotNullParameter(str2, "deviceModel");
        t08.checkNotNullParameter(str3, "sessionSdkVersion");
        t08.checkNotNullParameter(str4, "osVersion");
        t08.checkNotNullParameter(u49Var, "logEnvironment");
        t08.checkNotNullParameter(noVar, "androidAppInfo");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = u49Var;
        this.f = noVar;
    }

    public static /* synthetic */ g40 copy$default(g40 g40Var, String str, String str2, String str3, String str4, u49 u49Var, no noVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = g40Var.a;
        }
        if ((i & 2) != 0) {
            str2 = g40Var.b;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = g40Var.c;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = g40Var.d;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            u49Var = g40Var.e;
        }
        u49 u49Var2 = u49Var;
        if ((i & 32) != 0) {
            noVar = g40Var.f;
        }
        return g40Var.copy(str, str5, str6, str7, u49Var2, noVar);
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
    public final u49 component5() {
        return this.e;
    }

    @dza
    public final no component6() {
        return this.f;
    }

    @dza
    public final g40 copy(@dza String str, @dza String str2, @dza String str3, @dza String str4, @dza u49 u49Var, @dza no noVar) {
        t08.checkNotNullParameter(str, "appId");
        t08.checkNotNullParameter(str2, "deviceModel");
        t08.checkNotNullParameter(str3, "sessionSdkVersion");
        t08.checkNotNullParameter(str4, "osVersion");
        t08.checkNotNullParameter(u49Var, "logEnvironment");
        t08.checkNotNullParameter(noVar, "androidAppInfo");
        return new g40(str, str2, str3, str4, u49Var, noVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g40)) {
            return false;
        }
        g40 g40Var = (g40) obj;
        return t08.areEqual(this.a, g40Var.a) && t08.areEqual(this.b, g40Var.b) && t08.areEqual(this.c, g40Var.c) && t08.areEqual(this.d, g40Var.d) && this.e == g40Var.e && t08.areEqual(this.f, g40Var.f);
    }

    @dza
    public final no getAndroidAppInfo() {
        return this.f;
    }

    @dza
    public final String getAppId() {
        return this.a;
    }

    @dza
    public final String getDeviceModel() {
        return this.b;
    }

    @dza
    public final u49 getLogEnvironment() {
        return this.e;
    }

    @dza
    public final String getOsVersion() {
        return this.d;
    }

    @dza
    public final String getSessionSdkVersion() {
        return this.c;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    @dza
    public String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + this.b + ", sessionSdkVersion=" + this.c + ", osVersion=" + this.d + ", logEnvironment=" + this.e + ", androidAppInfo=" + this.f + ')';
    }
}
