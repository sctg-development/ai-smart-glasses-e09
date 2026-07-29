package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nRemoteSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteSettings.kt\ncom/google/firebase/sessions/settings/RemoteSettings\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,159:1\n116#2,11:160\n*S KotlinDebug\n*F\n+ 1 RemoteSettings.kt\ncom/google/firebase/sessions/settings/RemoteSettings\n*L\n70#1:160,11\n*E\n"})
@p3f
public final class mgd implements ooe {

    @dza
    public static final a g = new a(null);
    public static final int h;

    @dza
    public static final med i;

    @dza
    public final kbg a;

    @dza
    public final sn5 b;

    @dza
    public final g40 c;

    @dza
    public final l43 d;

    @dza
    public final boe e;

    @dza
    public final ira f;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final int getDefaultCacheDuration() {
            return mgd.h;
        }

        @dza
        public final med getSanitizeRegex() {
            return mgd.i;
        }

        private a() {
        }
    }

    @si3(c = "com.google.firebase.sessions.settings.RemoteSettings", f = "RemoteSettings.kt", i = {0, 0, 1, 1, 2}, l = {uq9.A1, 78, 95}, m = "updateSettings", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    public static final class b extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return mgd.this.updateSettings(this);
        }
    }

    @si3(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$1", f = "RemoteSettings.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<JSONObject, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            c cVar = mgd.this.new c(uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) throws JSONException {
            Boolean bool;
            Double d;
            Integer num;
            JSONException jSONException;
            Integer num2;
            Integer num3;
            Double d2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                JSONObject jSONObject = (JSONObject) this.b;
                StringBuilder sb = new StringBuilder();
                sb.append("Fetched settings: ");
                sb.append(jSONObject);
                Integer num4 = null;
                num4 = null;
                Boolean bool2 = null;
                if (jSONObject.has("app_quality")) {
                    Object obj2 = jSONObject.get("app_quality");
                    t08.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject2 = (JSONObject) obj2;
                    try {
                        Boolean bool3 = jSONObject2.has("sessions_enabled") ? (Boolean) jSONObject2.get("sessions_enabled") : null;
                        try {
                            d2 = jSONObject2.has("sampling_rate") ? (Double) jSONObject2.get("sampling_rate") : null;
                            try {
                                num3 = jSONObject2.has("session_timeout_seconds") ? (Integer) jSONObject2.get("session_timeout_seconds") : null;
                                try {
                                    num4 = jSONObject2.has(hoe.e) ? (Integer) jSONObject2.get(hoe.e) : null;
                                    u1h u1hVar = u1h.a;
                                    num = num3;
                                    d = d2;
                                    bool = bool3;
                                } catch (JSONException e) {
                                    Boolean bool4 = bool3;
                                    jSONException = e;
                                    num2 = num4;
                                    bool2 = bool4;
                                    fb1.boxInt(Log.e(bo5.d, "Error parsing the configs remotely fetched: ", jSONException));
                                    num = num3;
                                    d = d2;
                                    bool = bool2;
                                    num4 = num2;
                                }
                            } catch (JSONException e2) {
                                num3 = null;
                                bool2 = bool3;
                                jSONException = e2;
                                num2 = null;
                            }
                        } catch (JSONException e3) {
                            num3 = null;
                            d2 = null;
                            bool2 = bool3;
                            jSONException = e3;
                            num2 = null;
                        }
                    } catch (JSONException e4) {
                        jSONException = e4;
                        num2 = null;
                        num3 = null;
                        d2 = null;
                    }
                } else {
                    bool = null;
                    d = null;
                    num = null;
                }
                boe boeVar = mgd.this.e;
                xle xleVar = new xle(bool, d, num, fb1.boxInt(num4 != null ? num4.intValue() : mgd.g.getDefaultCacheDuration()), fb1.boxLong(mgd.this.a.currentTime().getSeconds()));
                this.a = 1;
                if (boeVar.updateConfigs(xleVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }

        @Override // defpackage.wm6
        public final Object invoke(JSONObject jSONObject, uy2<? super u1h> uy2Var) {
            return ((c) create(jSONObject, uy2Var)).invokeSuspend(u1h.a);
        }
    }

    @si3(c = "com.google.firebase.sessions.settings.RemoteSettings$updateSettings$2$2", f = "RemoteSettings.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<String, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            d dVar = new d(uy2Var);
            dVar.b = obj;
            return dVar;
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            Log.e(bo5.d, "Error failed to fetch the remote configs: " + ((String) this.b));
            return u1h.a;
        }

        @Override // defpackage.wm6
        public final Object invoke(String str, uy2<? super u1h> uy2Var) {
            return ((d) create(str, uy2Var)).invokeSuspend(u1h.a);
        }
    }

    static {
        dl4.a aVar = dl4.b;
        h = (int) dl4.m1373getInWholeSecondsimpl(hl4.toDuration(24, nl4.HOURS));
        i = new med(rc4.b);
    }

    @ip7
    public mgd(@dza kbg kbgVar, @dza sn5 sn5Var, @dza g40 g40Var, @dza l43 l43Var, @dza boe boeVar) {
        t08.checkNotNullParameter(kbgVar, "timeProvider");
        t08.checkNotNullParameter(sn5Var, "firebaseInstallationsApi");
        t08.checkNotNullParameter(g40Var, "appInfo");
        t08.checkNotNullParameter(l43Var, "configsFetcher");
        t08.checkNotNullParameter(boeVar, "settingsCache");
        this.a = kbgVar;
        this.b = sn5Var;
        this.c = g40Var;
        this.d = l43Var;
        this.e = boeVar;
        this.f = ora.Mutex$default(false, 1, null);
    }

    private final String sanitize(String str) {
        return i.replace(str, "");
    }

    @k1b
    @mkh
    public final Object clearCachedSettings$com_google_firebase_firebase_sessions(@dza uy2<? super u1h> uy2Var) {
        Object objUpdateConfigs = this.e.updateConfigs(yle.a.getDefaultValue(), uy2Var);
        return objUpdateConfigs == w08.getCOROUTINE_SUSPENDED() ? objUpdateConfigs : u1h.a;
    }

    @Override // defpackage.ooe
    @k1b
    public Double getSamplingRate() {
        return this.e.sessionSamplingRate();
    }

    @Override // defpackage.ooe
    @k1b
    public Boolean getSessionEnabled() {
        return this.e.sessionsEnabled();
    }

    @Override // defpackage.ooe
    @k1b
    /* JADX INFO: renamed from: getSessionRestartTimeout-FghU774 */
    public dl4 mo2407getSessionRestartTimeoutFghU774() {
        Integer numSessionRestartTimeout = this.e.sessionRestartTimeout();
        if (numSessionRestartTimeout == null) {
            return null;
        }
        dl4.a aVar = dl4.b;
        return dl4.m1357boximpl(hl4.toDuration(numSessionRestartTimeout.intValue(), nl4.SECONDS));
    }

    @Override // defpackage.ooe
    public boolean isSettingsStale() {
        return this.e.hasCacheExpired();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00bb A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #2 {all -> 0x004d, blocks: (B:21:0x0048, B:47:0x00ad, B:49:0x00bb, B:52:0x00c8), top: B:64:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c8 A[Catch: all -> 0x004d, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x004d, blocks: (B:21:0x0048, B:47:0x00ad, B:49:0x00bb, B:52:0x00c8), top: B:64:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0139 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x00c8, please report this as an issue */
    @Override // defpackage.ooe
    @k1b
    public Object updateSettings(@dza uy2<? super u1h> uy2Var) throws Throwable {
        b bVar;
        ira iraVar;
        mgd mgdVar;
        ira iraVar2;
        Throwable th;
        mgd mgdVar2;
        ira iraVar3;
        String fid;
        Map<String, String> mapMapOf;
        l43 l43Var;
        c cVar;
        d dVar;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i2 = bVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.e = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object obj = bVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i3 = bVar.e;
        try {
            if (i3 == 0) {
                opd.throwOnFailure(obj);
                if (!this.f.isLocked() && !this.e.hasCacheExpired()) {
                    return u1h.a;
                }
                iraVar = this.f;
                bVar.a = this;
                bVar.b = iraVar;
                bVar.e = 1;
                if (iraVar.lock(null, bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mgdVar = this;
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        iraVar2 = (ira) bVar.a;
                        try {
                            opd.throwOnFailure(obj);
                            u1h u1hVar = u1h.a;
                            iraVar2.unlock(null);
                            return u1hVar;
                        } catch (Throwable th2) {
                            th = th2;
                            iraVar2.unlock(null);
                            throw th;
                        }
                    }
                    iraVar3 = (ira) bVar.b;
                    mgdVar2 = (mgd) bVar.a;
                    try {
                        opd.throwOnFailure(obj);
                        fid = ((ps7) obj).getFid();
                        if (t08.areEqual(fid, "")) {
                            Log.w(bo5.d, "Error getting Firebase Installation ID. Skipping this Session Event.");
                            u1h u1hVar2 = u1h.a;
                            iraVar3.unlock(null);
                            return u1hVar2;
                        }
                        zvb zvbVar = rtg.to("X-Crashlytics-Installation-ID", fid);
                        zvb zvbVar2 = rtg.to("X-Crashlytics-Device-Model", mgdVar2.sanitize(Build.MANUFACTURER + Build.MODEL));
                        String str = Build.VERSION.INCREMENTAL;
                        t08.checkNotNullExpressionValue(str, "INCREMENTAL");
                        zvb zvbVar3 = rtg.to("X-Crashlytics-OS-Build-Version", mgdVar2.sanitize(str));
                        String str2 = Build.VERSION.RELEASE;
                        t08.checkNotNullExpressionValue(str2, "RELEASE");
                        mapMapOf = pg9.mapOf(zvbVar, zvbVar2, zvbVar3, rtg.to("X-Crashlytics-OS-Display-Version", mgdVar2.sanitize(str2)), rtg.to("X-Crashlytics-API-Client-Version", mgdVar2.c.getSessionSdkVersion()));
                        l43Var = mgdVar2.d;
                        cVar = mgdVar2.new c(null);
                        dVar = new d(null);
                        bVar.a = iraVar3;
                        bVar.b = null;
                        bVar.e = 3;
                        if (l43Var.doConfigFetch(mapMapOf, cVar, dVar, bVar) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iraVar2 = iraVar3;
                        u1h u1hVar3 = u1h.a;
                        iraVar2.unlock(null);
                        return u1hVar3;
                    } catch (Throwable th3) {
                        th = th3;
                        iraVar2 = iraVar3;
                        iraVar2.unlock(null);
                        throw th;
                    }
                }
                ira iraVar4 = (ira) bVar.b;
                mgdVar = (mgd) bVar.a;
                opd.throwOnFailure(obj);
                iraVar = iraVar4;
            }
            if (!mgdVar.e.hasCacheExpired()) {
                u1h u1hVar4 = u1h.a;
                iraVar.unlock(null);
                return u1hVar4;
            }
            ps7.a aVar = ps7.c;
            sn5 sn5Var = mgdVar.b;
            bVar.a = mgdVar;
            bVar.b = iraVar;
            bVar.e = 2;
            Object objCreate = aVar.create(sn5Var, bVar);
            if (objCreate == coroutine_suspended) {
                return coroutine_suspended;
            }
            mgdVar2 = mgdVar;
            iraVar3 = iraVar;
            obj = objCreate;
            fid = ((ps7) obj).getFid();
            if (t08.areEqual(fid, "")) {
                Log.w(bo5.d, "Error getting Firebase Installation ID. Skipping this Session Event.");
                u1h u1hVar5 = u1h.a;
                iraVar3.unlock(null);
                return u1hVar5;
            }
            zvb zvbVar4 = rtg.to("X-Crashlytics-Installation-ID", fid);
            zvb zvbVar5 = rtg.to("X-Crashlytics-Device-Model", mgdVar2.sanitize(Build.MANUFACTURER + Build.MODEL));
            String str3 = Build.VERSION.INCREMENTAL;
            t08.checkNotNullExpressionValue(str3, "INCREMENTAL");
            zvb zvbVar6 = rtg.to("X-Crashlytics-OS-Build-Version", mgdVar2.sanitize(str3));
            String str4 = Build.VERSION.RELEASE;
            t08.checkNotNullExpressionValue(str4, "RELEASE");
            mapMapOf = pg9.mapOf(zvbVar4, zvbVar5, zvbVar6, rtg.to("X-Crashlytics-OS-Display-Version", mgdVar2.sanitize(str4)), rtg.to("X-Crashlytics-API-Client-Version", mgdVar2.c.getSessionSdkVersion()));
            l43Var = mgdVar2.d;
            cVar = mgdVar2.new c(null);
            dVar = new d(null);
            bVar.a = iraVar3;
            bVar.b = null;
            bVar.e = 3;
            if (l43Var.doConfigFetch(mapMapOf, cVar, dVar, bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            iraVar2 = iraVar3;
            u1h u1hVar6 = u1h.a;
            iraVar2.unlock(null);
            return u1hVar6;
        } catch (Throwable th4) {
            iraVar2 = iraVar;
            th = th4;
            iraVar2.unlock(null);
            throw th;
        }
    }
}
