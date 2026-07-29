package com.google.android.recaptcha.internal;

import android.net.Uri;
import android.text.TextUtils;
import defpackage.dza;
import defpackage.rc4;
import defpackage.t08;
import defpackage.t82;
import defpackage.u82;
import defpackage.ulf;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzfk {

    @dza
    private final List zza;

    public zzfk() {
        this(true);
    }

    public static final boolean zzc(@dza Uri uri) {
        return zze(uri);
    }

    private final boolean zzd(String str) {
        List list = this.zza;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (ulf.startsWith$default(str, (String) it.next(), false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    private static final boolean zze(Uri uri) {
        return (TextUtils.isEmpty(uri.toString()) || !t08.areEqual("https", uri.getScheme()) || TextUtils.isEmpty(uri.getHost())) ? false : true;
    }

    private static final List zzf(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add("https://" + ((String) it.next()) + rc4.b);
        }
        return arrayList;
    }

    public final boolean zza(@dza Uri uri) {
        return zze(uri) && zzd(uri.toString());
    }

    public final boolean zzb(@dza String str) {
        Uri uri = Uri.parse(str);
        t08.checkNotNull(uri);
        return zze(uri) && zzd(uri.toString());
    }

    public zzfk(boolean z) {
        this.zza = zzf(t82.listOf((Object[]) new String[]{"www.recaptcha.net", "www.gstatic.com/recaptcha", "www.gstatic.cn/recaptcha"}));
    }
}
