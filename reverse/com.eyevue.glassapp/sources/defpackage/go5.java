package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nFirebaseSessionsDependencies.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirebaseSessionsDependencies.kt\ncom/google/firebase/sessions/api/FirebaseSessionsDependencies\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,100:1\n462#2:101\n412#2:102\n1246#3,2:103\n1249#3:116\n116#4,11:105\n*S KotlinDebug\n*F\n+ 1 FirebaseSessionsDependencies.kt\ncom/google/firebase/sessions/api/FirebaseSessionsDependencies\n*L\n75#1:101\n75#1:102\n75#1:103,2\n75#1:116\n76#1:105,11\n*E\n"})
public final class go5 {

    @dza
    public static final go5 a = new go5();
    public static final Map<bne.a, a> b = Collections.synchronizedMap(new LinkedHashMap());

    public static final class a {

        @dza
        public final ira a;

        @k1b
        public bne b;

        public a(@dza ira iraVar, @k1b bne bneVar) {
            t08.checkNotNullParameter(iraVar, "mutex");
            this.a = iraVar;
            this.b = bneVar;
        }

        public static /* synthetic */ a copy$default(a aVar, ira iraVar, bne bneVar, int i, Object obj) {
            if ((i & 1) != 0) {
                iraVar = aVar.a;
            }
            if ((i & 2) != 0) {
                bneVar = aVar.b;
            }
            return aVar.copy(iraVar, bneVar);
        }

        @dza
        public final ira component1() {
            return this.a;
        }

        @k1b
        public final bne component2() {
            return this.b;
        }

        @dza
        public final a copy(@dza ira iraVar, @k1b bne bneVar) {
            t08.checkNotNullParameter(iraVar, "mutex");
            return new a(iraVar, bneVar);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t08.areEqual(this.a, aVar.a) && t08.areEqual(this.b, aVar.b);
        }

        @dza
        public final ira getMutex() {
            return this.a;
        }

        @k1b
        public final bne getSubscriber() {
            return this.b;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            bne bneVar = this.b;
            return iHashCode + (bneVar == null ? 0 : bneVar.hashCode());
        }

        public final void setSubscriber(@k1b bne bneVar) {
            this.b = bneVar;
        }

        @dza
        public String toString() {
            return "Dependency(mutex=" + this.a + ", subscriber=" + this.b + ')';
        }

        public /* synthetic */ a(ira iraVar, bne bneVar, int i, oo3 oo3Var) {
            this(iraVar, (i & 2) != 0 ? null : bneVar);
        }
    }

