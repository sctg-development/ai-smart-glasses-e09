package com.google.firebase.firestore;

import com.google.firebase.firestore.d;
import com.google.firebase.firestore.f;
import com.google.firebase.firestore.h;
import com.google.firebase.firestore.p;
import defpackage.dm6;
import defpackage.dv5;
import defpackage.dza;
import defpackage.fl5;
import defpackage.gm6;
import defpackage.iu5;
import defpackage.jl5;
import defpackage.mv5;
import defpackage.opd;
import defpackage.p9f;
import defpackage.q05;
import defpackage.qda;
import defpackage.s13;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uvc;
import defpackage.uy2;
import defpackage.vx4;
import defpackage.vx8;
import defpackage.w08;
import defpackage.wm6;
import defpackage.wp7;
import defpackage.ws1;
import defpackage.xy2;
import defpackage.yrf;
import defpackage.yvc;
import defpackage.zg5;
import java.util.List;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes5.dex */
@p9f({"SMAP\nFirestore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Firestore.kt\ncom/google/firebase/firestore/FirestoreKt\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,298:1\n49#2:299\n51#2:303\n49#2:304\n51#2:308\n49#2:309\n51#2:316\n46#3:300\n51#3:302\n46#3:305\n51#3:307\n46#3,6:310\n105#4:301\n105#4:306\n*S KotlinDebug\n*F\n+ 1 Firestore.kt\ncom/google/firebase/firestore/FirestoreKt\n*L\n283#1:299\n283#1:303\n297#1:304\n297#1:308\n297#1:309\n297#1:316\n283#1:300\n283#1:302\n297#1:305\n297#1:307\n297#1:310,6\n283#1:301\n297#1:306\n*E\n"})
public final class h {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a<T> implements iu5<List<T>> {
        public final /* synthetic */ iu5 a;

        /* JADX INFO: renamed from: com.google.firebase.firestore.h$a$a, reason: collision with other inner class name */
        public static final class C0261a extends xy2 {
            public /* synthetic */ Object a;
            public int b;

            public C0261a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Firestore.kt\ncom/google/firebase/firestore/FirestoreKt\n*L\n1#1,49:1\n50#2:50\n283#3:51\n*E\n"})
        public static final class b<T> implements dv5 {
            public final /* synthetic */ dv5 a;

            /* JADX INFO: renamed from: com.google.firebase.firestore.h$a$b$a, reason: collision with other inner class name */
            @si3(c = "com.google.firebase.firestore.FirestoreKt$dataObjects$$inlined$map$1$2", f = "Firestore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class C0262a extends xy2 {
                public /* synthetic */ Object a;
                public int b;
                public Object c;

                public C0262a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return b.this.emit(null, this);
                }
            }

            public b(dv5 dv5Var) {
                this.a = dv5Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // defpackage.dv5
            public final Object emit(Object obj, uy2 uy2Var) {
                C0262a c0262a;
                if (uy2Var instanceof C0262a) {
                    c0262a = (C0262a) uy2Var;
                    int i = c0262a.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0262a.b = i - Integer.MIN_VALUE;
                    } else {
                        c0262a = new C0262a(uy2Var);
                    }
                } else {
                    c0262a = new C0262a(uy2Var);
                }
                Object obj2 = c0262a.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0262a.b;
                if (i2 == 0) {
                    opd.throwOnFailure(obj2);
                    dv5 dv5Var = this.a;
                    t08.reifiedOperationMarker(4, "T");
                    List<T> objects = ((p) obj).toObjects(Object.class);
                    c0262a.b = 1;
                    if (dv5Var.emit(objects, c0262a) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj2);
                }
                return u1h.a;
            }

            public final Object emit$$forInline(Object obj, uy2 uy2Var) {
                wp7.mark(4);
                new C0262a(uy2Var);
                wp7.mark(5);
                dv5 dv5Var = this.a;
                t08.reifiedOperationMarker(4, "T");
                List<T> objects = ((p) obj).toObjects(Object.class);
                wp7.mark(0);
                dv5Var.emit(objects, uy2Var);
                wp7.mark(1);
                return u1h.a;
            }
        }

