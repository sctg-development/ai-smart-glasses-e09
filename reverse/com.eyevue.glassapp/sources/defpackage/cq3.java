package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class cq3 implements fd7 {
    private final Context context;

    public cq3(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // defpackage.fd7
    public String getAppType() {
        throw new UnsupportedOperationException("必须实现 getAppType()");
    }

    @Override // defpackage.fd7
    public String getAppVersion() {
        throw new UnsupportedOperationException("必须实现 getAppVersion()");
    }

    @Override // defpackage.fd7
    public String getCustomerId() {
        throw new UnsupportedOperationException("必须实现 getCustomerId()");
    }

    @Override // defpackage.fd7
    public String getDeviceName() {
        throw new UnsupportedOperationException("必须实现 getDeviceName()");
    }

    @Override // defpackage.fd7
    public String getIsInChina() {
        throw new UnsupportedOperationException("必须实现 getIsInChina()");
    }

    @Override // defpackage.fd7
    public String getLanguage() {
        throw new UnsupportedOperationException("必须实现 getLanguage()");
    }

    @Override // defpackage.fd7
    public String getLatitude() {
        throw new UnsupportedOperationException("必须实现 getLatitude()");
    }

    @Override // defpackage.fd7
    public String getLongitude() {
        throw new UnsupportedOperationException("必须实现 getLongitude()");
    }

    @Override // defpackage.fd7
    public String getMacAddress() {
        throw new UnsupportedOperationException("必须实现 getMacAddress()");
    }

    @Override // defpackage.fd7
    public String getOsType() {
        return "android";
    }

    @Override // defpackage.fd7
    public String getOsVersion() {
        return Build.VERSION.RELEASE;
    }

    @Override // defpackage.fd7
    public String getPhoneBrand() {
        return Build.BRAND;
    }

    @Override // defpackage.fd7
    public String getPhoneModel() {
        return Build.MODEL;
    }

    @Override // defpackage.fd7
    public String getProject() {
        throw new UnsupportedOperationException("必须实现 getProject()");
    }

    @Override // defpackage.fd7
    public String getToken() {
        throw new UnsupportedOperationException("必须实现 getToken()");
    }

    @Override // defpackage.fd7
    public String getUid() {
        throw new UnsupportedOperationException("必须实现 getUid()");
    }

    @Override // defpackage.fd7
    public String getUserId() {
        throw new UnsupportedOperationException("必须实现 getUserId()");
    }
}
