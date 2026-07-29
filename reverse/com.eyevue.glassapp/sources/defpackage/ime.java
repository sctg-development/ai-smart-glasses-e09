package defpackage;

import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nSessionFirelogPublisher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionFirelogPublisher.kt\ncom/google/firebase/sessions/SessionFirelogPublisherImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,129:1\n2632#2,3:130\n*S KotlinDebug\n*F\n+ 1 SessionFirelogPublisher.kt\ncom/google/firebase/sessions/SessionFirelogPublisherImpl\n*L\n99#1:130,3\n*E\n"})
@p3f
public final class ime implements hme {

    @dza
    public static final a g = new a(null);
    public static final double h = Math.random();

    @dza
    public final jl5 b;

    @dza
    public final sn5 c;

    @dza
    public final ene d;

    @dza
    public final rx4 e;

    @dza
    public final y03 f;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    @si3(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl$mayLogSession$1", f = "SessionFirelogPublisher.kt", i = {2}, l = {70, 71, 77}, m = "invokeSuspend", n = {"installationId"}, s = {"L$0"})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public final /* synthetic */ cme F;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(cme cmeVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.F = cmeVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return ime.this.new b(this.F, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0095 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x0096  */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            ps7 ps7Var;
            ime imeVar;
            eme emeVar;
            jl5 jl5Var;
            cme cmeVar;
            ene eneVar;
            Object registeredSubscribers$com_google_firebase_firebase_sessions;
            eme emeVar2;
            ime imeVar2;
            ene eneVar2;
            jl5 jl5Var2;
            cme cmeVar2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.m;
            if (i != 0) {
                if (i == 1) {
                    opd.throwOnFailure(obj);
                } else if (i == 2) {
                    opd.throwOnFailure(obj);
                    ps7Var = (ps7) obj;
                    imeVar = ime.this;
                    emeVar = eme.a;
                    jl5Var = imeVar.b;
                    cmeVar = this.F;
                    eneVar = ime.this.d;
                    go5 go5Var = go5.a;
                    this.a = ps7Var;
                    this.b = imeVar;
                    this.c = emeVar;
                    this.d = jl5Var;
                    this.e = cmeVar;
                    this.f = eneVar;
                    this.m = 3;
                    registeredSubscribers$com_google_firebase_firebase_sessions = go5Var.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
                    if (registeredSubscribers$com_google_firebase_firebase_sessions == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    emeVar2 = emeVar;
                    imeVar2 = imeVar;
                    eneVar2 = eneVar;
                    jl5Var2 = jl5Var;
                    obj = registeredSubscribers$com_google_firebase_firebase_sessions;
                    cmeVar2 = cmeVar;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ene eneVar3 = (ene) this.f;
                    cme cmeVar3 = (cme) this.e;
                    jl5 jl5Var3 = (jl5) this.d;
                    eme emeVar3 = (eme) this.c;
                    ime imeVar3 = (ime) this.b;
                    ps7Var = (ps7) this.a;
                    opd.throwOnFailure(obj);
                    imeVar2 = imeVar3;
                    eneVar2 = eneVar3;
                    emeVar2 = emeVar3;
                    cmeVar2 = cmeVar3;
                    jl5Var2 = jl5Var3;
                }
                imeVar2.attemptLoggingSessionEvent(emeVar2.buildSession(jl5Var2, cmeVar2, eneVar2, (Map) obj, ps7Var.getFid(), ps7Var.getAuthToken()));
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            ime imeVar4 = ime.this;
            this.m = 1;
            obj = imeVar4.shouldLogSession(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((Boolean) obj).booleanValue()) {
                ps7.a aVar = ps7.c;
                sn5 sn5Var = ime.this.c;
                this.m = 2;
                obj = aVar.create(sn5Var, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ps7Var = (ps7) obj;
                imeVar = ime.this;
                emeVar = eme.a;
                jl5Var = imeVar.b;
                cmeVar = this.F;
                eneVar = ime.this.d;
                go5 go5Var2 = go5.a;
                this.a = ps7Var;
                this.b = imeVar;
                this.c = emeVar;
                this.d = jl5Var;
                this.e = cmeVar;
                this.f = eneVar;
                this.m = 3;
                registeredSubscribers$com_google_firebase_firebase_sessions = go5Var2.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
                if (registeredSubscribers$com_google_firebase_firebase_sessions == coroutine_suspended) {
                    return coroutine_suspended;
                }
                emeVar2 = emeVar;
                imeVar2 = imeVar;
                eneVar2 = eneVar;
                jl5Var2 = jl5Var;
                obj = registeredSubscribers$com_google_firebase_firebase_sessions;
                cmeVar2 = cmeVar;
                imeVar2.attemptLoggingSessionEvent(emeVar2.buildSession(jl5Var2, cmeVar2, eneVar2, (Map) obj, ps7Var.getFid(), ps7Var.getAuthToken()));
            }
            return u1h.a;
        }
    }

    @si3(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", f = "SessionFirelogPublisher.kt", i = {0, 1}, l = {98, 104}, m = "shouldLogSession", n = {"this", "this"}, s = {"L$0", "L$0"})
    public static final class c extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return ime.this.shouldLogSession(this);
        }
    }

    @ip7
    public ime(@dza jl5 jl5Var, @dza sn5 sn5Var, @dza ene eneVar, @dza rx4 rx4Var, @fm0 @dza y03 y03Var) {
        t08.checkNotNullParameter(jl5Var, "firebaseApp");
        t08.checkNotNullParameter(sn5Var, "firebaseInstallations");
        t08.checkNotNullParameter(eneVar, "sessionSettings");
        t08.checkNotNullParameter(rx4Var, "eventGDTLogger");
        t08.checkNotNullParameter(y03Var, "backgroundDispatcher");
        this.b = jl5Var;
        this.c = sn5Var;
        this.d = eneVar;
        this.e = rx4Var;
        this.f = y03Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attemptLoggingSessionEvent(dme dmeVar) {
        try {
            this.e.log(dmeVar);
        } catch (RuntimeException e) {
            Log.e(bo5.d, "Error logging Session Start event to DataTransport: ", e);
        }
    }

    private final boolean shouldCollectEvents() {
        return h <= this.d.getSamplingRate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object shouldLogSession(uy2<? super Boolean> uy2Var) {
        c cVar;
        ime imeVar;
        ime imeVar2;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.d = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object registeredSubscribers$com_google_firebase_firebase_sessions = cVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.d;
        if (i2 != 0) {
            if (i2 == 1) {
                imeVar = (ime) cVar.a;
                opd.throwOnFailure(registeredSubscribers$com_google_firebase_firebase_sessions);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                imeVar2 = (ime) cVar.a;
                opd.throwOnFailure(registeredSubscribers$com_google_firebase_firebase_sessions);
            }
            if (!imeVar2.d.getSessionsEnabled() && imeVar2.shouldCollectEvents()) {
            }
            return fb1.boxBoolean(false);
        }
        opd.throwOnFailure(registeredSubscribers$com_google_firebase_firebase_sessions);
        go5 go5Var = go5.a;
        cVar.a = this;
        cVar.d = 1;
        registeredSubscribers$com_google_firebase_firebase_sessions = go5Var.getRegisteredSubscribers$com_google_firebase_firebase_sessions(cVar);
        if (registeredSubscribers$com_google_firebase_firebase_sessions == coroutine_suspended) {
            return coroutine_suspended;
        }
        imeVar = this;
        Collection collectionValues = ((Map) registeredSubscribers$com_google_firebase_firebase_sessions).values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            do {
                if (it.hasNext()) {
                }
            } while (!((bne) it.next()).isDataCollectionEnabled());
            ene eneVar = imeVar.d;
            cVar.a = imeVar;
            cVar.d = 2;
            if (eneVar.updateSettings(cVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            imeVar2 = imeVar;
            return !imeVar2.d.getSessionsEnabled() ? fb1.boxBoolean(false) : fb1.boxBoolean(true);
        }
        return fb1.boxBoolean(false);
    }

    @Override // defpackage.hme
    public void mayLogSession(@dza cme cmeVar) {
        t08.checkNotNullParameter(cmeVar, "sessionDetails");
        of1.launch$default(s13.CoroutineScope(this.f), null, null, new b(cmeVar, null), 3, null);
    }
}
