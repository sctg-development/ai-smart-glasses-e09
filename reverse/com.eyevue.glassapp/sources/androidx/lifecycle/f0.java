package androidx.lifecycle;

import android.app.Application;
import defpackage.be9;
import defpackage.cb8;
import defpackage.dza;
import defpackage.e63;
import defpackage.fpd;
import defpackage.gb8;
import defpackage.jhh;
import defpackage.jw;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.mhh;
import defpackage.oo3;
import defpackage.pa8;
import defpackage.pb8;
import defpackage.phh;
import defpackage.rhh;
import defpackage.t08;
import defpackage.thh;
import defpackage.uhh;
import defpackage.wb8;
import defpackage.xv3;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class f0 {

    @dza
    public static final b b = new b(null);

    @dza
    @cb8
    public static final e63.b<String> c = rhh.a.a;

    @dza
    public final phh a;

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ f0 create$default(b bVar, uhh uhhVar, c cVar, e63 e63Var, int i, Object obj) {
            if ((i & 2) != 0) {
                cVar = rhh.a.getDefaultFactory$lifecycle_viewmodel_release(uhhVar);
            }
            if ((i & 4) != 0) {
                e63Var = rhh.a.getDefaultCreationExtras$lifecycle_viewmodel_release(uhhVar);
            }
            return bVar.create(uhhVar, cVar, e63Var);
        }

        @lb8
        @dza
        public final f0 create(@dza uhh uhhVar, @dza c cVar, @dza e63 e63Var) {
            t08.checkNotNullParameter(uhhVar, "owner");
            t08.checkNotNullParameter(cVar, "factory");
            t08.checkNotNullParameter(e63Var, "extras");
            return new f0(uhhVar.getViewModelStore(), cVar, e63Var);
        }

        private b() {
        }

        @lb8
        @dza
        public final f0 create(@dza thh thhVar, @dza c cVar, @dza e63 e63Var) {
            t08.checkNotNullParameter(thhVar, "store");
            t08.checkNotNullParameter(cVar, "factory");
            t08.checkNotNullParameter(e63Var, "extras");
            return new f0(thhVar, cVar, e63Var);
        }

        public static /* synthetic */ f0 create$default(b bVar, thh thhVar, c cVar, e63 e63Var, int i, Object obj) {
            if ((i & 2) != 0) {
                cVar = xv3.b;
            }
            if ((i & 4) != 0) {
                e63Var = e63.a.b;
            }
            return bVar.create(thhVar, cVar, e63Var);
        }
    }

    public interface c {

        @dza
        public static final a a = a.a;

        public static final class a {
            public static final /* synthetic */ a a = new a();

            private a() {
            }

            @lb8
            @dza
            public final c from(@dza mhh<?>... mhhVarArr) {
                t08.checkNotNullParameter(mhhVarArr, "initializers");
                return rhh.a.createInitializerFactory$lifecycle_viewmodel_release((mhh<?>[]) Arrays.copyOf(mhhVarArr, mhhVarArr.length));
            }
        }

        @lb8
        @dza
        static c from(@dza mhh<?>... mhhVarArr) {
            return a.from(mhhVarArr);
        }

        @dza
        default <T extends jhh> T create(@dza Class<T> cls) {
            t08.checkNotNullParameter(cls, "modelClass");
            return (T) rhh.a.unsupportedCreateViewModel$lifecycle_viewmodel_release();
        }

        @dza
        default <T extends jhh> T create(@dza Class<T> cls, @dza e63 e63Var) {
            t08.checkNotNullParameter(cls, "modelClass");
            t08.checkNotNullParameter(e63Var, "extras");
            return (T) create(cls);
        }

        @dza
        default <T extends jhh> T create(@dza wb8<T> wb8Var, @dza e63 e63Var) {
            t08.checkNotNullParameter(wb8Var, "modelClass");
            t08.checkNotNullParameter(e63Var, "extras");
            return (T) create(pa8.getJavaClass((wb8) wb8Var), e63Var);
        }
    }

    public static class d implements c {

        @k1b
        public static d c;

        @dza
        public static final a b = new a(null);

        @dza
        @cb8
        public static final e63.b<String> d = rhh.a.a;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @lb8
            public static /* synthetic */ void getInstance$annotations() {
            }

            @dza
            @fpd({fpd.a.LIBRARY_GROUP})
            public final d getInstance() {
                if (d.c == null) {
                    d.c = new d();
                }
                d dVar = d.c;
                t08.checkNotNull(dVar);
                return dVar;
            }

            private a() {
            }
        }

        @dza
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final d getInstance() {
            return b.getInstance();
        }

        @Override // androidx.lifecycle.f0.c
        @dza
        public <T extends jhh> T create(@dza Class<T> cls) {
            t08.checkNotNullParameter(cls, "modelClass");
            return (T) pb8.a.createViewModel(cls);
        }

        @Override // androidx.lifecycle.f0.c
        @dza
        public <T extends jhh> T create(@dza Class<T> cls, @dza e63 e63Var) {
            t08.checkNotNullParameter(cls, "modelClass");
            t08.checkNotNullParameter(e63Var, "extras");
            return (T) create(cls);
        }

        @Override // androidx.lifecycle.f0.c
        @dza
        public <T extends jhh> T create(@dza wb8<T> wb8Var, @dza e63 e63Var) {
            t08.checkNotNullParameter(wb8Var, "modelClass");
            t08.checkNotNullParameter(e63Var, "extras");
            return (T) create(pa8.getJavaClass((wb8) wb8Var), e63Var);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static class e {
        public void onRequery(@dza jhh jhhVar) {
            t08.checkNotNullParameter(jhhVar, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public f0(@dza thh thhVar, @dza c cVar) {
        this(thhVar, cVar, null, 4, null);
        t08.checkNotNullParameter(thhVar, "store");
        t08.checkNotNullParameter(cVar, "factory");
    }

    @lb8
    @dza
    public static final f0 create(@dza thh thhVar, @dza c cVar, @dza e63 e63Var) {
        return b.create(thhVar, cVar, e63Var);
    }

    @be9
    @dza
    public final <T extends jhh> T get(@dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(wb8Var, "modelClass");
        return (T) phh.getViewModel$lifecycle_viewmodel_release$default(this.a, wb8Var, null, 2, null);
    }

    public static class a extends d {

        @k1b
        public static a g;

        @k1b
        public final Application e;

        @dza
        public static final b f = new b(null);

        @dza
        @cb8
        public static final e63.b<Application> h = new C0132a();

        /* JADX INFO: renamed from: androidx.lifecycle.f0$a$a, reason: collision with other inner class name */
        public static final class C0132a implements e63.b<Application> {
        }

        public static final class b {
            public /* synthetic */ b(oo3 oo3Var) {
                this();
            }

            @lb8
            @dza
            public final a getInstance(@dza Application application) {
                t08.checkNotNullParameter(application, "application");
                if (a.g == null) {
                    a.g = new a(application);
                }
                a aVar = a.g;
                t08.checkNotNull(aVar);
                return aVar;
            }

            private b() {
            }
        }

        private a(Application application, int i) {
            this.e = application;
        }

        @lb8
        @dza
        public static final a getInstance(@dza Application application) {
            return f.getInstance(application);
        }

        @Override // androidx.lifecycle.f0.d, androidx.lifecycle.f0.c
        @dza
        public <T extends jhh> T create(@dza Class<T> cls, @dza e63 e63Var) {
            t08.checkNotNullParameter(cls, "modelClass");
            t08.checkNotNullParameter(e63Var, "extras");
            if (this.e != null) {
                return (T) create(cls);
            }
            Application application = (Application) e63Var.get(h);
            if (application != null) {
                return (T) create(cls, application);
            }
            if (jw.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.create(cls);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@dza Application application) {
            this(application, 0);
            t08.checkNotNullParameter(application, "application");
        }

        @Override // androidx.lifecycle.f0.d, androidx.lifecycle.f0.c
        @dza
        public <T extends jhh> T create(@dza Class<T> cls) {
            t08.checkNotNullParameter(cls, "modelClass");
            Application application = this.e;
            if (application != null) {
                return (T) create(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        private final <T extends jhh> T create(Class<T> cls, Application application) {
            if (jw.class.isAssignableFrom(cls)) {
                try {
                    T tNewInstance = cls.getConstructor(Application.class).newInstance(application);
                    t08.checkNotNullExpressionValue(tNewInstance, "{\n                try {\n…          }\n            }");
                    return tNewInstance;
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e);
                } catch (InstantiationException e2) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e2);
                } catch (NoSuchMethodException e3) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e3);
                } catch (InvocationTargetException e4) {
                    throw new RuntimeException("Cannot create an instance of " + cls, e4);
                }
            }
            return (T) super.create(cls);
        }
    }

    private f0(phh phhVar) {
        this.a = phhVar;
    }

    @lb8
    @dza
    public static final f0 create(@dza uhh uhhVar, @dza c cVar, @dza e63 e63Var) {
        return b.create(uhhVar, cVar, e63Var);
    }

    @be9
    @dza
    public <T extends jhh> T get(@dza Class<T> cls) {
        t08.checkNotNullParameter(cls, "modelClass");
        return (T) get(pa8.getKotlinClass(cls));
    }

    @be9
    @dza
    public final <T extends jhh> T get(@dza String str, @dza wb8<T> wb8Var) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(wb8Var, "modelClass");
        return (T) this.a.getViewModel$lifecycle_viewmodel_release(wb8Var, str);
    }

    public /* synthetic */ f0(thh thhVar, c cVar, e63 e63Var, int i, oo3 oo3Var) {
        this(thhVar, cVar, (i & 4) != 0 ? e63.a.b : e63Var);
    }

    @be9
    @dza
    public <T extends jhh> T get(@dza String str, @dza Class<T> cls) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(cls, "modelClass");
        return (T) this.a.getViewModel$lifecycle_viewmodel_release(pa8.getKotlinClass(cls), str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public f0(@dza thh thhVar, @dza c cVar, @dza e63 e63Var) {
        this(new phh(thhVar, cVar, e63Var));
        t08.checkNotNullParameter(thhVar, "store");
        t08.checkNotNullParameter(cVar, "factory");
        t08.checkNotNullParameter(e63Var, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(@dza uhh uhhVar) {
        t08.checkNotNullParameter(uhhVar, "owner");
        thh viewModelStore = uhhVar.getViewModelStore();
        rhh rhhVar = rhh.a;
        this(viewModelStore, rhhVar.getDefaultFactory$lifecycle_viewmodel_release(uhhVar), rhhVar.getDefaultCreationExtras$lifecycle_viewmodel_release(uhhVar));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(@dza uhh uhhVar, @dza c cVar) {
        this(uhhVar.getViewModelStore(), cVar, rhh.a.getDefaultCreationExtras$lifecycle_viewmodel_release(uhhVar));
        t08.checkNotNullParameter(uhhVar, "owner");
        t08.checkNotNullParameter(cVar, "factory");
    }
}
