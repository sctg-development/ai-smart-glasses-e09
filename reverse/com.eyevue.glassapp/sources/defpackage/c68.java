package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c68 {
    public static final /* synthetic */ pc8<Object>[] f = {sdd.property2(new jyc(c68.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    @dza
    public final Context a;

    @dza
    public final String b;

    @dza
    public final ThreadLocal<Boolean> c;

    @dza
    public final s8d d;

    @dza
    public final sg3<jrc> e;

    @si3(c = "com.google.firebase.datastorage.JavaDataStorage$contains$1", f = "JavaDataStorage.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super Boolean>, Object> {
        public int a;
        public final /* synthetic */ jrc.a<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(jrc.a<T> aVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = aVar;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return c68.this.new a(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super Boolean> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5 data = c68.this.e.getData();
                this.a = 1;
                obj = mv5.firstOrNull(data, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            jrc jrcVar = (jrc) obj;
            return fb1.boxBoolean(jrcVar != null ? jrcVar.contains(this.c) : false);
        }
    }

    @si3(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", f = "JavaDataStorage.kt", i = {}, l = {220}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super jrc>, Object> {
        public int a;
        public final /* synthetic */ gm6<spa, u1h> c;

        @si3(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", f = "JavaDataStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<spa, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ gm6<spa, u1h> c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(gm6<? super spa, u1h> gm6Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = gm6Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                a aVar = new a(this.c, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            public final Object invoke(spa spaVar, uy2<? super u1h> uy2Var) {
                return ((a) create(spaVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                this.c.invoke((spa) this.b);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super spa, u1h> gm6Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = gm6Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return c68.this.new b(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super jrc> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    if (t08.areEqual(c68.this.c.get(), fb1.boxBoolean(true))) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    c68.this.c.set(fb1.boxBoolean(true));
                    sg3 sg3Var = c68.this.e;
                    a aVar = new a(this.c, null);
                    this.a = 1;
                    obj = prc.edit(sg3Var, aVar, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                jrc jrcVar = (jrc) obj;
                c68.this.c.set(fb1.boxBoolean(false));
                return jrcVar;
            } catch (Throwable th) {
                c68.this.c.set(fb1.boxBoolean(false));
                throw th;
            }
        }
    }

    @si3(c = "com.google.firebase.datastorage.JavaDataStorage$getAllSync$1", f = "JavaDataStorage.kt", i = {}, l = {ld4.f}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super Map<jrc.a<?>, ? extends Object>>, Object> {
        public int a;

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return c68.this.new c(uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super Map<jrc.a<?>, ? extends Object>> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Map<jrc.a<?>, Object> mapAsMap;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5 data = c68.this.e.getData();
                this.a = 1;
                obj = mv5.firstOrNull(data, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            jrc jrcVar = (jrc) obj;
            return (jrcVar == null || (mapAsMap = jrcVar.asMap()) == null) ? pg9.emptyMap() : mapAsMap;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "com.google.firebase.datastorage.JavaDataStorage$getSync$1", f = "JavaDataStorage.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
    public static final class d<T> extends yrf implements wm6<r13, uy2<? super T>, Object> {
        public int a;
        public final /* synthetic */ jrc.a<T> c;
        public final /* synthetic */ T d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(jrc.a<T> aVar, T t, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = aVar;
            this.d = t;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return c68.this.new d(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super T> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5<T> data = c68.this.e.getData();
                this.a = 1;
                obj = mv5.firstOrNull(data, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            jrc jrcVar = (jrc) obj;
            return (jrcVar == null || (obj2 = jrcVar.get(this.c)) == null) ? this.d : obj2;
        }
    }

    @si3(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", f = "JavaDataStorage.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super jrc>, Object> {
        public int a;
        public final /* synthetic */ jrc.a<T> c;
        public final /* synthetic */ T d;

        @si3(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", f = "JavaDataStorage.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<spa, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ jrc.a<T> c;
            public final /* synthetic */ T d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(jrc.a<T> aVar, T t, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = aVar;
                this.d = t;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            public final Object invoke(spa spaVar, uy2<? super u1h> uy2Var) {
                return ((a) create(spaVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                ((spa) this.b).set(this.c, this.d);
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(jrc.a<T> aVar, T t, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.c = aVar;
            this.d = t;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return c68.this.new e(this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super jrc> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                sg3 sg3Var = c68.this.e;
                a aVar = new a(this.c, this.d, null);
                this.a = 1;
                obj = prc.edit(sg3Var, aVar, this);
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

    public c68(@dza Context context, @dza String str) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "name");
        this.a = context;
        this.b = str;
        this.c = new ThreadLocal<>();
        this.d = erc.preferencesDataStore$default(str, new akd(new gm6() { // from class: a68
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return c68.dataStore_delegate$lambda$0(this.a, (x13) obj);
            }
        }), new gm6() { // from class: b68
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return c68.dataStore_delegate$lambda$1(this.a, (Context) obj);
            }
        }, null, 8, null);
        this.e = getDataStore(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final jrc dataStore_delegate$lambda$0(c68 c68Var, x13 x13Var) {
        t08.checkNotNullParameter(x13Var, "ex");
        Log.w(sdd.getOrCreateKotlinClass(c68.class).getSimpleName(), "CorruptionException in " + c68Var.b + " DataStore running in process " + Process.myPid(), x13Var);
        return lrc.createEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List dataStore_delegate$lambda$1(c68 c68Var, Context context) {
        t08.checkNotNullParameter(context, "it");
        return s82.listOf(are.SharedPreferencesMigration$default(context, c68Var.b, null, 4, null));
    }

    private final sg3<jrc> getDataStore(Context context) {
        return (sg3) this.d.getValue(context, f[0]);
    }

    public final <T> boolean contains(@dza jrc.a<T> aVar) {
        t08.checkNotNullParameter(aVar, "key");
        return ((Boolean) nf1.runBlocking$default(null, new a(aVar, null), 1, null)).booleanValue();
    }

    @dza
    public final jrc editSync(@dza gm6<? super spa, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "transform");
        return (jrc) nf1.runBlocking$default(null, new b(gm6Var, null), 1, null);
    }

    @dza
    public final Map<jrc.a<?>, Object> getAllSync() {
        return (Map) nf1.runBlocking$default(null, new c(null), 1, null);
    }

    @dza
    public final Context getContext() {
        return this.a;
    }

    @dza
    public final String getName() {
        return this.b;
    }

    public final <T> T getSync(@dza jrc.a<T> aVar, T t) {
        t08.checkNotNullParameter(aVar, "key");
        return (T) nf1.runBlocking$default(null, new d(aVar, t, null), 1, null);
    }

    @dza
    public final <T> jrc putSync(@dza jrc.a<T> aVar, T t) {
        t08.checkNotNullParameter(aVar, "key");
        return (jrc) nf1.runBlocking$default(null, new e(aVar, t, null), 1, null);
    }
}
