package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.internal.measurement.zzfb;
import com.google.android.gms.measurement.internal.zzjp;
import com.google.android.gms.measurement.internal.zzjq;
import defpackage.ayh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.no3;
import defpackage.x3f;
import defpackage.zmd;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@ShowFirstParty
@KeepForSdk
public class AppMeasurementSdk {
    private final zzfb zza;

    @KeepForSdk
    public static final class ConditionalUserProperty {

        @kya
        @KeepForSdk
        public static final String ACTIVE = "active";

        @kya
        @KeepForSdk
        public static final String CREATION_TIMESTAMP = "creation_timestamp";

        @kya
        @KeepForSdk
        public static final String EXPIRED_EVENT_NAME = "expired_event_name";

        @kya
        @KeepForSdk
        public static final String EXPIRED_EVENT_PARAMS = "expired_event_params";

        @kya
        @KeepForSdk
        public static final String NAME = "name";

        @kya
        @KeepForSdk
        public static final String ORIGIN = "origin";

        @kya
        @KeepForSdk
        public static final String TIMED_OUT_EVENT_NAME = "timed_out_event_name";

        @kya
        @KeepForSdk
        public static final String TIMED_OUT_EVENT_PARAMS = "timed_out_event_params";

        @kya
        @KeepForSdk
        public static final String TIME_TO_LIVE = "time_to_live";

        @kya
        @KeepForSdk
        public static final String TRIGGERED_EVENT_NAME = "triggered_event_name";

        @kya
        @KeepForSdk
        public static final String TRIGGERED_EVENT_PARAMS = "triggered_event_params";

        @kya
        @KeepForSdk
        public static final String TRIGGERED_TIMESTAMP = "triggered_timestamp";

        @kya
        @KeepForSdk
        public static final String TRIGGER_EVENT_NAME = "trigger_event_name";

        @kya
        @KeepForSdk
        public static final String TRIGGER_TIMEOUT = "trigger_timeout";

        @kya
        @KeepForSdk
        public static final String VALUE = "value";

        private ConditionalUserProperty() {
        }
    }

    @ShowFirstParty
    @KeepForSdk
    public interface EventInterceptor extends zzjp {
        @Override // com.google.android.gms.measurement.internal.zzjp
        @ShowFirstParty
        @KeepForSdk
        @ayh
        void interceptEvent(@kya String str, @kya String str2, @kya Bundle bundle, long j);
    }

    @ShowFirstParty
    @KeepForSdk
    public interface OnEventListener extends zzjq {
        @Override // com.google.android.gms.measurement.internal.zzjq
        @ShowFirstParty
        @KeepForSdk
        @ayh
        void onEvent(@kya String str, @kya String str2, @kya Bundle bundle, long j);
    }

    public AppMeasurementSdk(zzfb zzfbVar) {
        this.zza = zzfbVar;
    }

    @ShowFirstParty
    @kya
    @KeepForSdk
    @zmd(allOf = {"android.permission.INTERNET", no3.b, "android.permission.WAKE_LOCK"})
    public static AppMeasurementSdk getInstance(@kya Context context) {
        return zzfb.zza(context, null).zzb();
    }

    @KeepForSdk
    public void beginAdUnitExposure(@kya @x3f(min = 1) String str) {
        this.zza.zzu(str);
    }

    @KeepForSdk
    public void clearConditionalUserProperty(@kya @x3f(max = 24, min = 1) String str, @l1b String str2, @l1b Bundle bundle) {
        this.zza.zzm(str, str2, bundle);
    }

    @KeepForSdk
    public void endAdUnitExposure(@kya @x3f(min = 1) String str) {
        this.zza.zzv(str);
    }

    @KeepForSdk
    public long generateEventId() {
        return this.zza.zzz();
    }

    @KeepForSdk
    @l1b
    public String getAppIdOrigin() {
        return this.zza.zzI();
    }

    @KeepForSdk
    @l1b
    public String getAppInstanceId() {
        return this.zza.zzy();
    }

    @kya
    @KeepForSdk
    @ayh
    public List<Bundle> getConditionalUserProperties(@l1b String str, @l1b @x3f(max = 23, min = 1) String str2) {
        return this.zza.zzn(str, str2);
    }

    @KeepForSdk
    @l1b
    public String getCurrentScreenClass() {
        return this.zza.zzB();
    }

    @KeepForSdk
    @l1b
    public String getCurrentScreenName() {
        return this.zza.zzA();
    }

    @KeepForSdk
    @l1b
    public String getGmpAppId() {
        return this.zza.zzx();
    }

    @KeepForSdk
    @ayh
    public int getMaxUserProperties(@kya @x3f(min = 1) String str) {
        return this.zza.zzF(str);
    }

    @kya
    @KeepForSdk
    @ayh
    public Map<String, Object> getUserProperties(@l1b String str, @l1b @x3f(max = 24, min = 1) String str2, boolean z) {
        return this.zza.zzC(str, str2, z);
    }

    @KeepForSdk
    public void logEvent(@kya String str, @kya String str2, @l1b Bundle bundle) {
        this.zza.zzi(str, str2, bundle);
    }

    @KeepForSdk
    public void logEventNoInterceptor(@kya String str, @kya String str2, @l1b Bundle bundle, long j) {
        this.zza.zzj(str, str2, bundle, j);
    }

    @KeepForSdk
    public void performAction(@kya Bundle bundle) {
        this.zza.zzE(bundle, false);
    }

    @KeepForSdk
    @l1b
    public Bundle performActionWithResponse(@kya Bundle bundle) {
        return this.zza.zzE(bundle, true);
    }

    @ShowFirstParty
    @KeepForSdk
    public void registerOnMeasurementEventListener(@kya OnEventListener onEventListener) {
        this.zza.zzf(onEventListener);
    }

    @KeepForSdk
    public void setConditionalUserProperty(@kya Bundle bundle) {
        this.zza.zzl(bundle);
    }

    @KeepForSdk
    @Deprecated
    public void setConsent(@kya Bundle bundle) {
    }

    @KeepForSdk
    public void setCurrentScreen(@kya Activity activity, @l1b @x3f(max = 36, min = 1) String str, @l1b @x3f(max = 36, min = 1) String str2) {
        this.zza.zzp(zzdf.zza(activity), str, str2);
    }

    @ShowFirstParty
    @KeepForSdk
    @ayh
    public void setEventInterceptor(@kya EventInterceptor eventInterceptor) {
        this.zza.zzd(eventInterceptor);
    }

    @KeepForSdk
    @Deprecated
    public void setMeasurementEnabled(@l1b Boolean bool) {
    }

    @KeepForSdk
    public void setUserProperty(@kya String str, @kya String str2, @kya Object obj) {
        this.zza.zzk(str, str2, obj, true);
    }

    @ShowFirstParty
    @KeepForSdk
    public void unregisterOnMeasurementEventListener(@kya OnEventListener onEventListener) {
        this.zza.zzg(onEventListener);
    }

    public final void zza(boolean z) {
        this.zza.zzK(z);
    }

    @KeepForSdk
    @Deprecated
    public void setMeasurementEnabled(boolean z) {
    }

    @Deprecated
    @kya
    @KeepForSdk
    @zmd(allOf = {"android.permission.INTERNET", no3.b, "android.permission.WAKE_LOCK"})
    public static AppMeasurementSdk getInstance(@kya Context context, @kya String str, @kya String str2, @l1b String str3, @kya Bundle bundle) {
        return zzfb.zza(context, bundle).zzb();
    }
}
