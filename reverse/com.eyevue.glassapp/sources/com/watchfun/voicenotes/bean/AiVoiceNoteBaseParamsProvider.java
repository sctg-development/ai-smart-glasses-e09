package com.watchfun.voicenotes.bean;

import android.content.Context;
import defpackage.cq3;
import defpackage.u33;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AiVoiceNoteBaseParamsProvider extends cq3 {
    public AiVoiceNoteBaseParamsProvider(Context context) {
        super(context);
    }

    public abstract String getAiSummaryThemeDarkColor();

    public abstract String getAiSummaryThemeLightColor();

    public abstract String getAppName();

    @Override // defpackage.cq3, defpackage.fd7
    public String getAppType() {
        return "";
    }

    @Override // defpackage.cq3, defpackage.fd7
    public abstract String getAppVersion();

    public abstract String getCountryCode();

    @Override // defpackage.cq3, defpackage.fd7
    public String getCustomerId() {
        return "";
    }

    public int getDefaultNightMode() {
        return -1;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public abstract String getDeviceName();

    @Override // defpackage.cq3, defpackage.fd7
    public abstract String getIsInChina();

    @Override // defpackage.cq3, defpackage.fd7
    public abstract String getLanguage();

    public abstract String getLanguageCode();

    @Override // defpackage.cq3, defpackage.fd7
    public String getLatitude() {
        return u33.l;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public String getLongitude() {
        return u33.l;
    }

    @Override // defpackage.cq3, defpackage.fd7
    public abstract String getMacAddress();

    @Override // defpackage.cq3, defpackage.fd7
    public abstract String getProject();

    public abstract String getServiceBaseUrl();

    @Override // defpackage.cq3, defpackage.fd7
    public String getToken() {
        return "";
    }

    @Override // defpackage.cq3, defpackage.fd7
    public abstract String getUid();

    @Override // defpackage.cq3, defpackage.fd7
    public String getUserId() {
        return "";
    }

    public boolean isAliLanguage() {
        return false;
    }

    public abstract boolean isForceDarkModel();

    public boolean isSupportExportPdf() {
        return false;
    }

    public abstract boolean isUsingSystemLanguage();
}