    @si3(c = "com.google.firebase.sessions.api.FirebaseSessionsDependencies", f = "FirebaseSessionsDependencies.kt", i = {0, 0, 0}, l = {BuiltinOperator.RANK}, m = "getRegisteredSubscribers$com_google_firebase_firebase_sessions", n = {"destination$iv$iv", "subscriberName", "$this$withLock_u24default$iv"}, s = {"L$0", "L$2", "L$3"})
    public static final class b extends xy2 {
        public int F;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public Object f;
        public /* synthetic */ Object m;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.m = obj;
            this.F |= Integer.MIN_VALUE;
            return go5.this.getRegisteredSubscribers$com_google_firebase_firebase_sessions(this);
        }
    }

    private go5() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @lb8
    public static final void addDependency(@dza bne.a aVar) {
        t08.checkNotNullParameter(aVar, "subscriberName");
        Map<bne.a, a> map = b;
        if (map.containsKey(aVar)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Dependency ");
            sb.append(aVar);
            sb.append(" already added.");
            return;
        }
        t08.checkNotNullExpressionValue(map, "dependencies");
        map.put(aVar, new a(ora.Mutex(true), null, 2, 0 == true ? 1 : 0));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Dependency to ");
        sb2.append(aVar);
        sb2.append(" added.");
    }

    private final a getDependency(bne.a aVar) {
        Map<bne.a, a> map = b;
        t08.checkNotNullExpressionValue(map, "dependencies");
        a aVar2 = map.get(aVar);
        if (aVar2 != null) {
            t08.checkNotNullExpressionValue(aVar2, "getOrElse(...)");
            return aVar2;
        }
        throw new IllegalStateException("Cannot get dependency " + aVar + ". Dependencies should be added at class load time.");
    }

    @lb8
    public static final void register(@dza bne bneVar) {
        t08.checkNotNullParameter(bneVar, "subscriber");
        bne.a sessionSubscriberName = bneVar.getSessionSubscriberName();
        a dependency = a.getDependency(sessionSubscriberName);
        if (dependency.getSubscriber() != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Subscriber ");
            sb.append(sessionSubscriberName);
            sb.append(" already registered.");
            return;
        }
        dependency.setSubscriber(bneVar);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Subscriber ");
        sb2.append(sessionSubscriberName);
        sb2.append(" registered.");
        ira.a.unlock$default(dependency.getMutex(), null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0071  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a1 -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    public final java.lang.Object getRegisteredSubscribers$com_google_firebase_firebase_sessions(@defpackage.dza defpackage.uy2<? super java.util.Map<bne.a, ? extends defpackage.bne>> r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof go5.b
            if (r0 == 0) goto L13
            r0 = r11
            go5$b r0 = (go5.b) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            go5$b r0 = new go5$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.m
            java.lang.Object r1 = defpackage.w08.getCOROUTINE_SUSPENDED()
            int r2 = r0.F
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r2 = r0.f
            java.lang.Object r5 = r0.e
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.d
            ira r6 = (defpackage.ira) r6
            java.lang.Object r7 = r0.c
            bne$a r7 = (bne.a) r7
            java.lang.Object r8 = r0.b
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.a
            java.util.Map r9 = (java.util.Map) r9
            defpackage.opd.throwOnFailure(r11)
            goto La2
        L40:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L48:
            defpackage.opd.throwOnFailure(r11)
            java.util.Map<bne$a, go5$a> r11 = defpackage.go5.b
            java.lang.String r2 = "dependencies"
            defpackage.t08.checkNotNullExpressionValue(r11, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r5 = r11.size()
            int r5 = defpackage.og9.mapCapacity(r5)
            r2.<init>(r5)
            java.util.Set r11 = r11.entrySet()
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
            r8 = r11
            r5 = r2
        L6b:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto Lb5
            java.lang.Object r11 = r8.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r6 = r11.getKey()
            r7 = r6
            bne$a r7 = (bne.a) r7
            java.lang.Object r11 = r11.getValue()
            go5$a r11 = (go5.a) r11
            ira r6 = r11.getMutex()
            r0.a = r5
            r0.b = r8
            r0.c = r7
            r0.d = r6
            r0.e = r5
            r0.f = r2
            r0.F = r3
            java.lang.Object r11 = r6.lock(r4, r0)
            if (r11 != r1) goto La1
            return r1
        La1:
            r9 = r5
        La2:
            go5 r11 = defpackage.go5.a     // Catch: java.lang.Throwable -> Lb0
            bne r11 = r11.getSubscriber$com_google_firebase_firebase_sessions(r7)     // Catch: java.lang.Throwable -> Lb0
            r6.unlock(r4)
            r5.put(r2, r11)
            r5 = r9
            goto L6b
        Lb0:
            r11 = move-exception
            r6.unlock(r4)
            throw r11
        Lb5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.go5.getRegisteredSubscribers$com_google_firebase_firebase_sessions(uy2):java.lang.Object");
    }

    @dza
    @mkh
    public final bne getSubscriber$com_google_firebase_firebase_sessions(@dza bne.a aVar) {
        t08.checkNotNullParameter(aVar, "subscriberName");
        bne subscriber = getDependency(aVar).getSubscriber();
        if (subscriber != null) {
            return subscriber;
        }
        throw new IllegalStateException("Subscriber " + aVar + " has not been registered.");
    }

    @mkh
    public final void reset$com_google_firebase_firebase_sessions() {
        b.clear();
    }
}
