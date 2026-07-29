package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n+ 2 Synchronization.jvm.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n*L\n1#1,432:1\n26#2:433\n26#2:434\n26#2:435\n26#2:436\n26#2:437\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncTypefaceCache\n*L\n369#1:433\n380#1:434\n392#1:435\n399#1:436\n420#1:437\n*E\n"})
public final class ma0 {
    public static final int e = 8;

    @dza
    public final Object a = a.m3246constructorimpl(null);

    @dza
    public final ec9<b, a> b = new ec9<>(16);

    @dza
    public final qte<b, a> c = new qte<>(0, 1, null);

    @dza
    public final gtf d = atf.createSynchronizedObject();

    @db8
    public static final class a {

        @k1b
        public final Object a;

        private /* synthetic */ a(Object obj) {
            this.a = obj;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ a m3245boximpl(Object obj) {
            return new a(obj);
        }

        @dza
        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static Object m3246constructorimpl(@k1b Object obj) {
            return obj;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3247equalsimpl(Object obj, Object obj2) {
            return (obj2 instanceof a) && t08.areEqual(obj, ((a) obj2).m3252unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3248equalsimpl0(Object obj, Object obj2) {
            return t08.areEqual(obj, obj2);
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3249hashCodeimpl(Object obj) {
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* JADX INFO: renamed from: isPermanentFailure-impl, reason: not valid java name */
        public static final boolean m3250isPermanentFailureimpl(Object obj) {
            return obj == null;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3251toStringimpl(Object obj) {
            return "AsyncTypefaceResult(result=" + obj + ')';
        }

        public boolean equals(Object obj) {
            return m3247equalsimpl(this.a, obj);
        }

        @k1b
        public final Object getResult() {
            return this.a;
        }

        public int hashCode() {
            return m3249hashCodeimpl(this.a);
        }

        public String toString() {
            return m3251toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ Object m3252unboximpl() {
            return this.a;
        }
    }

    @ddf(parameters = 0)
    public static final class b {
        public static final int c = 8;

        @dza
        public final fc6 a;

        @k1b
        public final Object b;

        public b(@dza fc6 fc6Var, @k1b Object obj) {
            this.a = fc6Var;
            this.b = obj;
        }

        public static /* synthetic */ b copy$default(b bVar, fc6 fc6Var, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                fc6Var = bVar.a;
            }
            if ((i & 2) != 0) {
                obj = bVar.b;
            }
            return bVar.copy(fc6Var, obj);
        }

        @dza
        public final fc6 component1() {
            return this.a;
        }

        @k1b
        public final Object component2() {
            return this.b;
        }

        @dza
        public final b copy(@dza fc6 fc6Var, @k1b Object obj) {
            return new b(fc6Var, obj);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t08.areEqual(this.a, bVar.a) && t08.areEqual(this.b, bVar.b);
        }

        @dza
        public final fc6 getFont() {
            return this.a;
        }

        @k1b
        public final Object getLoaderKey() {
            return this.b;
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            Object obj = this.b;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        @dza
        public String toString() {
            return "Key(font=" + this.a + ", loaderKey=" + this.b + ')';
        }
    }

    @si3(c = "androidx.compose.ui.text.font.AsyncTypefaceCache", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0, 0, 0}, l = {398}, m = "runCached", n = {"this", "key", "forever"}, s = {"L$0", "L$1", "Z$0"})
    public static final class c extends xy2 {
        public Object a;
        public Object b;
        public boolean c;
        public /* synthetic */ Object d;
        public int f;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return ma0.this.runCached(null, null, false, null, this);
        }
    }

    public static /* synthetic */ void put$default(ma0 ma0Var, fc6 fc6Var, wfc wfcVar, Object obj, boolean z, int i, Object obj2) {
        if ((i & 8) != 0) {
            z = false;
        }
        ma0Var.put(fc6Var, wfcVar, obj, z);
    }

    @k1b
    /* JADX INFO: renamed from: get-1ASDuI8, reason: not valid java name */
    public final a m3244get1ASDuI8(@dza fc6 fc6Var, @dza wfc wfcVar) {
        a aVar;
        b bVar = new b(fc6Var, wfcVar.getCacheKey());
        synchronized (this.d) {
            aVar = this.b.get(bVar);
            if (aVar == null) {
                aVar = this.c.get(bVar);
            }
        }
        return aVar;
    }

    public final void put(@dza fc6 fc6Var, @dza wfc wfcVar, @k1b Object obj, boolean z) {
        b bVar = new b(fc6Var, wfcVar.getCacheKey());
        synchronized (this.d) {
            try {
                if (obj == null) {
                    this.c.put(bVar, a.m3245boximpl(this.a));
                } else if (z) {
                    this.c.put(bVar, a.m3245boximpl(a.m3246constructorimpl(obj)));
                } else {
                    this.b.put(bVar, a.m3245boximpl(a.m3246constructorimpl(obj)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object runCached(@dza fc6 fc6Var, @dza wfc wfcVar, boolean z, @dza gm6<? super uy2<Object>, ? extends Object> gm6Var, @dza uy2<Object> uy2Var) {
        c cVar;
        ma0 ma0Var;
        b bVar;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.f = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object obj = cVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.f;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            b bVar2 = new b(fc6Var, wfcVar.getCacheKey());
            synchronized (this.d) {
                try {
                    a aVar = this.b.get(bVar2);
                    if (aVar == null) {
                        aVar = this.c.get(bVar2);
                    }
                    if (aVar != null) {
                        return aVar.m3252unboximpl();
                    }
                    u1h u1hVar = u1h.a;
                    cVar.a = this;
                    cVar.b = bVar2;
                    cVar.c = z;
                    cVar.f = 1;
                    Object objInvoke = gm6Var.invoke(cVar);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ma0Var = this;
                    obj = objInvoke;
                    bVar = bVar2;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = cVar.c;
            bVar = (b) cVar.b;
            ma0Var = (ma0) cVar.a;
            opd.throwOnFailure(obj);
        }
        synchronized (ma0Var.d) {
            try {
                if (obj == null) {
                    ma0Var.c.put(bVar, a.m3245boximpl(ma0Var.a));
                } else if (z) {
                    ma0Var.c.put(bVar, a.m3245boximpl(a.m3246constructorimpl(obj)));
                } else {
                    ma0Var.b.put(bVar, a.m3245boximpl(a.m3246constructorimpl(obj)));
                }
                u1h u1hVar2 = u1h.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }

    @k1b
    public final Object runCachedBlocking(@dza fc6 fc6Var, @dza wfc wfcVar, @dza dm6<? extends Object> dm6Var) {
        synchronized (this.d) {
            try {
                b bVar = new b(fc6Var, wfcVar.getCacheKey());
                a aVar = (a) this.b.get(bVar);
                if (aVar == null) {
                    aVar = (a) this.c.get(bVar);
                }
                if (aVar != null) {
                    Object objM3252unboximpl = aVar.m3252unboximpl();
                    wp7.finallyStart(2);
                    wp7.finallyEnd(2);
                    return objM3252unboximpl;
                }
                u1h u1hVar = u1h.a;
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                Object objInvoke = dm6Var.invoke();
                put$default(this, fc6Var, wfcVar, objInvoke, false, 8, null);
                return objInvoke;
            } catch (Throwable th) {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                throw th;
            }
        }
    }
}
