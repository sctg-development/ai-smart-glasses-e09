package defpackage;

import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class mqh {

    @dza
    public final List<iqh> a;

    @dza
    public final Uri b;

    public mqh(@dza List<iqh> list, @dza Uri uri) {
        t08.checkNotNullParameter(list, "webTriggerParams");
        t08.checkNotNullParameter(uri, FirebaseAnalytics.d.z);
        this.a = list;
        this.b = uri;
    }

    @umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
    @dza
    @nrf({"ClassVerificationFailure", "NewApi"})
    public final WebTriggerRegistrationRequest convertToAdServices$ads_adservices_release() {
        lqh.a();
        WebTriggerRegistrationRequest webTriggerRegistrationRequestBuild = kqh.a(iqh.c.convertWebTriggerParams$ads_adservices_release(this.a), this.b).build();
        t08.checkNotNullExpressionValue(webTriggerRegistrationRequestBuild, "Builder(\n               …   )\n            .build()");
        return webTriggerRegistrationRequestBuild;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mqh)) {
            return false;
        }
        mqh mqhVar = (mqh) obj;
        return t08.areEqual(this.a, mqhVar.a) && t08.areEqual(this.b, mqhVar.b);
    }

    @dza
    public final Uri getDestination() {
        return this.b;
    }

    @dza
    public final List<iqh> getWebTriggerParams() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "WebTriggerRegistrationRequest { WebTriggerParams=" + this.a + ", Destination=" + this.b;
    }
}