        public a(iu5 iu5Var) {
            this.a = iu5Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            iu5 iu5Var = this.a;
            t08.needClassReification();
            Object objCollect = iu5Var.collect(new b(dv5Var), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new C0261a(uy2Var);
            wp7.mark(5);
            iu5 iu5Var = this.a;
            t08.needClassReification();
            b bVar = new b(dv5Var);
            wp7.mark(0);
            iu5Var.collect(bVar, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class b<T> implements iu5<T> {
        public final /* synthetic */ iu5 a;

        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int b;

            public a(uy2 uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return b.this.collect(null, this);
            }
        }

        /* JADX INFO: renamed from: com.google.firebase.firestore.h$b$b, reason: collision with other inner class name */
        @p9f({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Firestore.kt\ncom/google/firebase/firestore/FirestoreKt\n*L\n1#1,49:1\n50#2:50\n297#3:51\n*E\n"})
        public static final class C0263b<T> implements dv5 {
            public final /* synthetic */ dv5 a;

            /* JADX INFO: renamed from: com.google.firebase.firestore.h$b$b$a */
            @si3(c = "com.google.firebase.firestore.FirestoreKt$dataObjects$$inlined$map$2$2", f = "Firestore.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class a extends xy2 {
                public /* synthetic */ Object a;
                public int b;
                public Object c;

                public a(uy2 uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return C0263b.this.emit(null, this);
                }
            }

            public C0263b(dv5 dv5Var) {
                this.a = dv5Var;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.dv5
            public final Object emit(Object obj, uy2 uy2Var) {
                a aVar;
                if (uy2Var instanceof a) {
                    aVar = (a) uy2Var;
                    int i = aVar.b;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        aVar.b = i - Integer.MIN_VALUE;
                    } else {
                        aVar = new a(uy2Var);
                    }
                } else {
                    aVar = new a(uy2Var);
                }
                Object obj2 = aVar.a;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = aVar.b;
                if (i2 == 0) {
                    opd.throwOnFailure(obj2);
                    dv5 dv5Var = this.a;
                    t08.reifiedOperationMarker(4, "T");
                    Object object = ((com.google.firebase.firestore.d) obj).toObject(Object.class);
                    aVar.b = 1;
                    if (dv5Var.emit(object, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj2);
                }
                return u1h.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final Object emit$$forInline(Object obj, uy2 uy2Var) {
                wp7.mark(4);
                new a(uy2Var);
                wp7.mark(5);
                dv5 dv5Var = this.a;
                t08.reifiedOperationMarker(4, "T");
                Object object = ((com.google.firebase.firestore.d) obj).toObject(Object.class);
                wp7.mark(0);
                dv5Var.emit(object, uy2Var);
                wp7.mark(1);
                return u1h.a;
            }
        }

        public b(iu5 iu5Var) {
            this.a = iu5Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5 dv5Var, uy2 uy2Var) {
            iu5 iu5Var = this.a;
            t08.needClassReification();
            Object objCollect = iu5Var.collect(new C0263b(dv5Var), uy2Var);
            return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
        }

        public Object collect$$forInline(dv5 dv5Var, uy2 uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            iu5 iu5Var = this.a;
            t08.needClassReification();
            C0263b c0263b = new C0263b(dv5Var);
            wp7.mark(0);
            iu5Var.collect(c0263b, uy2Var);
            wp7.mark(1);
            return u1h.a;
        }
    }

    @si3(c = "com.google.firebase.firestore.FirestoreKt$snapshots$1", f = "Firestore.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<yvc<? super com.google.firebase.firestore.d>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ com.google.firebase.firestore.c c;
        public final /* synthetic */ qda d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(com.google.firebase.firestore.c cVar, qda qdaVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = cVar;
            this.d = qdaVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(yvc yvcVar, com.google.firebase.firestore.d dVar, f fVar) {
            if (fVar != null) {
                s13.cancel(yvcVar, "Error getting DocumentReference snapshot", fVar);
            } else if (dVar != null) {
                ws1.trySendBlocking(yvcVar, dVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u1h invokeSuspend$lambda$1(vx8 vx8Var) {
            vx8Var.remove();
            return u1h.a;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            c cVar = new c(this.c, this.d, uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super com.google.firebase.firestore.d> yvcVar, uy2<? super u1h> uy2Var) {
            return ((c) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                final yvc yvcVar = (yvc) this.b;
                final vx8 vx8VarAddSnapshotListener = this.c.addSnapshotListener(q05.d, this.d, new vx4() { // from class: xp5
                    @Override // defpackage.vx4
                    public final void onEvent(Object obj2, f fVar) {
                        h.c.invokeSuspend$lambda$0(yvcVar, (d) obj2, fVar);
                    }
                });
                t08.checkNotNullExpressionValue(vx8VarAddSnapshotListener, "addSnapshotListener(...)");
                dm6 dm6Var = new dm6() { // from class: yp5
                    @Override // defpackage.dm6
                    public final Object invoke() {
                        return h.c.invokeSuspend$lambda$1(vx8VarAddSnapshotListener);
                    }
                };
                this.a = 1;
                if (uvc.awaitClose(yvcVar, dm6Var, this) == coroutine_suspended) {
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

    @si3(c = "com.google.firebase.firestore.FirestoreKt$snapshots$2", f = "Firestore.kt", i = {}, l = {MediaPlayer.Event.TimeChanged}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<yvc<? super p>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ n c;
        public final /* synthetic */ qda d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(n nVar, qda qdaVar, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = nVar;
            this.d = qdaVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(yvc yvcVar, p pVar, f fVar) {
            if (fVar != null) {
                s13.cancel(yvcVar, "Error getting Query snapshot", fVar);
            } else if (pVar != null) {
                ws1.trySendBlocking(yvcVar, pVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final u1h invokeSuspend$lambda$1(vx8 vx8Var) {
            vx8Var.remove();
            return u1h.a;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            d dVar = new d(this.c, this.d, uy2Var);
            dVar.b = obj;
            return dVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(yvc<? super p> yvcVar, uy2<? super u1h> uy2Var) {
            return ((d) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                final yvc yvcVar = (yvc) this.b;
                final vx8 vx8VarAddSnapshotListener = this.c.addSnapshotListener(q05.d, this.d, new vx4() { // from class: zp5
                    @Override // defpackage.vx4
                    public final void onEvent(Object obj2, f fVar) {
                        h.d.invokeSuspend$lambda$0(yvcVar, (p) obj2, fVar);
                    }
                });
                t08.checkNotNullExpressionValue(vx8VarAddSnapshotListener, "addSnapshotListener(...)");
                dm6 dm6Var = new dm6() { // from class: aq5
                    @Override // defpackage.dm6
                    public final Object invoke() {
                        return h.d.invokeSuspend$lambda$1(vx8VarAddSnapshotListener);
                    }
                };
                this.a = 1;
                if (uvc.awaitClose(yvcVar, dm6Var, this) == coroutine_suspended) {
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

    public static final /* synthetic */ <T> iu5<List<T>> dataObjects(n nVar, qda qdaVar) {
        t08.checkNotNullParameter(nVar, "<this>");
        t08.checkNotNullParameter(qdaVar, "metadataChanges");
        iu5<p> iu5VarSnapshots = snapshots(nVar, qdaVar);
        t08.needClassReification();
        return new a(iu5VarSnapshots);
    }

    public static /* synthetic */ iu5 dataObjects$default(n nVar, qda qdaVar, int i, Object obj) {
        if ((i & 1) != 0) {
            qdaVar = qda.EXCLUDE;
        }
        t08.checkNotNullParameter(nVar, "<this>");
        t08.checkNotNullParameter(qdaVar, "metadataChanges");
        iu5<p> iu5VarSnapshots = snapshots(nVar, qdaVar);
        t08.needClassReification();
        return new a(iu5VarSnapshots);
    }

    @dza
    public static final FirebaseFirestore firestore(@dza fl5 fl5Var, @dza jl5 jl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(jl5Var, "app");
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance(jl5Var);
        t08.checkNotNullExpressionValue(firebaseFirestore, "getInstance(...)");
        return firebaseFirestore;
    }

    @dza
    public static final g firestoreSettings(@dza gm6<? super g.b, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        g.b bVar = new g.b();
        gm6Var.invoke(bVar);
        g gVarBuild = bVar.build();
        t08.checkNotNullExpressionValue(gVarBuild, "build(...)");
        return gVarBuild;
    }

    public static final /* synthetic */ <T> T getField(com.google.firebase.firestore.d dVar, String str) {
        t08.checkNotNullParameter(dVar, "<this>");
        t08.checkNotNullParameter(str, "field");
        t08.reifiedOperationMarker(4, "T");
        return (T) dVar.get(str, Object.class);
    }

    @dza
    public static final FirebaseFirestore getFirestore(@dza fl5 fl5Var) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance();
        t08.checkNotNullExpressionValue(firebaseFirestore, "getInstance(...)");
        return firebaseFirestore;
    }

    @dza
    public static final j memoryCacheSettings(@dza gm6<? super j.b, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        j.b bVarNewBuilder = j.newBuilder();
        t08.checkNotNullExpressionValue(bVarNewBuilder, "newBuilder(...)");
        gm6Var.invoke(bVarNewBuilder);
        j jVarBuild = bVarNewBuilder.build();
        t08.checkNotNullExpressionValue(jVarBuild, "build(...)");
        return jVarBuild;
    }

    @dza
    public static final k memoryEagerGcSettings(@dza gm6<? super k.b, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        k.b bVarNewBuilder = k.newBuilder();
        t08.checkNotNullExpressionValue(bVarNewBuilder, "newBuilder(...)");
        gm6Var.invoke(bVarNewBuilder);
        k kVarBuild = bVarNewBuilder.build();
        t08.checkNotNullExpressionValue(kVarBuild, "build(...)");
        return kVarBuild;
    }

    @dza
    public static final l memoryLruGcSettings(@dza gm6<? super l.b, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        l.b bVarNewBuilder = l.newBuilder();
        t08.checkNotNullExpressionValue(bVarNewBuilder, "newBuilder(...)");
        gm6Var.invoke(bVarNewBuilder);
        l lVarBuild = bVarNewBuilder.build();
        t08.checkNotNullExpressionValue(lVarBuild, "build(...)");
        return lVarBuild;
    }

    @dza
    public static final m persistentCacheSettings(@dza gm6<? super m.b, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        m.b bVarNewBuilder = m.newBuilder();
        t08.checkNotNullExpressionValue(bVarNewBuilder, "newBuilder(...)");
        gm6Var.invoke(bVarNewBuilder);
        m mVarBuild = bVarNewBuilder.build();
        t08.checkNotNullExpressionValue(mVarBuild, "build(...)");
        return mVarBuild;
    }

    @dza
    public static final iu5<com.google.firebase.firestore.d> snapshots(@dza com.google.firebase.firestore.c cVar, @dza qda qdaVar) {
        t08.checkNotNullParameter(cVar, "<this>");
        t08.checkNotNullParameter(qdaVar, "metadataChanges");
        return mv5.callbackFlow(new c(cVar, qdaVar, null));
    }

    public static /* synthetic */ iu5 snapshots$default(com.google.firebase.firestore.c cVar, qda qdaVar, int i, Object obj) {
        if ((i & 1) != 0) {
            qdaVar = qda.EXCLUDE;
        }
        return snapshots(cVar, qdaVar);
    }

    public static final /* synthetic */ <T> T toObject(com.google.firebase.firestore.d dVar) {
        t08.checkNotNullParameter(dVar, "<this>");
        t08.reifiedOperationMarker(4, "T");
        return (T) dVar.toObject(Object.class);
    }

    public static final /* synthetic */ <T> List<T> toObjects(p pVar) {
        t08.checkNotNullParameter(pVar, "<this>");
        t08.reifiedOperationMarker(4, "T");
        List<T> objects = pVar.toObjects(Object.class);
        t08.checkNotNullExpressionValue(objects, "toObjects(...)");
        return objects;
    }

    @dza
    public static final FirebaseFirestore firestore(@dza fl5 fl5Var, @dza jl5 jl5Var, @dza String str) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(jl5Var, "app");
        t08.checkNotNullParameter(str, "database");
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance(jl5Var, str);
        t08.checkNotNullExpressionValue(firebaseFirestore, "getInstance(...)");
        return firebaseFirestore;
    }

    public static final /* synthetic */ <T> T getField(com.google.firebase.firestore.d dVar, String str, com.google.firebase.firestore.d.a aVar) {
        t08.checkNotNullParameter(dVar, "<this>");
        t08.checkNotNullParameter(str, "field");
        t08.checkNotNullParameter(aVar, "serverTimestampBehavior");
        t08.reifiedOperationMarker(4, "T");
        return (T) dVar.get(str, Object.class, aVar);
    }

    @dza
    public static final iu5<p> snapshots(@dza n nVar, @dza qda qdaVar) {
        t08.checkNotNullParameter(nVar, "<this>");
        t08.checkNotNullParameter(qdaVar, "metadataChanges");
        return mv5.callbackFlow(new d(nVar, qdaVar, null));
    }

    public static final /* synthetic */ <T> T toObject(com.google.firebase.firestore.d dVar, com.google.firebase.firestore.d.a aVar) {
        t08.checkNotNullParameter(dVar, "<this>");
        t08.checkNotNullParameter(aVar, "serverTimestampBehavior");
        t08.reifiedOperationMarker(4, "T");
        return (T) dVar.toObject(Object.class, aVar);
    }

    public static final /* synthetic */ <T> List<T> toObjects(p pVar, com.google.firebase.firestore.d.a aVar) {
        t08.checkNotNullParameter(pVar, "<this>");
        t08.checkNotNullParameter(aVar, "serverTimestampBehavior");
        t08.reifiedOperationMarker(4, "T");
        List<T> objects = pVar.toObjects(Object.class, aVar);
        t08.checkNotNullExpressionValue(objects, "toObjects(...)");
        return objects;
    }

    public static final /* synthetic */ <T> iu5<T> dataObjects(com.google.firebase.firestore.c cVar, qda qdaVar) {
        t08.checkNotNullParameter(cVar, "<this>");
        t08.checkNotNullParameter(qdaVar, "metadataChanges");
        iu5<com.google.firebase.firestore.d> iu5VarSnapshots = snapshots(cVar, qdaVar);
        t08.needClassReification();
        return new b(iu5VarSnapshots);
    }

    @dza
    public static final FirebaseFirestore firestore(@dza fl5 fl5Var, @dza String str) {
        t08.checkNotNullParameter(fl5Var, "<this>");
        t08.checkNotNullParameter(str, "database");
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance(str);
        t08.checkNotNullExpressionValue(firebaseFirestore, "getInstance(...)");
        return firebaseFirestore;
    }

    public static final /* synthetic */ <T> T getField(com.google.firebase.firestore.d dVar, zg5 zg5Var) {
        t08.checkNotNullParameter(dVar, "<this>");
        t08.checkNotNullParameter(zg5Var, "fieldPath");
        t08.reifiedOperationMarker(4, "T");
        return (T) dVar.get(zg5Var, Object.class);
    }

    public static /* synthetic */ iu5 snapshots$default(n nVar, qda qdaVar, int i, Object obj) {
        if ((i & 1) != 0) {
            qdaVar = qda.EXCLUDE;
        }
        return snapshots(nVar, qdaVar);
    }

    public static final /* synthetic */ <T> T toObject(o oVar) {
        t08.checkNotNullParameter(oVar, "<this>");
        t08.reifiedOperationMarker(4, "T");
        return (T) oVar.toObject(Object.class);
    }

    public static final /* synthetic */ <T> T getField(com.google.firebase.firestore.d dVar, zg5 zg5Var, com.google.firebase.firestore.d.a aVar) {
        t08.checkNotNullParameter(dVar, "<this>");
        t08.checkNotNullParameter(zg5Var, "fieldPath");
        t08.checkNotNullParameter(aVar, "serverTimestampBehavior");
        t08.reifiedOperationMarker(4, "T");
        return (T) dVar.get(zg5Var, Object.class, aVar);
    }

    public static final /* synthetic */ <T> T toObject(o oVar, com.google.firebase.firestore.d.a aVar) {
        t08.checkNotNullParameter(oVar, "<this>");
        t08.checkNotNullParameter(aVar, "serverTimestampBehavior");
        t08.reifiedOperationMarker(4, "T");
        return (T) oVar.toObject(Object.class, aVar);
    }

    public static /* synthetic */ iu5 dataObjects$default(com.google.firebase.firestore.c cVar, qda qdaVar, int i, Object obj) {
        if ((i & 1) != 0) {
            qdaVar = qda.EXCLUDE;
        }
        t08.checkNotNullParameter(cVar, "<this>");
        t08.checkNotNullParameter(qdaVar, "metadataChanges");
        iu5<com.google.firebase.firestore.d> iu5VarSnapshots = snapshots(cVar, qdaVar);
        t08.needClassReification();
        return new b(iu5VarSnapshots);
    }
}
