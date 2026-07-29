package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import defpackage.dza;
import defpackage.pg9;
import defpackage.rtg;
import defpackage.t08;
import defpackage.vne;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbe {
    public zzbe() {
        new ConcurrentHashMap();
        zzb();
    }

    @dza
    public static final Set zza(@dza Context context) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object systemService = context.getSystemService("connectivity");
            t08.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                linkedHashSet.add(zzqi.TRANSPORT_WIFI);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(0)) {
                linkedHashSet.add(zzqi.TRANSPORT_CELLULAR);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                linkedHashSet.add(zzqi.TRANSPORT_VPN);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                linkedHashSet.add(zzqi.TRANSPORT_ETHERNET);
            }
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                linkedHashSet.add(zzqi.NET_CAPABILITY_VALIDATED);
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return vne.emptySet();
        }
    }

    private static final Map zzb() {
        Map mapMutableMapOf = pg9.mutableMapOf(rtg.to(0, zzqi.NET_CAPABILITY_MMS), rtg.to(1, zzqi.NET_CAPABILITY_SUPL), rtg.to(2, zzqi.NET_CAPABILITY_DUN), rtg.to(3, zzqi.NET_CAPABILITY_FOTA), rtg.to(4, zzqi.NET_CAPABILITY_IMS), rtg.to(5, zzqi.NET_CAPABILITY_CBS), rtg.to(6, zzqi.NET_CAPABILITY_WIFI_P2P), rtg.to(7, zzqi.NET_CAPABILITY_IA), rtg.to(8, zzqi.NET_CAPABILITY_RCS), rtg.to(9, zzqi.NET_CAPABILITY_XCAP), rtg.to(10, zzqi.NET_CAPABILITY_EIMS), rtg.to(11, zzqi.NET_CAPABILITY_NOT_METERED), rtg.to(12, zzqi.NET_CAPABILITY_INTERNET), rtg.to(13, zzqi.NET_CAPABILITY_NOT_RESTRICTED), rtg.to(14, zzqi.NET_CAPABILITY_TRUSTED), rtg.to(15, zzqi.NET_CAPABILITY_NOT_VPN));
        int i = Build.VERSION.SDK_INT;
        mapMutableMapOf.put(17, zzqi.NET_CAPABILITY_CAPTIVE_PORTAL);
        mapMutableMapOf.put(16, zzqi.NET_CAPABILITY_VALIDATED);
        if (i >= 28) {
            mapMutableMapOf.put(18, zzqi.NET_CAPABILITY_NOT_ROAMING);
            mapMutableMapOf.put(19, zzqi.NET_CAPABILITY_FOREGROUND);
            mapMutableMapOf.put(20, zzqi.NET_CAPABILITY_NOT_CONGESTED);
            mapMutableMapOf.put(21, zzqi.NET_CAPABILITY_NOT_SUSPENDED);
        }
        if (i >= 29) {
            mapMutableMapOf.put(23, zzqi.NET_CAPABILITY_MCX);
        }
        if (i >= 30) {
            mapMutableMapOf.put(25, zzqi.NET_CAPABILITY_TEMPORARILY_NOT_METERED);
        }
        if (i >= 31) {
            mapMutableMapOf.put(32, zzqi.NET_CAPABILITY_HEAD_UNIT);
            mapMutableMapOf.put(29, zzqi.NET_CAPABILITY_ENTERPRISE);
        }
        if (i >= 33) {
            mapMutableMapOf.put(35, zzqi.NET_CAPABILITY_PRIORITIZE_BANDWIDTH);
            mapMutableMapOf.put(34, zzqi.NET_CAPABILITY_PRIORITIZE_LATENCY);
            mapMutableMapOf.put(33, zzqi.NET_CAPABILITY_MMTEL);
        }
        return mapMutableMapOf;
    }
}
