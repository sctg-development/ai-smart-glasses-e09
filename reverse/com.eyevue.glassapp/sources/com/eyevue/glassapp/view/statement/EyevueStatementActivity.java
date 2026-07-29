package com.eyevue.glassapp.view.statement;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.eyevue.common.R;
import com.eyevue.common.widget.LoadingView;
import com.eyevue.common.widget.webview.X5WebView;
import com.watchfun.base.BaseActivity;
import defpackage.wa;
import defpackage.zn0;
import defpackage.zua;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueStatementActivity extends BaseActivity<wa> {
    public X5WebView a;
    public boolean b;
    public boolean c;
    public String d;

    public class a extends WebChromeClient {
        public a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView view, int newProgress) {
            super.onProgressChanged(view, newProgress);
            if (EyevueStatementActivity.this.b) {
                return;
            }
            ((wa) ((BaseActivity) EyevueStatementActivity.this).binding).c.setProgress(newProgress);
            if (newProgress != 100) {
                ((wa) ((BaseActivity) EyevueStatementActivity.this).binding).c.setVisibility(0);
            } else {
                EyevueStatementActivity.this.b = true;
                ((wa) ((BaseActivity) EyevueStatementActivity.this).binding).c.setVisibility(8);
            }
        }
    }

    private void setTitle() {
        Intent intent = getIntent();
        if (intent != null) {
            this.c = intent.getBooleanExtra("isUserAgreement", false);
            this.d = intent.getStringExtra("url");
            if (this.c) {
                ((wa) this.binding).d.setTitle(R.string.eyevue_user_agreement, this);
            } else {
                ((wa) this.binding).d.setTitle(R.string.eyevue_privacy_agreement, this);
            }
        }
    }

    private void webSetting(final Uri uri) {
        X5WebView x5WebView = this.a;
        if (x5WebView == null) {
            return;
        }
        WebSettings settings = x5WebView.getSettings();
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setSavePassword(false);
        settings.setDisplayZoomControls(true);
        settings.setSupportZoom(true);
        settings.setUseWideViewPort(true);
        settings.setCacheMode(-1);
        settings.setJavaScriptEnabled(true);
        CookieManager.getInstance().setAcceptCookie(false);
        ((wa) this.binding).c.setProgress(0);
        this.a.loadUrl(uri.toString());
        this.a.setWebChromeClient(new a());
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public wa getViewBinding() {
        return wa.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        try {
            ((wa) this.binding).b.setVisibility(0);
            String strNetworkType = zua.getInstance().networkType();
            if (!TextUtils.isEmpty(strNetworkType) && !strNetworkType.equals("no_network")) {
                ((wa) this.binding).b.hideAllView();
                webSetting(Uri.parse(this.d));
                return;
            }
            ((wa) this.binding).b.showNoNetView();
            ((wa) this.binding).b.setLoadingViewCallBack(new LoadingView.a() { // from class: ic5
                @Override // com.eyevue.common.widget.LoadingView.a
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
        setTitle();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        ((wa) this.binding).d.hideBottomLine();
        this.a = new X5WebView(this, null);
        ((wa) this.binding).e.addView(this.a, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ((wa) this.binding).e.removeAllViews();
        X5WebView x5WebView = this.a;
        if (x5WebView != null) {
            x5WebView.stopLoading();
            this.a.removeAllViews();
            this.a.destroy();
            this.a = null;
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
    }
}
