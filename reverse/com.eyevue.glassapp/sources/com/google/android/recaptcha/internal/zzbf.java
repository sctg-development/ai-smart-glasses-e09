package com.google.android.recaptcha.internal;

import android.content.Context;
import android.content.SharedPreferences;
import defpackage.dza;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbf {

    @dza
    private final SharedPreferences zza;

    public zzbf(@dza Context context) {
        this.zza = context.getSharedPreferences("_GRECAPTCHA", 0);
    }

    @dza
    public final String zza() {
        String string = this.zza.getString("_GRECAPTCHA_KC", null);
        return string == null ? "" : string;
    }

    public final void zzb(@dza Map map) {
        SharedPreferences.Editor editorEdit = this.zza.edit();
        for (Map.Entry entry : map.entrySet()) {
            editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
        }
        editorEdit.commit();
    }
}
