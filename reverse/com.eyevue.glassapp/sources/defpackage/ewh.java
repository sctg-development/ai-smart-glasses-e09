package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.R;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowRecomposer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n+ 2 JvmActuals.jvm.kt\nandroidx/compose/ui/platform/JvmActuals_jvmKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,444:1\n36#2:445\n361#3,7:446\n42#4,7:453\n66#4,9:461\n1#5:460\n*S KotlinDebug\n*F\n+ 1 WindowRecomposer.android.kt\nandroidx/compose/ui/platform/WindowRecomposer_androidKt\n*L\n100#1:445\n101#1:446,7\n297#1:453,7\n354#1:461,9\n*E\n"})
public final class ewh {

    @dza
    public static final Map<Context, eff<Float>> a = new LinkedHashMap();

    public static final class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ View a;
        public final /* synthetic */ rad b;

        public a(View view, rad radVar) {
            this.a = view;
            this.b = radVar;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@dza View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@dza View view) {
            this.a.removeOnAttachStateChangeListener(this);
            this.b.cancel();
        }
    }

    public static final class b implements n {
        public final /* synthetic */ r13 a;
        public final /* synthetic */ e4c b;
        public final /* synthetic */ rad c;
        public final /* synthetic */ gdd.h<bja> d;
        public final /* synthetic */ View e;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[j.a.values().length];
                try {
                    iArr[j.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[j.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[j.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[j.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[j.a.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[j.a.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[j.a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                a = iArr;
            }
        }

        /* JADX INFO: renamed from: ewh$b$b, reason: collision with other inner class name */
        @si3(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", i = {0}, l = {396}, m = "invokeSuspend", n = {"durationScaleJob"}, s = {"L$0"})
        public static final class C0343b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ gdd.h<bja> c;
            public final /* synthetic */ rad d;
            public final /* synthetic */ js8 e;
            public final /* synthetic */ b f;
            public final /* synthetic */ View m;

            /* JADX INFO: renamed from: ewh$b$b$a */
            @si3(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1", f = "WindowRecomposer.android.kt", i = {}, l = {391}, m = "invokeSuspend", n = {}, s = {})
            public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ eff<Float> b;
                public final /* synthetic */ bja c;

                /* JADX INFO: renamed from: ewh$b$b$a$a, reason: collision with other inner class name */
                public static final class C0344a<T> implements dv5 {
                    public final /* synthetic */ bja a;

                    public C0344a(bja bjaVar) {
                        this.a = bjaVar;
                    }

                    @Override // defpackage.dv5
                    public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                        return emit(((Number) obj).floatValue(), (uy2<? super u1h>) uy2Var);
                    }

                    @k1b
                    public final Object emit(float f, @dza uy2<? super u1h> uy2Var) {
                        this.a.setScaleFactor(f);
                        return u1h.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(eff<Float> effVar, bja bjaVar, uy2<? super a> uy2Var) {
                    super(2, uy2Var);
                    this.b = effVar;
                    this.c = bjaVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new a(this.b, this.c, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        eff<Float> effVar = this.b;
                        C0344a c0344a = new C0344a(this.c);
                        this.a = 1;
                        if (effVar.collect(c0344a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    throw new bg8();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0343b(gdd.h<bja> hVar, rad radVar, js8 js8Var, b bVar, View view, uy2<? super C0343b> uy2Var) {
                super(2, uy2Var);
                this.c = hVar;
                this.d = radVar;
                this.e = js8Var;
                this.f = bVar;
                this.m = view;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                C0343b c0343b = new C0343b(this.c, this.d, this.e, this.f, this.m, uy2Var);
                c0343b.b = obj;
                return c0343b;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0343b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:25:0x006c  */
            /* JADX WARN: Code duplicated, block: B:31:0x0083  */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) throws Throwable {
                s68 s68Var;
                s68 s68VarLaunch$default;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s68Var = (s68) this.b;
                    try {
                        opd.throwOnFailure(obj);
                        if (s68Var != null) {
                            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                        }
                        this.e.getLifecycle().removeObserver(this.f);
                        return u1h.a;
                    } catch (Throwable th) {
                        th = th;
                        if (s68Var != null) {
                            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                        }
                        this.e.getLifecycle().removeObserver(this.f);
                        throw th;
                    }
                }
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                try {
                    bja bjaVar = this.c.a;
                    if (bjaVar != null) {
                        eff animationScaleFlowFor = ewh.getAnimationScaleFlowFor(this.m.getContext().getApplicationContext());
                        bjaVar.setScaleFactor(((Number) animationScaleFlowFor.getValue()).floatValue());
                        s68VarLaunch$default = of1.launch$default(r13Var, null, null, new a(animationScaleFlowFor, bjaVar, null), 3, null);
                    } else {
                        s68VarLaunch$default = null;
                    }
                    try {
                        rad radVar = this.d;
                        this.b = s68VarLaunch$default;
                        this.a = 1;
                        if (radVar.runRecomposeAndApplyChanges(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        s68Var = s68VarLaunch$default;
                        if (s68Var != null) {
                            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                        }
                        this.e.getLifecycle().removeObserver(this.f);
                        return u1h.a;
                    } catch (Throwable th2) {
                        s68Var = s68VarLaunch$default;
                        th = th2;
                        if (s68Var != null) {
                            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
                        }
                        this.e.getLifecycle().removeObserver(this.f);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    s68Var = null;
                }
            }
        }

        public b(r13 r13Var, e4c e4cVar, rad radVar, gdd.h<bja> hVar, View view) {
            this.a = r13Var;
            this.b = e4cVar;
            this.c = radVar;
            this.d = hVar;
            this.e = view;
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
            int i = a.a[aVar.ordinal()];
            if (i == 1) {
                of1.launch$default(this.a, null, v13.UNDISPATCHED, new C0343b(this.d, this.c, js8Var, this, this.e, null), 1, null);
                return;
            }
            if (i == 2) {
                e4c e4cVar = this.b;
                if (e4cVar != null) {
                    e4cVar.resume();
                }
                this.c.resumeCompositionFrameClock();
                return;
            }
            if (i == 3) {
                this.c.pauseCompositionFrameClock();
            } else {
                if (i != 4) {
                    return;
                }
                this.c.cancel();
            }
        }
    }

    @si3(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1", f = "WindowRecomposer.android.kt", i = {0, 1}, l = {117, 123}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class c extends yrf implements wm6<dv5<? super Float>, uy2<? super u1h>, Object> {
        public final /* synthetic */ Context C;
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ ContentResolver d;
        public final /* synthetic */ Uri e;
        public final /* synthetic */ d f;
        public final /* synthetic */ zr1<u1h> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ContentResolver contentResolver, Uri uri, d dVar, zr1<u1h> zr1Var, Context context, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.d = contentResolver;
            this.e = uri;
            this.f = dVar;
            this.m = zr1Var;
            this.C = context;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = new c(this.d, this.e, this.f, this.m, this.C, uy2Var);
            cVar.c = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza dv5<? super Float> dv5Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0054 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0055  */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0048, B:22:0x0058, B:24:0x0060, B:14:0x002d, B:17:0x0042), top: B:31:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0081 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x0082  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:8:0x0019). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r8.b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r4 = r8.c
                dv5 r4 = (defpackage.dv5) r4
                defpackage.opd.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1b
            L19:
                r9 = r4
                goto L48
            L1b:
                r9 = move-exception
                goto L8c
            L1d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L25:
                java.lang.Object r1 = r8.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r4 = r8.c
                dv5 r4 = (defpackage.dv5) r4
                defpackage.opd.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1b
                goto L58
            L31:
                defpackage.opd.throwOnFailure(r9)
                java.lang.Object r9 = r8.c
                dv5 r9 = (defpackage.dv5) r9
                android.content.ContentResolver r1 = r8.d
                android.net.Uri r4 = r8.e
                r5 = 0
                ewh$d r6 = r8.f
                r1.registerContentObserver(r4, r5, r6)
                zr1<u1h> r1 = r8.m     // Catch: java.lang.Throwable -> L1b
                ls1 r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
            L48:
                r8.c = r9     // Catch: java.lang.Throwable -> L1b
                r8.a = r1     // Catch: java.lang.Throwable -> L1b
                r8.b = r3     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r4 = r1.hasNext(r8)     // Catch: java.lang.Throwable -> L1b
                if (r4 != r0) goto L55
                return r0
            L55:
                r7 = r4
                r4 = r9
                r9 = r7
            L58:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L1b
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L1b
                if (r9 == 0) goto L82
                r1.next()     // Catch: java.lang.Throwable -> L1b
                android.content.Context r9 = r8.C     // Catch: java.lang.Throwable -> L1b
                android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L1b
                java.lang.String r5 = "animator_duration_scale"
                r6 = 1065353216(0x3f800000, float:1.0)
                float r9 = android.provider.Settings.Global.getFloat(r9, r5, r6)     // Catch: java.lang.Throwable -> L1b
                java.lang.Float r9 = defpackage.fb1.boxFloat(r9)     // Catch: java.lang.Throwable -> L1b
                r8.c = r4     // Catch: java.lang.Throwable -> L1b
                r8.a = r1     // Catch: java.lang.Throwable -> L1b
                r8.b = r2     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r9 = r4.emit(r9, r8)     // Catch: java.lang.Throwable -> L1b
                if (r9 != r0) goto L19
                return r0
            L82:
                android.content.ContentResolver r9 = r8.d
                ewh$d r0 = r8.f
                r9.unregisterContentObserver(r0)
                u1h r9 = defpackage.u1h.a
                return r9
            L8c:
                android.content.ContentResolver r0 = r8.d
                ewh$d r1 = r8.f
                r0.unregisterContentObserver(r1)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: ewh.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class d extends ContentObserver {
        public final /* synthetic */ zr1<u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(zr1<u1h> zr1Var, Handler handler) {
            super(handler);
            this.a = zr1Var;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, @k1b Uri uri) {
            this.a.mo1088trySendJP2dKIU(u1h.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [y03] */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, bja] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r10v3, types: [y03] */
    @dza
    @o55
    public static final rad createLifecycleAwareWindowRecomposer(@dza View view, @dza y03 y03Var, @k1b j jVar) {
        e4c e4cVar;
        y03 y03Var2;
        ?? bjaVar;
        if (y03Var.get(yy2.s) == null || y03Var.get(fia.K) == null) {
            y03Var = vv.N.getCurrentThread().plus(y03Var);
        }
        fia fiaVar = (fia) y03Var.get(fia.K);
        if (fiaVar != null) {
            e4c e4cVar2 = new e4c(fiaVar);
            e4cVar2.pause();
            e4cVar = e4cVar2;
        } else {
            e4cVar = null;
        }
        gdd.h hVar = new gdd.h();
        aja ajaVar = (aja) y03Var.get(aja.O);
        ?? r0 = ajaVar;
        if (ajaVar == null) {
            bjaVar = new bja();
            hVar.a = bjaVar;
        }
        if (e4cVar != null) {
            r0 = bjaVar;
            y03Var2 = e4cVar;
        } else {
            r0 = bjaVar;
            y03Var2 = tr4.a;
        }
        y03 y03VarPlus = y03Var.plus(y03Var2).plus(r0);
        rad radVar = new rad(y03VarPlus);
        radVar.pauseCompositionFrameClock();
        r13 r13VarCoroutineScope = s13.CoroutineScope(y03VarPlus);
        if (jVar == null) {
            js8 js8Var = gjh.get(view);
            jVar = js8Var != null ? js8Var.getLifecycle() : null;
        }
        if (jVar != null) {
            view.addOnAttachStateChangeListener(new a(view, radVar));
            jVar.addObserver(new b(r13VarCoroutineScope, e4cVar, radVar, hVar, view));
            return radVar;
        }
        op7.throwIllegalStateExceptionForNullCheck("ViewTreeLifecycleOwner not found from " + view);
        throw new bg8();
    }

    public static /* synthetic */ rad createLifecycleAwareWindowRecomposer$default(View view, y03 y03Var, j jVar, int i, Object obj) {
        if ((i & 1) != 0) {
            y03Var = tr4.a;
        }
        if ((i & 2) != 0) {
            jVar = null;
        }
        return createLifecycleAwareWindowRecomposer(view, y03Var, jVar);
    }

    @k1b
    public static final jn2 findViewTreeCompositionContext(@dza View view) {
        jn2 compositionContext = getCompositionContext(view);
        if (compositionContext != null) {
            return compositionContext;
        }
        for (ViewParent parent = view.getParent(); compositionContext == null && (parent instanceof View); parent = parent.getParent()) {
            compositionContext = getCompositionContext((View) parent);
        }
        return compositionContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final eff<Float> getAnimationScaleFlowFor(Context context) {
        eff<Float> effVar;
        Map<Context, eff<Float>> map = a;
        synchronized (map) {
            try {
                eff<Float> effVarStateIn = map.get(context);
                if (effVarStateIn == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    zr1 zr1VarChannel$default = ms1.Channel$default(-1, null, null, 6, null);
                    effVarStateIn = mv5.stateIn(mv5.flow(new c(contentResolver, uriFor, new d(zr1VarChannel$default, w17.createAsync(Looper.getMainLooper())), zr1VarChannel$default, context, null)), s13.MainScope(), mre.a.WhileSubscribed$default(mre.a, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, effVarStateIn);
                }
                effVar = effVarStateIn;
            } catch (Throwable th) {
                throw th;
            }
        }
        return effVar;
    }

    @k1b
    public static final jn2 getCompositionContext(@dza View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof jn2) {
            return (jn2) tag;
        }
        return null;
    }

    private static final View getContentChild(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                return view;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    @dza
    public static final rad getWindowRecomposer(@dza View view) {
        if (!view.isAttachedToWindow()) {
            op7.throwIllegalStateException("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View contentChild = getContentChild(view);
        jn2 compositionContext = getCompositionContext(contentChild);
        if (compositionContext == null) {
            return dwh.a.createAndInstallWindowRecomposer$ui_release(contentChild);
        }
        if (compositionContext instanceof rad) {
            return (rad) compositionContext;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static /* synthetic */ void getWindowRecomposer$annotations(View view) {
    }

    public static final void setCompositionContext(@dza View view, @k1b jn2 jn2Var) {
        view.setTag(R.id.androidx_compose_ui_view_composition_context, jn2Var);
    }
}
