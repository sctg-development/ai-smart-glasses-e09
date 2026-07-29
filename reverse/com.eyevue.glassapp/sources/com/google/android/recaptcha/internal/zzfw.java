package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import defpackage.dza;
import defpackage.of1;
import defpackage.r13;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfw {

    @dza
    private final WebView zza;

    @dza
    private final r13 zzb;

    public zzfw(@dza WebView webView, @dza r13 r13Var) {
        this.zza = webView;
        this.zzb = r13Var;
    }

    public final void zzb(@dza String str, @dza String... strArr) {
        of1.launch$default(this.zzb, null, null, new zzfv((String[]) Arrays.copyOf(strArr, strArr.length), this, str, null), 3, null);
    }
}
