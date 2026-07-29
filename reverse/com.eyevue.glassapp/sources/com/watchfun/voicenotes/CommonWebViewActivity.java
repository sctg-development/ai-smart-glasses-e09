package com.watchfun.voicenotes;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.voicenotes.bean.BleConnectStatusEvent;
import com.watchfun.voicenotes.bean.H5Param;
import com.watchfun.voicenotes.bean.LocalReqHeader;
import com.watchfun.voicenotes.utils.webview.AndroidBridge;
import com.watchfun.voicenotes.utils.webview.WebViewJsExecutor;
import com.watchfun.voicenotes.widget.AiVoiceNoteLoadingView;
import com.watchfun.voicenotes.widget.webview.X5WebView;
import defpackage.b8g;
import defpackage.dh3;
import defpackage.f07;
import defpackage.f9h;
import defpackage.h9;
import defpackage.hfa;
import defpackage.hl;
import defpackage.j43;
import defpackage.j9h;
import defpackage.kj1;
import defpackage.kya;
import defpackage.nrf;
import defpackage.ol;
import defpackage.oqe;
import defpackage.oy8;
import defpackage.pi5;
import defpackage.plh;
import defpackage.r59;
import defpackage.ri5;
import defpackage.wua;
import defpackage.xgb;
import defpackage.yua;
import defpackage.z49;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class CommonWebViewActivity extends BaseActivity<h9> implements xgb<String>, wua.c, ri5.f {
    public static final String M = "FILE_PATH";
    public static final String N = "title";
    public static final String Q = "show_titlebar";
    public static final String X = "url";
    public static final String Y = "id";
    public static final String Z = "file_id";
    public static final String g1 = "CommonWebViewActivity";
    public static final String h1 = "is_set_bg_color";
    public static final String i1 = "from_source_voice_note_details";
    public static final String j1 = "from_source_voice_note_qa";
    public static final String k1 = "from_source";
    public d C;
    public boolean F = true;
    public String H = "";
    public hl L;
    public X5WebView a;
    public String b;
    public String c;
    public String d;
    public String e;
    public wua f;
    public AndroidBridge m;

    public class a implements ValueCallback<String> {
        public a() {
        }

        @Override // android.webkit.ValueCallback
        public void onReceiveValue(String str) {
        }
    }

    public class b extends WebViewClient {
        public b() {
        }

        private String getMimeType(String str) {
            if (str == null) {
                return "application/octet-stream";
            }
            if (str.endsWith(".pcm")) {
                return "audio/x-pcm";
            }
            if (str.endsWith(".mp3")) {
                return hfa.K;
            }
            if (str.endsWith(".wav")) {
                return hfa.k0;
            }
            if (str.endsWith(pi5.c0) || str.endsWith(pi5.d0)) {
                return hfa.V0;
            }
            if (str.endsWith(".png")) {
                return hfa.X0;
            }
            return str.endsWith(z49.c) ? "text/plain" : "application/octet-stream";
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            CommonWebViewActivity.this.saveLocalHeaderToLocalStorageData();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse webResourceResponseInterceptVoiceNoteIndexHtml;
            StringBuilder sb = new StringBuilder();
            sb.append("shouldInterceptRequest: WebResourceRequest ");
            sb.append(webResourceRequest.getUrl().toString());
            r59.d("RetrofitUtil", "setExtra   shouldInterceptRequest uri.toString()=" + webResourceRequest.getUrl().toString());
            String string = webResourceRequest.getUrl().toString();
            if (CommonWebViewActivity.this.isVoiceNoteIndexHtml(string) && (webResourceResponseInterceptVoiceNoteIndexHtml = CommonWebViewActivity.this.interceptVoiceNoteIndexHtml()) != null) {
                return webResourceResponseInterceptVoiceNoteIndexHtml;
            }
            if (string.startsWith(plh.b) && (string.contains(".wav") || string.contains(".mp3"))) {
                try {
                    return new WebResourceResponse(getMimeType(string), "UTF-8", CommonWebViewActivity.this.getContentResolver().openInputStream(webResourceRequest.getUrl()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            r59.d("RetrofitUtil", "setExtra   request.getUrl().toString()=" + webResourceRequest.getUrl().toString());
            webView.loadUrl(webResourceRequest.getUrl().toString());
            return true;
        }
    }

    public class c extends WebChromeClient {
        public c() {
        }

        private String[] addPermission(String[] strArr, String str) {
            String[] strArr2 = new String[strArr.length + 1];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            strArr2[strArr.length] = str;
            return strArr2;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            StringBuilder sb = new StringBuilder();
            sb.append("[ppt:");
            sb.append(consoleMessage.sourceId());
            sb.append(j9h.c);
            sb.append(consoleMessage.lineNumber());
            sb.append("] ");
            sb.append(consoleMessage.message());
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // android.webkit.WebChromeClient
        public void onPermissionRequest(PermissionRequest permissionRequest) {
            super.onPermissionRequest(permissionRequest);
            String[] strArrAddPermission = new String[0];
            for (String str : permissionRequest.getResources()) {
                if (str.equals("android.webkit.resource.CLIPBOARD_READ") || str.equals("android.webkit.resource.CLIPBOARD_WRITE")) {
                    strArrAddPermission = addPermission(strArrAddPermission, str);
                }
            }
            if (strArrAddPermission.length > 0) {
                permissionRequest.grant(strArrAddPermission);
            } else {
                permissionRequest.deny();
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (i >= 100) {
                ((h9) ((BaseActivity) CommonWebViewActivity.this).binding).c.setVisibility(8);
            } else {
                ((h9) ((BaseActivity) CommonWebViewActivity.this).binding).c.setVisibility(0);
                ((h9) ((BaseActivity) CommonWebViewActivity.this).binding).c.setProgress(i);
            }
        }
    }

    public static class d implements xgb<Boolean> {
        public final WeakReference<Activity> a;

        public d(CommonWebViewActivity commonWebViewActivity) {
            this.a = new WeakReference<>(commonWebViewActivity);
        }

        @Override // defpackage.xgb
        public void onChanged(Boolean bool) {
            Activity activity = this.a.get();
            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
            oy8.get(BleConnectStatusEvent.EVENT_KEY_SHOW_DISCONNECT_BT_CONNECT_DIALOG, Boolean.class).post(Boolean.TRUE);
            activity.finish();
        }
    }

    private String escapeJsString(String str) {
        return str == null ? "" : str.replace(kj1.h, "\\\\").replace("'", "\\'");
    }

    private String getUploadId(ri5.g gVar) {
        Map<String, String> map;
        return (gVar == null || (map = gVar.c) == null) ? "" : map.get("id");
    }

    @nrf({"SetJavaScriptEnabled"})
    private void initWebViewSettings() {
        AndroidBridge androidBridge = new AndroidBridge(this);
        this.m = androidBridge;
        androidBridge.setVoiceNoteId(this.e);
        this.a.addJavascriptInterface(this.m, "AndroidBridge");
        WebSettings settings = this.a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setAllowFileAccess(true);
        settings.setAllowContentAccess(true);
        settings.setAllowFileAccessFromFileURLs(true);
        settings.setAllowUniversalAccessFromFileURLs(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDefaultTextEncodingName(dh3.c);
        settings.setDomStorageEnabled(true);
        settings.setDatabasePath(getApplicationContext().getFilesDir().getAbsolutePath() + "/web");
        settings.setDatabaseEnabled(true);
        settings.setSafeBrowsingEnabled(false);
        settings.setMixedContentMode(0);
        WebView.setWebContentsDebuggingEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebResourceResponse interceptVoiceNoteIndexHtml() {
        String strReplace;
        try {
            InputStream inputStreamOpen = getAssets().open("voicenote/index.html");
            try {
                byte[] allBytes = readAllBytes(inputStreamOpen);
                Charset charset = StandardCharsets.UTF_8;
                String str = new String(allBytes, charset);
                String h5ApiDomain = AndroidBridge.getH5ApiDomain();
                String str2 = "<script>try{localStorage.setItem('API_DOMAIN','" + escapeJsString(h5ApiDomain) + "');}catch(e){}</script>";
                if (str.contains("</head>")) {
                    strReplace = str.replace("</head>", str2 + "</head>");
                } else {
                    strReplace = str2 + str;
                }
                r59.d("RetrofitUtil", "inject API_DOMAIN before H5 load, apiDomain=" + h5ApiDomain);
                WebResourceResponse webResourceResponse = new WebResourceResponse("text/html", "UTF-8", new ByteArrayInputStream(strReplace.getBytes(charset)));
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                return webResourceResponse;
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            r59.e(g1, "interceptVoiceNoteIndexHtml failed", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isVoiceNoteIndexHtml(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("file:///android_asset/voicenote/index.html");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissLoading$1() {
        hl hlVar;
        if (isFinishing() || isDestroyed() || (hlVar = this.L) == null || !hlVar.isShowing()) {
            return;
        }
        this.L.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showLoading$0() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        if (this.L == null) {
            this.L = new hl(this, getString(R.string.ai_voice_note_save_common_loading));
        }
        if (this.L.isShowing()) {
            return;
        }
        this.L.show();
    }

    private byte[] readAllBytes(InputStream inputStream) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    private void regUploadFileCallback() {
        if (i1.equalsIgnoreCase(this.H)) {
            ri5.getInstance(this).addListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveLocalHeaderToLocalStorageData() {
        String lowerCase;
        String macAddress = ol.getInstance().getMacAddress();
        String uid = ol.getInstance().getUid();
        String token = ol.getInstance().getToken();
        String userId = ol.getInstance().getUserId();
        String languageCode = ol.getInstance().getLanguageCode();
        String countryCode = ol.getInstance().getCountryCode();
        boolean zIsUsingSystemLanguage = ol.getInstance().isUsingSystemLanguage();
        String isInChina = ol.getInstance().getIsInChina();
        boolean zIsSupportExportPdf = ol.getInstance().isSupportExportPdf();
        boolean zIsAliLanguage = ol.getInstance().isAliLanguage();
        if (TextUtils.isEmpty(languageCode) || zIsUsingSystemLanguage) {
            Locale locale = Locale.getDefault();
            String language = locale.getLanguage();
            String country = locale.getCountry();
            if (TextUtils.isEmpty(country)) {
                lowerCase = language.toLowerCase();
            } else {
                lowerCase = language + "-" + country.replace(j43.m, "-").replace("-#hans", "").toLowerCase();
            }
        } else if (TextUtils.isEmpty(countryCode)) {
            lowerCase = languageCode.replace(j43.m, "-").toLowerCase();
        } else {
            lowerCase = languageCode + "-" + countryCode.toLowerCase();
        }
        LocalReqHeader localReqHeader = new LocalReqHeader();
        localReqHeader.setPhoneBrand(Build.BRAND);
        localReqHeader.setPhoneModel(Build.MODEL);
        localReqHeader.setAppVersion(f9h.getVersion(this));
        localReqHeader.setUserId(userId);
        localReqHeader.setOsType("android");
        localReqHeader.setMac(macAddress);
        localReqHeader.setUid(uid);
        localReqHeader.setToken(token);
        localReqHeader.setAppType("1");
        localReqHeader.setLanguage(lowerCase);
        localReqHeader.setIsInChina(isInChina);
        StringBuilder sb = new StringBuilder();
        sb.append("localStorage.setItem('REQ_HEADER', '" + f07.toJson(localReqHeader) + "');");
        if (ol.getInstance().isForceDarkModel() || b8g.isCurrentlyDark(this)) {
            sb.append("localStorage.setItem('THEME', 'dark');");
        } else {
            sb.append("localStorage.setItem('THEME', 'light');");
        }
        sb.append("localStorage.setItem('IS_LIMIT_TIME', '1');");
        sb.append("localStorage.setItem('THEME_COLOR', '" + b8g.getH5AiSummaryColor(this) + "');");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getH5ApiDomain AndroidBridge.getH5ApiDomain()  =");
        sb2.append(AndroidBridge.getH5ApiDomain());
        r59.d("RetrofitUtil", sb2.toString());
        sb.append("localStorage.setItem('API_DOMAIN', '" + AndroidBridge.getH5ApiDomain() + "');");
        sb.append("localStorage.setItem('IS_ALI_LANGUAGE', '" + (zIsAliLanguage ? 1 : 0) + "');");
        sb.append("localStorage.setItem('isSupportExportPdf', '" + (zIsSupportExportPdf ? 1 : 0) + "');");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("存储数据到H5的localStorage：");
        sb3.append(sb.toString());
        this.a.evaluateJavascript(sb.toString(), new a());
    }

    private void setExtra() {
        Intent intent = getIntent();
        if (intent != null) {
            this.c = intent.getStringExtra(N);
            this.b = intent.getStringExtra("url");
            r59.d("RetrofitUtil", "setExtra   url=" + this.b);
            this.e = intent.getStringExtra("id");
            this.d = intent.getStringExtra("file_id");
            if (this.F) {
                this.F = intent.getBooleanExtra(h1, true);
            }
            this.H = intent.getStringExtra(k1);
            this.d = plh.b + this.d;
            ((h9) this.binding).d.setTitle(this.c);
            if (intent.getBooleanExtra(Q, true)) {
                ((h9) this.binding).d.setVisibility(0);
            } else {
                ((h9) this.binding).d.setVisibility(8);
            }
        }
    }

    private void setupWebViewClients() {
        this.a.setWebViewClient(new b());
        this.a.setWebChromeClient(new c());
    }

    private void unRegUploadFileCallback() {
        if (i1.equalsIgnoreCase(this.H)) {
            ri5.getInstance(this).removeListener(this);
        }
    }

    public void dismissLoading() {
        runOnUiThread(new Runnable() { // from class: sc2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dismissLoading$1();
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        try {
            regUploadFileCallback();
            ((h9) this.binding).b.setVisibility(8);
            String strNetworkType = yua.getInstance().networkType();
            if (!TextUtils.isEmpty(strNetworkType) && !strNetworkType.equals("no_network")) {
                ((h9) this.binding).b.hideAllView();
                String str = this.b;
                r59.d("RetrofitUtil", "setExtra   keys=" + str);
                Uri uri = Uri.parse(str);
                r59.d("RetrofitUtil", "setExtra   uri.toString()=" + uri.toString());
                this.a.loadUrl(uri.toString());
                return;
            }
            ((h9) this.binding).b.showNoNetView();
            ((h9) this.binding).b.setLoadingViewCallBack(new AiVoiceNoteLoadingView.a() { // from class: tc2
                @Override // com.watchfun.voicenotes.widget.AiVoiceNoteLoadingView.a
                public final void onRetry() {
                    this.a.initData();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initVariables() {
        setExtra();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        m(this);
        wua wuaVar = new wua(this);
        this.f = wuaVar;
        wuaVar.setNetworkChangeListener(this);
        ((h9) this.binding).d.hideBottomLine();
        X5WebView x5WebView = new X5WebView(this, null);
        this.a = x5WebView;
        if (this.F) {
            x5WebView.setBackgroundColor(getResources().getColor(R.color.tab_bg));
        }
        ((h9) this.binding).e.addView(this.a, new FrameLayout.LayoutParams(-1, -1));
        initWebViewSettings();
        setupWebViewClients();
        oy8.get("select_language", String.class).observeForever(this);
        this.C = new d(this);
        oy8.get(BleConnectStatusEvent.EVENT_KEY_DISCONNECT_BT_CONNECT, Boolean.class).observe(this, this.C);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public h9 getViewBinding() {
        return h9.inflate(getLayoutInflater());
    }

    public void m(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            com.watchfun.theme.a.setStatusBarDark(this, true, false, false);
        } else {
            com.watchfun.theme.a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }

    @Override // ri5.f
    public void onCancelled(@kya String str) {
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ((h9) this.binding).e.removeAllViews();
        X5WebView x5WebView = this.a;
        if (x5WebView != null) {
            x5WebView.stopLoading();
            this.a.removeAllViews();
            this.a.destroy();
            this.a = null;
        }
        unRegUploadFileCallback();
        oy8.get("select_language", String.class).removeObserver(this);
        oy8.get(BleConnectStatusEvent.EVENT_KEY_DISCONNECT_BT_CONNECT, Boolean.class).removeObserver(this.C);
        this.C = null;
        super.onDestroy();
    }

    @Override // ri5.f
    public void onError(@kya String str, @kya String str2, @kya ri5.g gVar) {
        String uploadId = getUploadId(gVar);
        StringBuilder sb = new StringBuilder();
        sb.append("upload onError uploadId:");
        sb.append(uploadId);
        sb.append(",msg:");
        sb.append(str2);
        if (TextUtils.isEmpty(uploadId)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", uploadId);
            jSONObject.put("status", 0);
            WebViewJsExecutor.executeWithParams(this.a, "onUploadFileStatusChange", jSONObject.toString());
        } catch (Exception e) {
            e.printStackTrace();
            r59.e(g1, "noticeH5UploadStatus err :" + e.getMessage());
        }
    }

    @Override // wua.c
    public void onNetworkAvailable(String str) {
        WebViewJsExecutor.executeWithParams(this.a, "onNetChange", 1);
    }

    @Override // wua.c
    public void onNetworkLost() {
        WebViewJsExecutor.executeWithParams(this.a, "onNetChange", 0);
    }

    @Override // ri5.f
    public void onPaused(@kya String str) {
    }

    @Override // ri5.f
    public void onProgress(@kya String str, int i) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @kya String[] strArr, @kya int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        oqe.onSaveImagePermissionResult(this, i, iArr);
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // ri5.f
    public void onResumed(@kya String str) {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f.startMonitoring();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.f.stopMonitoring();
    }

    @Override // ri5.f
    public void onSuccess(@kya String str, @kya String str2, ri5.g gVar) {
        String uploadId = getUploadId(gVar);
        if (TextUtils.isEmpty(uploadId)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", uploadId);
            jSONObject.put("status", 1);
            WebViewJsExecutor.executeWithParams(this.a, "onUploadFileStatusChange", jSONObject.toString());
        } catch (Exception e) {
            e.printStackTrace();
            r59.e(g1, "noticeH5UploadStatus err :" + e.getMessage());
        }
    }

    public void showLoading() {
        runOnUiThread(new Runnable() { // from class: uc2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showLoading$0();
            }
        });
    }

    @Override // defpackage.xgb
    public void onChanged(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("onChanged: language ");
        sb.append(str);
        TransLanguageData transLanguageData = (TransLanguageData) f07.fromJson(str, TransLanguageData.class);
        H5Param.SetLanParam setLanParam = new H5Param.SetLanParam();
        if (transLanguageData != null) {
            setLanParam.name = AiLangUtil.getValue(this, transLanguageData.getKeyName());
            setLanParam.key = transLanguageData.getLangKey();
        }
        WebViewJsExecutor.executeWithParams(this.a, "onLanguageSelect", f07.toJson(setLanParam));
    }
}
