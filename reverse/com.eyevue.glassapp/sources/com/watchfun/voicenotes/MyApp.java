package com.watchfun.voicenotes;

import android.app.Application;
import android.content.Context;
import com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider;
import defpackage.ol;
import defpackage.u33;

/* JADX INFO: loaded from: classes6.dex */
public class MyApp extends Application {

    public class a extends AiVoiceNoteBaseParamsProvider {
        public a(Context context) {
            super(context);
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public String getAiSummaryThemeDarkColor() {
            return "theme-dark-purple";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public String getAiSummaryThemeLightColor() {
            return "theme-light-purple";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public String getAppName() {
            return "CelerTalk";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
        public String getAppVersion() {
            return "V1.1.14";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public String getCountryCode() {
            return "cn";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public int getDefaultNightMode() {
            return 1;
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
        public String getDeviceName() {
            return "Ai-Talk 9366A2";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
        public String getIsInChina() {
            return u33.l;
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
        public String getLanguage() {
            return "zh_Cn";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public String getLanguageCode() {
            return "zh";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
        public String getMacAddress() {
            return "E4:66:E5:93:66:A2";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
        public String getProject() {
            return "2101-9310";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public String getServiceBaseUrl() {
            return "http://test-earjoy.watchfun.cn/api/";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider, defpackage.cq3, defpackage.fd7
        public String getUid() {
            return "93bf3b7b-b50e-4a09-bcd8-332315a91648";
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public boolean isAliLanguage() {
            return false;
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public boolean isForceDarkModel() {
            return false;
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public boolean isSupportExportPdf() {
            return false;
        }

        @Override // com.watchfun.voicenotes.bean.AiVoiceNoteBaseParamsProvider
        public boolean isUsingSystemLanguage() {
            return true;
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        ol.getInstance().init(this, new a(this));
    }
}
