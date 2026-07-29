package defpackage;

import android.adservices.measurement.WebTriggerParams;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class iqh {

    @dza
    public static final a c = new a(null);

    @dza
    public final Uri a;
    public final boolean b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
        @dza
        @nrf({"ClassVerificationFailure", "NewApi"})
        public final List<WebTriggerParams> convertWebTriggerParams$ads_adservices_release(@dza List<iqh> list) {
            t08.checkNotNullParameter(list, "request");
            ArrayList arrayList = new ArrayList();
            for (iqh iqhVar : list) {
                hqh.a();
                WebTriggerParams webTriggerParamsBuild = gqh.a(iqhVar.getRegistrationUri()).setDebugKeyAllowed(iqhVar.getDebugKeyAllowed()).build();
                t08.checkNotNullExpressionValue(webTriggerParamsBuild, "Builder(param.registrati…                 .build()");
                arrayList.add(webTriggerParamsBuild);
            }
            return arrayList;
        }

        private a() {
        }
    }

    public iqh(@dza Uri uri, boolean z) {
        t08.checkNotNullParameter(uri, "registrationUri");
        this.a = uri;
        this.b = z;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iqh)) {
            return false;
        }
        iqh iqhVar = (iqh) obj;
        return t08.areEqual(this.a, iqhVar.a) && this.b == iqhVar.b;
    }

    public final boolean getDebugKeyAllowed() {
        return this.b;
    }

    @dza
    public final Uri getRegistrationUri() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Boolean.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "WebTriggerParams { RegistrationUri=" + this.a + ", DebugKeyAllowed=" + this.b + " }";
    }
}
