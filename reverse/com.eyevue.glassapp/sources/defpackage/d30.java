package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.eyevue.glassapp.BuildConfig;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class d30 extends cq3 {
    public d30(Context context) {
        super(context);
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getAppType() {
        return hv6.v;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getAppVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getCustomerId() {
        return hv6.u;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getDeviceName() {
        return hv6.a;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getIsInChina() {
        return u33.l;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getLanguage() {
        String string = kxd.getInstance().getString(kxd.b.p);
        return (TextUtils.isEmpty(string) || kxd.getInstance().getBoolean("IS_FOLLOW_SYSTEM", true)) ? Locale.getDefault().toString() : string;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getLatitude() {
        return kxd.getInstance().getString("SP_KEY_LOCATION_LATITUDE");
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getLongitude() {
        return kxd.getInstance().getString("SP_KEY_LOCATION_LONGITUDE");
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getMacAddress() {
        return hv6.b;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getProject() {
        return "";
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getToken() {
        return kxd.getInstance().getString("KEY_TOKEN");
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getUid() {
        return kxd.getInstance().getString("KEY_UID");
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getUserId() {
        return kxd.getInstance().getString("SP_USER_ID");
    }
}
