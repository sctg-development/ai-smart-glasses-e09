package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes5.dex */
@p3f
public final class doe implements boe {

    @dza
    public final y03 a;

    @dza
    public final kbg b;

    @dza
    public final sg3<xle> c;

    @dza
    public final AtomicReference<xle> d;

    @si3(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$1", f = "SettingsCache.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        /* JADX INFO: renamed from: doe$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0325a implements dv5, wn6 {
            public final /* synthetic */ AtomicReference<xle> a;

            public C0325a(AtomicReference<xle> atomicReference) {
                this.a = atomicReference;
            }

            public final Object emit(xle xleVar, uy2<? super u1h> uy2Var) {
                Object objInvokeSuspend$set = a.invokeSuspend$set(this.a, xleVar, uy2Var);
                return objInvokeSuspend$set == w08.getCOROUTINE_SUSPENDED() ? objInvokeSuspend$set : u1h.a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof dv5) && (obj instanceof wn6)) {
                    return t08.areEqual(getFunctionDelegate(), ((wn6) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // defpackage.wn6
            public final km6<?> getFunctionDelegate() {
                return new ih(2, this.a, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return emit((xle) obj, (uy2<? super u1h>) uy2Var);
            }
        }

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object invokeSuspend$set(AtomicReference atomicReference, xle xleVar, uy2 uy2Var) {
            atomicReference.set(xleVar);
            return u1h.a;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return doe.this.new a(uy2Var);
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
                iu5 data = doe.this.c.getData();
                C0325a c0325a = new C0325a(doe.this.d);
                this.a = 1;
                if (data.collect(c0325a, this) == coroutine_suspended) {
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

    @si3(c = "com.google.firebase.sessions.settings.SettingsCacheImpl", f = "SettingsCache.kt", i = {}, l = {BuiltinOperator.GATHER_ND}, m = "removeConfigs$com_google_firebase_firebase_sessions", n = {}, s = {})
    public static final class b extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return doe.this.removeConfigs$com_google_firebase_firebase_sessions(this);
        }
    }

    @si3(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$removeConfigs$2", f = "SettingsCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<xle, uy2<? super xle>, Object> {
        public int a;

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new c(uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(xle xleVar, uy2<? super xle> uy2Var) {
            return ((c) create(xleVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return yle.a.getDefaultValue();
        }
    }

    @si3(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$sessionConfigs$1", f = "SettingsCache.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super xle>, Object> {
        public int a;

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return doe.this.new d(uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super xle> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5 data = doe.this.c.getData();
                this.a = 1;
                obj = mv5.first(data, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @si3(c = "com.google.firebase.sessions.settings.SettingsCacheImpl", f = "SettingsCache.kt", i = {}, l = {98}, m = "updateConfigs", n = {}, s = {})
    public static final class e extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public e(uy2<? super e> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return doe.this.updateConfigs(null, this);
        }
    }

    @si3(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$updateConfigs$2", f = "SettingsCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends yrf implements wm6<xle, uy2<? super xle>, Object> {
        public int a;
        public final /* synthetic */ xle b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(xle xleVar, uy2<? super f> uy2Var) {
            super(2, uy2Var);
            this.b = xleVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new f(this.b, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(xle xleVar, uy2<? super xle> uy2Var) {
            return ((f) create(xleVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return this.b;
        }
    }

    @ip7
    public doe(@fm0 @dza y03 y03Var, @dza kbg kbgVar, @dza sg3<xle> sg3Var) {
        t08.checkNotNullParameter(y03Var, "backgroundDispatcher");
        t08.checkNotNullParameter(kbgVar, "timeProvider");
        t08.checkNotNullParameter(sg3Var, "sessionConfigsDataStore");
        this.a = y03Var;
        this.b = kbgVar;
        this.c = sg3Var;
        this.d = new AtomicReference<>();
        of1.launch$default(s13.CoroutineScope(y03Var), null, null, new a(null), 3, null);
    }

    private final xle getSessionConfigs() {
        if (this.d.get() == null) {
            fra.a(this.d, null, nf1.runBlocking$default(null, new d(null), 1, null));
        }
        xle xleVar = this.d.get();
        t08.checkNotNullExpressionValue(xleVar, "get(...)");
        return xleVar;
    }

    @Override // defpackage.boe
    public boolean hasCacheExpired() {
        Long cacheUpdatedTimeSeconds = getSessionConfigs().getCacheUpdatedTimeSeconds();
        Integer cacheDurationSeconds = getSessionConfigs().getCacheDurationSeconds();
        return cacheUpdatedTimeSeconds == null || cacheDurationSeconds == null || this.b.currentTime().getSeconds() - cacheUpdatedTimeSeconds.longValue() >= ((long) cacheDurationSeconds.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    @mkh
    public final Object removeConfigs$com_google_firebase_firebase_sessions(@dza uy2<Object> uy2Var) {
        b bVar;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.c = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object objUpdateData = bVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.c;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(objUpdateData);
                sg3<xle> sg3Var = this.c;
                c cVar = new c(null);
                bVar.c = 1;
                objUpdateData = sg3Var.updateData(cVar, bVar);
                if (objUpdateData == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(objUpdateData);
            }
            return objUpdateData;
        } catch (IOException e2) {
            return fb1.boxInt(Log.w(bo5.d, "Failed to remove config values: " + e2));
        }
    }

    @Override // defpackage.boe
    @k1b
    public Integer sessionRestartTimeout() {
        return getSessionConfigs().getSessionTimeoutSeconds();
    }

    @Override // defpackage.boe
    @k1b
    public Double sessionSamplingRate() {
        return getSessionConfigs().getSessionSamplingRate();
    }

    @Override // defpackage.boe
    @k1b
    public Boolean sessionsEnabled() {
        return getSessionConfigs().getSessionsEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.boe
    @k1b
    public Object updateConfigs(@dza xle xleVar, @dza uy2<? super u1h> uy2Var) {
        e eVar;
        if (uy2Var instanceof e) {
            eVar = (e) uy2Var;
            int i = eVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eVar.c = i - Integer.MIN_VALUE;
            } else {
                eVar = new e(uy2Var);
            }
        } else {
            eVar = new e(uy2Var);
        }
        Object obj = eVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = eVar.c;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                sg3<xle> sg3Var = this.c;
                f fVar = new f(xleVar, null);
                eVar.c = 1;
                if (sg3Var.updateData(fVar, eVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
        } catch (IOException e2) {
            Log.w(bo5.d, "Failed to update config values: " + e2);
        }
        return u1h.a;
    }
}
