package defpackage;

import android.app.Application;
import android.text.TextUtils;
import com.watchfun.voicenotes.api.AiVoiceNoteApi;
import com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider;

/* JADX INFO: loaded from: classes6.dex */
public class ol {
    public Application a;
    public boolean b;
    public AiVoiceNoteBaseParamsProvider c;

    public static final class b {
        public static final ol a = new ol();

        private b() {
        }
    }

    public static ol getInstance() {
        return b.a;
    }

    private void initMp3Record(Application application) {
        ibd.getInstance().init(application, false);
    }

    public String getAiSummaryThemeDarkColor() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getAiSummaryThemeDarkColor() : "";
    }

    public String getAiSummaryThemeLightColor() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getAiSummaryThemeLightColor() : "";
    }

    public Application getAppContext() {
        return this.a;
    }

    public String getAppName() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getAppName() : "";
    }

    public String getAppVersion() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getAppVersion() : "";
    }

    public String getCountryCode() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getCountryCode() : "cn";
    }

    public String getCustomerId() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getCustomerId() : "";
    }

    public int getDefaultNightMode() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        if (aiVoiceNoteBaseParamsProvider != null) {
            return aiVoiceNoteBaseParamsProvider.getDefaultNightMode();
        }
        return -1;
    }

    public String getDeviceName() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        if (aiVoiceNoteBaseParamsProvider == null) {
            return "";
        }
        String deviceName = aiVoiceNoteBaseParamsProvider.getDeviceName();
        return !TextUtils.isEmpty(deviceName) ? deviceName : "";
    }

    public String getIsInChina() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getIsInChina() : "";
    }

    public String getLanguage() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getLanguage() : "";
    }

    public String getLanguageCode() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getLanguageCode() : "zh";
    }

    public String getMacAddress() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getMacAddress() : "";
    }

    public String getToken() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getToken() : "";
    }

    public String getUid() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getUid() : "";
    }

    public String getUserId() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        return aiVoiceNoteBaseParamsProvider != null ? aiVoiceNoteBaseParamsProvider.getUserId() : "";
    }

    public void init(Application application, AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider) {
        this.a = application;
        if (aiVoiceNoteBaseParamsProvider == null) {
            return;
        }
        this.c = aiVoiceNoteBaseParamsProvider;
        AiVoiceNoteApi.BASE_URL = wc4.getInstance().getCurrentDomain();
        r59.d("RetrofitUtil", "init BASE_URL =" + aiVoiceNoteBaseParamsProvider.getServiceBaseUrl());
        r59.d("RetrofitUtil", "init url =" + wc4.getInstance().getCurrentDomain());
        if (!this.b) {
            udg.init(application);
            fqd.initHttpClient(application);
            e67.init(aiVoiceNoteBaseParamsProvider);
            dy2.initialize(application);
            initMp3Record(application);
        }
        this.b = true;
    }

    public boolean isAliLanguage() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        if (aiVoiceNoteBaseParamsProvider != null) {
            return aiVoiceNoteBaseParamsProvider.isAliLanguage();
        }
        return false;
    }

    public boolean isForceDarkModel() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        if (aiVoiceNoteBaseParamsProvider != null) {
            return aiVoiceNoteBaseParamsProvider.isForceDarkModel();
        }
        return true;
    }

    public boolean isSupportExportPdf() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        if (aiVoiceNoteBaseParamsProvider != null) {
            return aiVoiceNoteBaseParamsProvider.isSupportExportPdf();
        }
        return false;
    }

    public boolean isUsingSystemLanguage() {
        AiVoiceNoteBaseParamsProvider aiVoiceNoteBaseParamsProvider = this.c;
        if (aiVoiceNoteBaseParamsProvider != null) {
            return aiVoiceNoteBaseParamsProvider.isUsingSystemLanguage();
        }
        return true;
    }

    private ol() {
        this.b = false;
    }
}
