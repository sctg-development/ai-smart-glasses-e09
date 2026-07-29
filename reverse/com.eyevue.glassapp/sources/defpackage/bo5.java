package defpackage;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@p3f
public final class bo5 {

    @dza
    public static final b c = new b(null);

    @dza
    public static final String d = "FirebaseSessions";

    @dza
    public final jl5 a;

    @dza
    public final ene b;

    @p9f({"SMAP\nFirebaseSessions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseSessions.kt\ncom/google/firebase/sessions/FirebaseSessions$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n2632#2,3:85\n*S KotlinDebug\n*F\n+ 1 FirebaseSessions.kt\ncom/google/firebase/sessions/FirebaseSessions$1\n*L\n52#1:85,3\n*E\n"})
    @si3(c = "com.google.firebase.sessions.FirebaseSessions$1", f = "FirebaseSessions.kt", i = {}, l = {51, 55}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ cne c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(cne cneVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = cneVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(cne cneVar, String str, yn5 yn5Var) {
            Log.w(bo5.d, "FirebaseApp instance deleted. Sessions library will stop collecting data.");
            cneVar.onAppDelete();
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return bo5.this.new a(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x0075  */
        /* JADX WARN: Code duplicated, block: B:29:0x007f  */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                if (bo5.this.b.getSessionsEnabled()) {
                    jl5 jl5Var = bo5.this.a;
                    final cne cneVar = this.c;
                    jl5Var.addLifecycleEventListener(new ol5() { // from class: ao5
                        @Override // defpackage.ol5
                        public final void onDeleted(String str, yn5 yn5Var) {
                            bo5.a.invokeSuspend$lambda$1(cneVar, str, yn5Var);
                        }
                    });
                    u1h u1hVar = u1h.a;
                } else {
                    fb1.boxInt(Log.d(bo5.d, "Sessions SDK disabled. Not listening to lifecycle events."));
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            go5 go5Var = go5.a;
            this.a = 1;
            obj = go5Var.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            Collection collectionValues = ((Map) obj).values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((bne) it.next()).isDataCollectionEnabled()) {
                            ene eneVar = bo5.this.b;
                            this.a = 2;
                            if (eneVar.updateSettings(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (bo5.this.b.getSessionsEnabled()) {
                                fb1.boxInt(Log.d(bo5.d, "Sessions SDK disabled. Not listening to lifecycle events."));
                            } else {
                                jl5 jl5Var2 = bo5.this.a;
                                final cne cneVar2 = this.c;
                                jl5Var2.addLifecycleEventListener(new ol5() { // from class: ao5
                                    @Override // defpackage.ol5
                                    public final void onDeleted(String str, yn5 yn5Var) {
                                        bo5.a.invokeSuspend$lambda$1(cneVar2, str, yn5Var);
                                    }
                                });
                                u1h u1hVar2 = u1h.a;
                            }
                            return u1h.a;
                        }
                    }
                }
            }
            fb1.boxInt(Log.d(bo5.d, "No Sessions subscribers. Not listening to lifecycle events."));
            return u1h.a;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @dza
        public final bo5 getInstance() {
            Object obj = vn5.getApp(fl5.a).get(bo5.class);
            t08.checkNotNullExpressionValue(obj, "get(...)");
            return (bo5) obj;
        }

        private b() {
        }
    }

    @ip7
    public bo5(@dza jl5 jl5Var, @dza ene eneVar, @fm0 @dza y03 y03Var, @dza cne cneVar) {
        t08.checkNotNullParameter(jl5Var, "firebaseApp");
        t08.checkNotNullParameter(eneVar, "settings");
        t08.checkNotNullParameter(y03Var, "backgroundDispatcher");
        t08.checkNotNullParameter(cneVar, "sessionsActivityLifecycleCallbacks");
        this.a = jl5Var;
        this.b = eneVar;
        Context applicationContext = jl5Var.getApplicationContext().getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(cneVar);
            of1.launch$default(s13.CoroutineScope(y03Var), null, null, new a(cneVar, null), 3, null);
            return;
        }
        Log.e(d, "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + jo7.c);
    }
}
