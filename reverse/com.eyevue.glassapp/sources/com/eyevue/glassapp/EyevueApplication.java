package com.eyevue.glassapp;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.blankj.utilcode.util.f;
import com.blankj.utilcode.util.l;
import com.eyevue.glassapp.EyevueApplication;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.utils.AudioManagerUtil;
import com.eyevue.glassapp.utils.GlassesLanguageStorage;
import com.watchfun.base.BaseActivity;
import com.watchfun.base.BaseApplication;
import com.watchfun.transcommon.ILangFileConfig;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.translatemodule.AudioRecorder;
import com.watchfun.translatewebsocket.AudioNewRecorder;
import defpackage.ajb;
import defpackage.b10;
import defpackage.b30;
import defpackage.d07;
import defpackage.d30;
import defpackage.d9g;
import defpackage.dy2;
import defpackage.e10;
import defpackage.e67;
import defpackage.f00;
import defpackage.f9h;
import defpackage.ff4;
import defpackage.g30;
import defpackage.gqd;
import defpackage.hf4;
import defpackage.hv6;
import defpackage.ic3;
import defpackage.id9;
import defpackage.iv6;
import defpackage.iwh;
import defpackage.jl;
import defpackage.kd7;
import defpackage.kxd;
import defpackage.mh8;
import defpackage.n9h;
import defpackage.nh8;
import defpackage.o59;
import defpackage.ol;
import defpackage.rs2;
import defpackage.rua;
import defpackage.udg;
import defpackage.w30;
import defpackage.wdg;
import defpackage.y30;
import defpackage.ygf;
import defpackage.z49;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueApplication extends BaseApplication {
    public static EyevueApplication d;
    public Handler b = new Handler(new Handler.Callback() { // from class: v95
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            return EyevueApplication.lambda$new$0(message);
        }
    });
    public ArrayList<String> c = new ArrayList<>();

    public class a implements d {
        public a() {
        }

        @Override // com.eyevue.glassapp.EyevueApplication.d
        public void onFailure() {
            z49.setUserIp("unknown");
        }

        @Override // com.eyevue.glassapp.EyevueApplication.d
        public void onIpReceived(String ip) {
            z49.setUserIp(ip);
        }
    }

    public class b implements Callback {
        public final /* synthetic */ d a;

        public b(final d val$callback) {
            this.a = val$callback;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
            this.a.onFailure();
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            if (!response.isSuccessful()) {
                this.a.onFailure();
            } else {
                this.a.onIpReceived(response.body().string().trim());
            }
        }
    }

    public class c implements kd7 {
        public c() {
        }

        @Override // defpackage.kd7
        public void postToThread(Runnable task) {
            d9g.post(task);
        }

        @Override // defpackage.kd7
        public <T> String toJson(T obj) {
            return d07.toJson(obj);
        }
    }

    public interface d {
        void onFailure();

        void onIpReceived(String ip);
    }

    public static class e implements ILangFileConfig {
        public final Context a;

        public e(Context context) {
            this.a = context.getApplicationContext();
        }

        @Override // com.watchfun.transcommon.ILangFileConfig
        public String getAiChatLangFileName() {
            return "";
        }

        @Override // com.watchfun.transcommon.ILangFileConfig
        public String getChatGptLangFileName() {
            return y30.getTextFromAssets(this.a, "select_chat_gpt_lang_json.txt");
        }

        @Override // com.watchfun.transcommon.ILangFileConfig
        public String getGptLangFileName() {
            return y30.getTextFromAssets(this.a, iv6.k ? "select_chat_gpt_lang_china_json.txt" : "select_gpt_lang_json.txt");
        }

        @Override // com.watchfun.transcommon.ILangFileConfig
        public String getOfflineLangFileName() {
            return null;
        }

        @Override // com.watchfun.transcommon.ILangFileConfig
        public String getPhotoLangFileName() {
            return y30.getTextFromAssets(this.a, "select_photo_lang_json.txt");
        }

        @Override // com.watchfun.transcommon.ILangFileConfig
        public String getPhotoLeftLangFileName() {
            return y30.getTextFromAssets(this.a, "select_photo_left_lang_json.txt");
        }
    }

    public static EyevueApplication getEyevueApplication() {
        return d;
    }

    private void getPublicIp(final d callback) {
        new OkHttpClient().newCall(new Request.Builder().url("https://api.ipify.org").build()).enqueue(new b(callback));
    }

    private void initBaseLanguage() {
        mh8.setStorage(new GlassesLanguageStorage());
    }

    private void initSdk() {
        l.init(this);
        n9h.initialize(this, true);
        hv6.w = "";
        String str = f00.I;
        hv6.x = true;
        String version = f9h.getVersion(this);
        if (version == null || !version.endsWith("-c")) {
            hv6.t = version;
        } else {
            hv6.t = version.substring(0, version.length() - 2);
        }
        hv6.v = "";
        hv6.u = "";
        b10.initApiData("ai.watchfun.cn", f00.L, f00.M, f00.W, f00.X, str, f00.K, f00.a0, f00.U, f00.Z, f00.Y, e10.s, "", Arrays.asList(e10.b));
        e67.init(new d30(this));
        gqd.initHttpClient(this);
        rua.init(new c());
        wdg.init(this);
        dy2.initialize(this);
        BaseActivity.setThemeDelegate(new w30(), kxd.getInstance().getBoolean("THEME_DARK", false));
        mh8.setStorage(new g30());
        mh8.setLanguage(this);
        AiLangUtil.init(new e(getApplicationContext()));
        rs2.get().enable(this);
        hf4.a aVar = new hf4.a();
        OkHttpClient.Builder builderAddNetworkInterceptor = new OkHttpClient.Builder().addNetworkInterceptor(new ff4());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        hf4.a builder = aVar.setBuilder(builderAddNetworkInterceptor.connectTimeout(15L, timeUnit).readTimeout(10L, timeUnit).writeTimeout(10L, timeUnit));
        ajb.a aVar2 = new ajb.a(this);
        aVar2.connectionFactory(builder);
        aVar2.downloadStrategy(new ic3());
        ajb.setSingletonInstance(aVar2.build());
        id9.a.init(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$new$0(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Runnable)) {
            return false;
        }
        d9g.post((Runnable) obj);
        return false;
    }

    private void updateEvent(String uId, String languageCode, String mac, String deviceName) {
        o59.initEventConfig(f00.P, f00.Q, getString(com.eyevue.common.R.string.app_name), uId, languageCode, mac, deviceName, com.blankj.utilcode.util.b.getAppVersionName());
    }

    private void uploadLogAtStartup(String uId, String languageCode, String mac, String deviceName) {
        File logFile = z49.getLogFile();
        if (logFile == null || !logFile.exists()) {
            return;
        }
        Log.e("chfun", "logFile =" + logFile.getPath());
        o59.initLogConfig(f00.P, f00.O, getString(com.eyevue.common.R.string.app_name), uId, languageCode, mac, deviceName, com.blankj.utilcode.util.b.getAppVersionName());
        o59.uploadLogFileAsync(logFile);
    }

    public Handler getMainHandler() {
        return this.b;
    }

    public ArrayList<String> getMediaUris() {
        return this.c;
    }

    @Override // com.watchfun.base.BaseApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        initSdk();
        d = this;
        boolean z = kxd.getInstance().getBoolean("KEY_DEVICE_PRIVACY_POLICY", false);
        wdg.init(this);
        if (z) {
            ygf.initStatistics(this);
        }
        nh8.setLanguage(this);
        kxd.getInstance().putInt("SP_KEY_PROJECT_TYPE", 2);
        kxd.getInstance().putBoolean("SP_UPDATE_GET", false);
        f.getConfig().setLogSwitch(true);
        String string = kxd.getInstance().getString("KEY_UID");
        if (TextUtils.isEmpty(string)) {
            string = UUID.randomUUID().toString();
        }
        kxd.getInstance().putString("KEY_UID", string);
        z49.init(this, getString(com.eyevue.common.R.string.app_name), string, null);
        getPublicIp(new a());
        String string2 = kxd.getInstance().getString(kxd.b.p);
        boolean z2 = kxd.getInstance().getBoolean("IS_FOLLOW_SYSTEM", true);
        if (TextUtils.isEmpty(string2) || z2) {
            string2 = Locale.getDefault().toString();
        }
        String str = hv6.b;
        String valueEncoded = iwh.getValueEncoded(hv6.a);
        uploadLogAtStartup(string, string2, str, valueEncoded);
        updateEvent(string, string2, str, valueEncoded);
        ModUtils.blecore(this);
        ol.getInstance().init(this, new jl(this));
        AudioRecorder.init(this);
        AudioNewRecorder.init(this);
        AudioManagerUtil.init(this);
        udg.init(this);
        initBaseLanguage();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        b30.shutdown();
    }

    public void post(Runnable run) {
        this.b.post(run);
    }

    public void setMediaUris(ArrayList<String> mediaUris) {
        this.c = mediaUris;
    }
}
