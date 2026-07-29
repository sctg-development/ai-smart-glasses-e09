package com.eyevue.common.widget.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.nrf;

/* JADX INFO: loaded from: classes4.dex */
public class X5WebView extends WebView {
    public WebViewClient a;

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            view.loadUrl(url);
            return true;
        }
    }

    @nrf({"SetJavaScriptEnabled"})
    public X5WebView(Context arg0, AttributeSet arg1) {
        super(arg0, arg1);
        a aVar = new a();
        this.a = aVar;
        setWebViewClient(aVar);
    }

    public X5WebView(Context arg0) {
        super(arg0);
        this.a = new a();
    }
}
