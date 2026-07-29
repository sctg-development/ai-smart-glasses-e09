package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjh;
import com.google.android.gms.measurement.internal.zzlt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class rn implements qn {
    public static volatile qn c;

    @mkh
    public final AppMeasurementSdk a;

    @mkh
    public final Map b;

    public class a implements qn.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ rn b;

        public a(rn rnVar, String str) {
            this.a = str;
            Objects.requireNonNull(rnVar);
            this.b = rnVar;
        }

        @Override // qn.a
        @KeepForSdk
        public void registerEventNames(Set<String> set) {
            rn rnVar = this.b;
            String str = this.a;
            if (!rnVar.b(str) || !str.equals(AppMeasurement.FIAM_ORIGIN) || set == null || set.isEmpty()) {
                return;
            }
            ((k9i) rnVar.b.get(str)).zzb(set);
        }

        @Override // qn.a
        public final void unregister() {
            rn rnVar = this.b;
            String str = this.a;
            if (rnVar.b(str)) {
                Map map = rnVar.b;
                qn.b bVarZza = ((k9i) map.get(str)).zza();
                if (bVarZza != null) {
                    bVarZza.onMessageTriggered(0, null);
                }
                map.remove(str);
            }
        }

        @Override // qn.a
        @KeepForSdk
        public void unregisterEventNames() {
            rn rnVar = this.b;
            String str = this.a;
            if (rnVar.b(str) && str.equals(AppMeasurement.FIAM_ORIGIN)) {
                ((k9i) rnVar.b.get(str)).zzc();
            }
        }
    }

    public rn(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.a = appMeasurementSdk;
        this.b = new ConcurrentHashMap();
    }

    public static /* synthetic */ void a(ix4 ix4Var) {
        boolean z = ((ff3) ix4Var.getPayload()).a;
        synchronized (rn.class) {
            ((rn) Preconditions.checkNotNull(c)).a.zza(z);
        }
    }

    @kya
    @KeepForSdk
    public static qn getInstance() {
        return getInstance(jl5.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final boolean b(@kya String str) {
        if (str.isEmpty()) {
            return false;
        }
        Map map = this.b;
        return map.containsKey(str) && map.get(str) != null;
    }

    @Override // defpackage.qn
    @KeepForSdk
    public void clearConditionalUserProperty(@kya @x3f(max = 24, min = 1) String str, @kya String str2, @kya Bundle bundle) {
        if (str2 == null || jci.zzb(str2, bundle)) {
            this.a.clearConditionalUserProperty(str, str2, bundle);
        }
    }

    @Override // defpackage.qn
    @kya
    @KeepForSdk
    @ayh
    public List<qn.c> getConditionalUserProperties(@kya String str, @kya @x3f(max = 23, min = 1) String str2) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : this.a.getConditionalUserProperties(str, str2)) {
            int i = jci.g;
            Preconditions.checkNotNull(bundle);
            qn.c cVar = new qn.c();
            cVar.a = (String) Preconditions.checkNotNull((String) zzjh.zzb(bundle, "origin", String.class, null));
            cVar.b = (String) Preconditions.checkNotNull((String) zzjh.zzb(bundle, "name", String.class, null));
            cVar.c = zzjh.zzb(bundle, "value", Object.class, null);
            cVar.d = (String) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
            cVar.e = ((Long) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L)).longValue();
            cVar.f = (String) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
            cVar.g = (Bundle) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
            cVar.h = (String) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
            cVar.i = (Bundle) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
            cVar.j = ((Long) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L)).longValue();
            cVar.k = (String) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
            cVar.l = (Bundle) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
            cVar.n = ((Boolean) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.ACTIVE, Boolean.class, Boolean.FALSE)).booleanValue();
            cVar.m = ((Long) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.class, 0L)).longValue();
            cVar.o = ((Long) zzjh.zzb(bundle, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, Long.class, 0L)).longValue();
            arrayList.add(cVar);
        }
        return arrayList;
    }

    @Override // defpackage.qn
    @KeepForSdk
    @ayh
    public int getMaxUserProperties(@kya @x3f(min = 1) String str) {
        return this.a.getMaxUserProperties(str);
    }

    @Override // defpackage.qn
    @kya
    @KeepForSdk
    @ayh
    public Map<String, Object> getUserProperties(boolean z) {
        return this.a.getUserProperties(null, null, z);
    }

    @Override // defpackage.qn
    @KeepForSdk
    public void logEvent(@kya String str, @kya String str2, @kya Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (jci.zza(str) && jci.zzb(str2, bundle) && jci.zze(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.a.logEvent(str, str2, bundle);
        }
    }

    @Override // defpackage.qn
    @kya
    @KeepForSdk
    @ayh
    public qn.a registerAnalyticsConnectorListener(@kya String str, @kya qn.b bVar) {
        Object kdiVar;
        Preconditions.checkNotNull(bVar);
        if (jci.zza(str) && !b(str)) {
            AppMeasurementSdk appMeasurementSdk = this.a;
            if (AppMeasurement.FIAM_ORIGIN.equals(str)) {
                kdiVar = new yci(appMeasurementSdk, bVar);
            } else {
                kdiVar = "clx".equals(str) ? new kdi(appMeasurementSdk, bVar) : null;
            }
            if (kdiVar != null) {
                this.b.put(str, kdiVar);
                return new a(this, str);
            }
        }
        return null;
    }

    @Override // defpackage.qn
    @KeepForSdk
    public void setConditionalUserProperty(@kya qn.c cVar) {
        String str;
        int i = jci.g;
        if (cVar == null || (str = cVar.a) == null || str.isEmpty()) {
            return;
        }
        Object obj = cVar.c;
        if ((obj == null || zzlt.zzb(obj) != null) && jci.zza(str) && jci.zzd(str, cVar.b)) {
            String str2 = cVar.k;
            if (str2 == null || (jci.zzb(str2, cVar.l) && jci.zze(str, cVar.k, cVar.l))) {
                String str3 = cVar.h;
                if (str3 == null || (jci.zzb(str3, cVar.i) && jci.zze(str, cVar.h, cVar.i))) {
                    String str4 = cVar.f;
                    if (str4 == null || (jci.zzb(str4, cVar.g) && jci.zze(str, cVar.f, cVar.g))) {
                        AppMeasurementSdk appMeasurementSdk = this.a;
                        Bundle bundle = new Bundle();
                        String str5 = cVar.a;
                        if (str5 != null) {
                            bundle.putString("origin", str5);
                        }
                        String str6 = cVar.b;
                        if (str6 != null) {
                            bundle.putString("name", str6);
                        }
                        Object obj2 = cVar.c;
                        if (obj2 != null) {
                            zzjh.zza(bundle, obj2);
                        }
                        String str7 = cVar.d;
                        if (str7 != null) {
                            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, str7);
                        }
                        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, cVar.e);
                        String str8 = cVar.f;
                        if (str8 != null) {
                            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, str8);
                        }
                        Bundle bundle2 = cVar.g;
                        if (bundle2 != null) {
                            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, bundle2);
                        }
                        String str9 = cVar.h;
                        if (str9 != null) {
                            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, str9);
                        }
                        Bundle bundle3 = cVar.i;
                        if (bundle3 != null) {
                            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, bundle3);
                        }
                        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, cVar.j);
                        String str10 = cVar.k;
                        if (str10 != null) {
                            bundle.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str10);
                        }
                        Bundle bundle4 = cVar.l;
                        if (bundle4 != null) {
                            bundle.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle4);
                        }
                        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, cVar.m);
                        bundle.putBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE, cVar.n);
                        bundle.putLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_TIMESTAMP, cVar.o);
                        appMeasurementSdk.setConditionalUserProperty(bundle);
                    }
                }
            }
        }
    }

    @Override // defpackage.qn
    @KeepForSdk
    public void setUserProperty(@kya String str, @kya String str2, @kya Object obj) {
        if (jci.zza(str) && jci.zzd(str, str2)) {
            this.a.setUserProperty(str, str2, obj);
        }
    }

    @kya
    @KeepForSdk
    public static qn getInstance(@kya jl5 jl5Var) {
        return (qn) jl5Var.get(qn.class);
    }

    @kya
    @KeepForSdk
    @zmd(allOf = {"android.permission.INTERNET", no3.b, "android.permission.WAKE_LOCK"})
    public static qn getInstance(@kya jl5 jl5Var, @kya Context context, @kya mof mofVar) {
        Preconditions.checkNotNull(jl5Var);
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(mofVar);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (c == null) {
            synchronized (rn.class) {
                try {
                    if (c == null) {
                        Bundle bundle = new Bundle(1);
                        if (jl5Var.isDefaultApp()) {
                            mofVar.subscribe(ff3.class, new Executor() { // from class: dbi
                                @Override // java.util.concurrent.Executor
                                public final /* synthetic */ void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new tx4() { // from class: j9i
                                @Override // defpackage.tx4
                                public final /* synthetic */ void handle(ix4 ix4Var) {
                                    rn.a(ix4Var);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", jl5Var.isDataCollectionDefaultEnabled());
                        }
                        c = new rn(zzfb.zza(context, bundle).zzb());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }
}
