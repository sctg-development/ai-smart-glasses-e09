package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.eyevue.common.R;
import com.eyevue.glassapp.BuildConfig;
import com.watchfun.base.BaseApplication;
import com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class jl extends AiVoiceNoteBaseParamsProvider {
    public jl(Context context) {
        super(context);
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
    public String getAiSummaryThemeDarkColor() {
        return "theme-dark-yellow";
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
    public String getAiSummaryThemeLightColor() {
        return "theme-dark-yellow";
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
    public String getAppName() {
        return BaseApplication.getInstance().getResources().getString(R.string.app_name);
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getAppType() {
        return hv6.v;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getAppVersion() {
        return BuildConfig.VERSION_NAME;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
    public String getCountryCode() {
        return kxd.getInstance().getString("CURRENT_COUNTRY", "");
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getCustomerId() {
        return hv6.u;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getDeviceName() {
        return hv6.a;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getIsInChina() {
        return u33.l;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getLanguage() {
        String string = kxd.getInstance().getString("CURRENT_LANGUAGE");
        return (TextUtils.isEmpty(string) || kxd.getInstance().getBoolean("IS_FOLLOW_SYSTEM", true)) ? Locale.getDefault().toString() : string;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
    public String getLanguageCode() {
        return kxd.getInstance().getString("CURRENT_LANGUAGE", "");
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getMacAddress() {
        return hv6.b;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getProject() {
        return "";
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
    public String getServiceBaseUrl() {
        return f00.I;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getToken() {
        return kxd.getInstance().getString("KEY_TOKEN");
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getUid() {
        return kxd.getInstance().getString("KEY_UID");
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
    public String getUserId() {
        return kxd.getInstance().getString("SP_USER_ID");
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
    public boolean isForceDarkModel() {
        return true;
    }

    @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
    public boolean isUsingSystemLanguage() {
        return kxd.getInstance().getBoolean("IS_FOLLOW_SYSTEM", true);
    }
}
