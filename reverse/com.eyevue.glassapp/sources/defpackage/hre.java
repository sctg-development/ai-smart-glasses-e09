package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nSharedSessionRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedSessionRepository.kt\ncom/google/firebase/sessions/SharedSessionRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,257:1\n1863#2,2:258\n*S KotlinDebug\n*F\n+ 1 SharedSessionRepository.kt\ncom/google/firebase/sessions/SharedSessionRepositoryImpl\n*L\n199#1:258,2\n*E\n"})
@p3f
public final class hre implements gre {

    @dza
    public final ene b;

    @dza
    public final kme c;

    @dza
    public final hme d;

    @dza
    public final kbg e;

    @dza
    public final sg3<zle> f;

    @dza
    public final vuc g;

    @dza
    public final y03 h;
    public zle i;
    public boolean j;

    @dza
    public b k;

    @dza
    public String l;

    @si3(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$1", f = "SharedSessionRepository.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        /* JADX INFO: renamed from: hre$a$a, reason: collision with other inner class name */
        @si3(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$1$1", f = "SharedSessionRepository.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0407a extends yrf implements an6<dv5<? super zle>, Throwable, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public /* synthetic */ Object c;
            public final /* synthetic */ hre d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0407a(hre hreVar, uy2<? super C0407a> uy2Var) {
                super(3, uy2Var);
                this.d = hreVar;
            }

            @Override // defpackage.an6
            public final Object invoke(dv5<? super zle> dv5Var, Throwable th, uy2<? super u1h> uy2Var) {
                C0407a c0407a = new C0407a(this.d, uy2Var);
                c0407a.b = dv5Var;
                c0407a.c = th;
                return c0407a.invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    dv5 dv5Var = (dv5) this.b;
                    Throwable th = (Throwable) this.c;
                    zle zleVar = new zle(this.d.c.generateNewSession(null), (pag) null, (Map) null, 4, (oo3) null);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Init session datastore failed with exception message: ");
                    sb.append(th.getMessage());
                    sb.append(". Emit fallback session ");
                    sb.append(zleVar.getSessionDetails().getSessionId());
                    this.b = null;
                    this.a = 1;
                    if (dv5Var.emit(zleVar, this) == coroutine_suspended) {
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
        }

        public static final class b<T> implements dv5 {
            public final /* synthetic */ hre a;

            public b(hre hreVar) {
                this.a = hreVar;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return emit((zle) obj, (uy2<? super u1h>) uy2Var);
            }

            public final Object emit(zle zleVar, uy2<? super u1h> uy2Var) {
                this.a.setLocalSessionData$com_google_firebase_firebase_sessions(zleVar);
                Object objNotifySubscribers = this.a.notifySubscribers(zleVar.getSessionDetails().getSessionId(), b.GENERAL, uy2Var);
                return objNotifySubscribers == w08.getCOROUTINE_SUSPENDED() ? objNotifySubscribers : u1h.a;
            }
        }

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return hre.this.new a(uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5 iu5VarM3309catch = mv5.m3309catch(hre.this.f.getData(), new C0407a(hre.this, null));
                b bVar = new b(hre.this);
                this.a = 1;
                if (iu5VarM3309catch.collect(bVar, this) == coroutine_suspended) {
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
    }

    public enum b {
        GENERAL,
        FALLBACK;

        public static final /* synthetic */ qv4 d = sv4.enumEntries(values());

        @dza
        public static qv4<b> getEntries() {
            return d;
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.GENERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.FALLBACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    @si3(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1", f = "SharedSessionRepository.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        @si3(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appBackground$1$1", f = "SharedSessionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<zle, uy2<? super zle>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ hre c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(hre hreVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = hreVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                a aVar = new a(this.c, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            public final Object invoke(zle zleVar, uy2<? super zle> uy2Var) {
                return ((a) create(zleVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return zle.copy$default((zle) this.b, null, this.c.e.currentTime(), null, 5, null);
            }
        }

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return hre.this.new d(uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    sg3 sg3Var = hre.this.f;
                    a aVar = new a(hre.this, null);
                    this.a = 1;
                    if (sg3Var.updateData(aVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("App backgrounded, failed to update data. Message: ");
                sb.append(e.getMessage());
                hre hreVar = hre.this;
                hreVar.setLocalSessionData$com_google_firebase_firebase_sessions(zle.copy$default(hreVar.getLocalSessionData$com_google_firebase_firebase_sessions(), null, hre.this.e.currentTime(), null, 5, null));
            }
            return u1h.a;
        }
    }

    @si3(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1", f = "SharedSessionRepository.kt", i = {}, l = {135, uq9.V1}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ zle c;

        @si3(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl$appForeground$1$1", f = "SharedSessionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<zle, uy2<? super zle>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ hre c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(hre hreVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = hreVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                a aVar = new a(this.c, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            public final Object invoke(zle zleVar, uy2<? super zle> uy2Var) {
                return ((a) create(zleVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Map<String, uuc> mapUpdateProcessDataMap;
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                zle zleVar = (zle) this.b;
                boolean zIsSessionExpired = this.c.isSessionExpired(zleVar);
                boolean zIsColdStart = this.c.isColdStart(zleVar);
                boolean zIsMyProcessStale = this.c.isMyProcessStale(zleVar);
                if (zIsColdStart) {
                    mapUpdateProcessDataMap = this.c.g.generateProcessDataMap();
                } else {
                    mapUpdateProcessDataMap = zIsMyProcessStale ? this.c.g.updateProcessDataMap(zleVar.getProcessDataMap()) : zleVar.getProcessDataMap();
                }
                cme sessionDetails = zIsColdStart ? null : zleVar.getSessionDetails();
                if (!zIsSessionExpired && !zIsColdStart) {
                    return zIsMyProcessStale ? zle.copy$default(zleVar, null, null, this.c.g.updateProcessDataMap(mapUpdateProcessDataMap), 3, null) : zleVar;
                }
                cme cmeVarGenerateNewSession = this.c.c.generateNewSession(sessionDetails);
                this.c.d.mayLogSession(cmeVarGenerateNewSession);
                this.c.g.onSessionGenerated();
                return zleVar.copy(cmeVarGenerateNewSession, null, mapUpdateProcessDataMap);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(zle zleVar, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.c = zleVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return hre.this.new e(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i != 0) {
                    if (i == 1) {
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
                sg3 sg3Var = hre.this.f;
                a aVar = new a(hre.this, null);
                this.a = 1;
                if (sg3Var.updateData(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("App foregrounded, failed to update data. Message: ");
                sb.append(e.getMessage());
                if (hre.this.isSessionExpired(this.c)) {
                    cme cmeVarGenerateNewSession = hre.this.c.generateNewSession(this.c.getSessionDetails());
                    hre.this.setLocalSessionData$com_google_firebase_firebase_sessions(zle.copy$default(this.c, cmeVarGenerateNewSession, null, null, 4, null));
                    hre.this.d.mayLogSession(cmeVarGenerateNewSession);
                    hre hreVar = hre.this;
                    String sessionId = cmeVarGenerateNewSession.getSessionId();
                    b bVar = b.FALLBACK;
                    this.a = 2;
                    if (hreVar.notifySubscribers(sessionId, bVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return u1h.a;
        }
    }

    @si3(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl", f = "SharedSessionRepository.kt", i = {0, 0}, l = {u8c.b}, m = "notifySubscribers", n = {"sessionId", "type"}, s = {"L$0", "L$1"})
    public static final class f extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public f(uy2<? super f> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return hre.this.notifySubscribers(null, null, this);
        }
    }

    @ip7
    public hre(@dza ene eneVar, @dza kme kmeVar, @dza hme hmeVar, @dza kbg kbgVar, @dza sg3<zle> sg3Var, @dza vuc vucVar, @fm0 @dza y03 y03Var) {
        t08.checkNotNullParameter(eneVar, "sessionsSettings");
        t08.checkNotNullParameter(kmeVar, "sessionGenerator");
        t08.checkNotNullParameter(hmeVar, "sessionFirelogPublisher");
        t08.checkNotNullParameter(kbgVar, "timeProvider");
        t08.checkNotNullParameter(sg3Var, "sessionDataStore");
        t08.checkNotNullParameter(vucVar, "processDataManager");
        t08.checkNotNullParameter(y03Var, "backgroundDispatcher");
        this.b = eneVar;
        this.c = kmeVar;
        this.d = hmeVar;
        this.e = kbgVar;
        this.f = sg3Var;
        this.g = vucVar;
        this.h = y03Var;
        this.k = b.GENERAL;
        this.l = "";
        of1.launch$default(s13.CoroutineScope(y03Var), null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isColdStart(zle zleVar) {
        Map<String, uuc> processDataMap = zleVar.getProcessDataMap();
        if (processDataMap != null) {
            return this.g.isColdStart(processDataMap);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isMyProcessStale(zle zleVar) {
        Map<String, uuc> processDataMap = zleVar.getProcessDataMap();
        if (processDataMap == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("No process data for ");
            sb.append(this.g.getMyProcessName());
            return true;
        }
        boolean zIsMyProcessStale = this.g.isMyProcessStale(processDataMap);
        if (zIsMyProcessStale) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Process ");
            sb2.append(this.g.getMyProcessName());
            sb2.append(" is stale");
        }
        return zIsMyProcessStale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSessionExpired(zle zleVar) {
        pag backgroundTime = zleVar.getBackgroundTime();
        if (backgroundTime == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Session ");
            sb.append(zleVar.getSessionDetails().getSessionId());
            sb.append(" has not backgrounded yet");
            return false;
        }
        boolean z = dl4.m1358compareToLRDsOJo(this.e.currentTime().m3841minus5sfh64U(backgroundTime), this.b.m1718getSessionRestartTimeoutUwyO8pc()) > 0;
        if (z) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Session ");
            sb2.append(zleVar.getSessionDetails().getSessionId());
            sb2.append(" is expired");
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object notifySubscribers(String str, b bVar, uy2<? super u1h> uy2Var) {
        f fVar;
        if (uy2Var instanceof f) {
            fVar = (f) uy2Var;
            int i = fVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.e = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(uy2Var);
            }
        } else {
            fVar = new f(uy2Var);
        }
        Object registeredSubscribers$com_google_firebase_firebase_sessions = fVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = fVar.e;
        if (i2 == 0) {
            opd.throwOnFailure(registeredSubscribers$com_google_firebase_firebase_sessions);
            this.k = bVar;
            if (t08.areEqual(this.l, str)) {
                return u1h.a;
            }
            this.l = str;
            go5 go5Var = go5.a;
            fVar.a = str;
            fVar.b = bVar;
            fVar.e = 1;
            registeredSubscribers$com_google_firebase_firebase_sessions = go5Var.getRegisteredSubscribers$com_google_firebase_firebase_sessions(fVar);
            if (registeredSubscribers$com_google_firebase_firebase_sessions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (b) fVar.b;
            str = (String) fVar.a;
            opd.throwOnFailure(registeredSubscribers$com_google_firebase_firebase_sessions);
        }
        for (bne bneVar : ((Map) registeredSubscribers$com_google_firebase_firebase_sessions).values()) {
            bneVar.onSessionChanged(new bne.b(str));
            int i3 = c.a[bVar.ordinal()];
            if (i3 == 1) {
                StringBuilder sb = new StringBuilder();
                sb.append("Notified ");
                sb.append(bneVar.getSessionSubscriberName());
                sb.append(" of new session ");
                sb.append(str);
            } else {
                if (i3 != 2) {
                    throw new ixa();
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Notified ");
                sb2.append(bneVar.getSessionSubscriberName());
                sb2.append(" of new fallback session ");
                sb2.append(str);
            }
        }
        return u1h.a;
    }

    @Override // defpackage.gre
    public void appBackground() {
        this.j = false;
        if (this.i == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("App backgrounded on ");
        sb.append(this.g.getMyProcessName());
        of1.launch$default(s13.CoroutineScope(this.h), null, null, new d(null), 3, null);
    }

    @Override // defpackage.gre
    public void appForeground() {
        this.j = true;
        if (this.i == null) {
            return;
        }
        zle localSessionData$com_google_firebase_firebase_sessions = getLocalSessionData$com_google_firebase_firebase_sessions();
        StringBuilder sb = new StringBuilder();
        sb.append("App foregrounded on ");
        sb.append(this.g.getMyProcessName());
        if (isSessionExpired(localSessionData$com_google_firebase_firebase_sessions) || isMyProcessStale(localSessionData$com_google_firebase_firebase_sessions)) {
            of1.launch$default(s13.CoroutineScope(this.h), null, null, new e(localSessionData$com_google_firebase_firebase_sessions, null), 3, null);
        }
    }

    @dza
    public final zle getLocalSessionData$com_google_firebase_firebase_sessions() {
        zle zleVar = this.i;
        if (zleVar != null) {
            return zleVar;
        }
        t08.throwUninitializedPropertyAccessException("localSessionData");
        return null;
    }

    @dza
    public final b getPreviousNotificationType$com_google_firebase_firebase_sessions() {
        return this.k;
    }

    @Override // defpackage.gre
    public boolean isInForeground() {
        return this.j;
    }

    public final void setLocalSessionData$com_google_firebase_firebase_sessions(@dza zle zleVar) {
        t08.checkNotNullParameter(zleVar, "<set-?>");
        this.i = zleVar;
    }

    public final void setPreviousNotificationType$com_google_firebase_firebase_sessions(@dza b bVar) {
        t08.checkNotNullParameter(bVar, "<set-?>");
        this.k = bVar;
    }
}
