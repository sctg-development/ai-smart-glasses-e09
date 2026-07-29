package com.watchfun.voicenotes.widget.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.nrf;

/* JADX INFO: loaded from: classes6.dex */
public class X5WebView extends WebView {
    public WebViewClient a;

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    @nrf({"SetJavaScriptEnabled"})
    public X5WebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        this.a = aVar;
        setWebViewClient(aVar);
    }

    public X5WebView(Context context) {
        super(context);
        this.a = new a();
    }
}
