package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSharedPreferencesMigration.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPreferencesMigration.android.kt\nandroidx/datastore/migrations/SharedPreferencesMigration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,323:1\n1747#2,3:324\n1855#2,2:327\n*S KotlinDebug\n*F\n+ 1 SharedPreferencesMigration.android.kt\nandroidx/datastore/migrations/SharedPreferencesMigration\n*L\n158#1:324,3\n178#1:327,2\n*E\n"})
public final class zqe<T> implements yf3<T> {

    @dza
    public final wm6<T, uy2<? super Boolean>, Object> a;

    @dza
    public final an6<cre, T, uy2<? super T>, Object> b;

    @k1b
    public final Context c;

    @k1b
    public final String d;

    @dza
    public final kk8 e;

    @k1b
    public final Set<String> f;

    @si3(c = "androidx.datastore.migrations.SharedPreferencesMigration$1", f = "SharedPreferencesMigration.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<T, uy2<? super Boolean>, Object> {
        public int a;

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(T t, @k1b uy2<? super Boolean> uy2Var) {
            return ((a) create(t, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(true);
        }
    }

    @si3(c = "androidx.datastore.migrations.SharedPreferencesMigration$2", f = "SharedPreferencesMigration.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<T, uy2<? super Boolean>, Object> {
        public int a;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new b(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(T t, @k1b uy2<? super Boolean> uy2Var) {
            return ((b) create(t, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(true);
        }
    }

    @si3(c = "androidx.datastore.migrations.SharedPreferencesMigration$3", f = "SharedPreferencesMigration.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<T, uy2<? super Boolean>, Object> {
        public int a;

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new c(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(T t, @k1b uy2<? super Boolean> uy2Var) {
            return ((c) create(t, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(true);
        }
    }

    public static final class d extends ah8 implements dm6<SharedPreferences> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, String str) {
            super(0);
            this.a = context;
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final SharedPreferences invoke() {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(this.b, 0);
            t08.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
            return sharedPreferences;
        }
    }

    @smd(24)
    public static final class e {

        @dza
        public static final e a = new e();

        private e() {
        }

        @lb8
        @la4
        public static final boolean deleteSharedPreferences(@dza Context context, @dza String str) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "name");
            return context.deleteSharedPreferences(str);
        }
    }

    @si3(c = "androidx.datastore.migrations.SharedPreferencesMigration", f = "SharedPreferencesMigration.android.kt", i = {0}, l = {151}, m = "shouldMigrate", n = {"this"}, s = {"L$0"})
    public static final class f extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ zqe<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(zqe<T> zqeVar, uy2<? super f> uy2Var) {
            super(uy2Var);
            this.c = zqeVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.shouldMigrate(null, this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public zqe(@dza dm6<? extends SharedPreferences> dm6Var, @dza an6<? super cre, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        this(dm6Var, (Set) null, (wm6) null, an6Var, 6, (oo3) null);
        t08.checkNotNullParameter(dm6Var, "produceSharedPreferences");
        t08.checkNotNullParameter(an6Var, "migrate");
    }

    private final void deleteSharedPreferences(Context context, String str) {
        e.deleteSharedPreferences(context, str);
    }

    private final SharedPreferences getSharedPrefs() {
        return (SharedPreferences) this.e.getValue();
    }

    private final File getSharedPrefsBackup(File file) {
        return new File(file.getPath() + ".bak");
    }

    private final File getSharedPrefsFile(Context context, String str) {
        return new File(new File(context.getApplicationInfo().dataDir, "shared_prefs"), str + androidx.appcompat.widget.a.y);
    }

    @Override // defpackage.yf3
    @k1b
    public Object cleanUp(@dza uy2<? super u1h> uy2Var) throws IOException {
        Context context;
        String str;
        SharedPreferences.Editor editorEdit = getSharedPrefs().edit();
        Set<String> set = this.f;
        if (set == null) {
            editorEdit.clear();
        } else {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
        }
        if (!editorEdit.commit()) {
            throw new IOException("Unable to delete migrated keys from SharedPreferences.");
        }
        if (getSharedPrefs().getAll().isEmpty() && (context = this.c) != null && (str = this.d) != null) {
            deleteSharedPreferences(context, str);
        }
        Set<String> set2 = this.f;
        if (set2 != null) {
            set2.clear();
        }
        return u1h.a;
    }

    @Override // defpackage.yf3
    @k1b
    public Object migrate(T t, @dza uy2<? super T> uy2Var) {
        return this.b.invoke(new cre(getSharedPrefs(), this.f), t, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.yf3
    @k1b
    public Object shouldMigrate(T t, @dza uy2<? super Boolean> uy2Var) {
        f fVar;
        zqe<T> zqeVar;
        if (uy2Var instanceof f) {
            fVar = (f) uy2Var;
            int i = fVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fVar.d = i - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, uy2Var);
            }
        } else {
            fVar = new f(this, uy2Var);
        }
        Object objInvoke = fVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = fVar.d;
        boolean z = true;
        if (i2 == 0) {
            opd.throwOnFailure(objInvoke);
            wm6<T, uy2<? super Boolean>, Object> wm6Var = this.a;
            fVar.a = this;
            fVar.d = 1;
            objInvoke = wm6Var.invoke(t, fVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            zqeVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zqeVar = (zqe) fVar.a;
            opd.throwOnFailure(objInvoke);
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            return fb1.boxBoolean(false);
        }
        Set<String> set = zqeVar.f;
        if (set == null) {
            Map<String, ?> all = zqeVar.getSharedPrefs().getAll();
            t08.checkNotNullExpressionValue(all, "sharedPrefs.all");
            if (all.isEmpty()) {
                z = false;
            }
        } else {
            Set<String> set2 = set;
            SharedPreferences sharedPrefs = zqeVar.getSharedPrefs();
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                z = false;
            } else {
                Iterator<T> it = set2.iterator();
                while (it.hasNext()) {
                    if (sharedPrefs.contains((String) it.next())) {
                    }
                }
                z = false;
            }
        }
        return fb1.boxBoolean(z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public zqe(@dza dm6<? extends SharedPreferences> dm6Var, @dza Set<String> set, @dza an6<? super cre, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        this(dm6Var, set, (wm6) null, an6Var, 4, (oo3) null);
        t08.checkNotNullParameter(dm6Var, "produceSharedPreferences");
        t08.checkNotNullParameter(set, "keysToMigrate");
        t08.checkNotNullParameter(an6Var, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public zqe(@dza Context context, @dza String str, @dza an6<? super cre, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        this(context, str, null, null, an6Var, 12, null);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "sharedPreferencesName");
        t08.checkNotNullParameter(an6Var, "migrate");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public zqe(@dza Context context, @dza String str, @dza Set<String> set, @dza an6<? super cre, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        this(context, str, set, null, an6Var, 8, null);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "sharedPreferencesName");
        t08.checkNotNullParameter(set, "keysToMigrate");
        t08.checkNotNullParameter(an6Var, "migrate");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private zqe(dm6<? extends SharedPreferences> dm6Var, Set<String> set, wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, an6<? super cre, ? super T, ? super uy2<? super T>, ? extends Object> an6Var, Context context, String str) {
        this.a = wm6Var;
        this.b = an6Var;
        this.c = context;
        this.d = str;
        this.e = mm8.lazy(dm6Var);
        this.f = set == bre.getMIGRATE_ALL_KEYS() ? null : d92.toMutableSet(set);
    }

    public /* synthetic */ zqe(dm6 dm6Var, Set set, wm6 wm6Var, an6 an6Var, Context context, String str, int i, oo3 oo3Var) {
        this((dm6<? extends SharedPreferences>) dm6Var, (Set<String>) set, (i & 4) != 0 ? new a(null) : wm6Var, an6Var, context, str);
    }

    public /* synthetic */ zqe(dm6 dm6Var, Set set, wm6 wm6Var, an6 an6Var, int i, oo3 oo3Var) {
        this((dm6<? extends SharedPreferences>) dm6Var, (Set<String>) ((i & 2) != 0 ? bre.getMIGRATE_ALL_KEYS() : set), (i & 4) != 0 ? new b(null) : wm6Var, an6Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public zqe(@dza dm6<? extends SharedPreferences> dm6Var, @dza Set<String> set, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza an6<? super cre, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        this(dm6Var, set, wm6Var, an6Var, (Context) null, (String) null);
        t08.checkNotNullParameter(dm6Var, "produceSharedPreferences");
        t08.checkNotNullParameter(set, "keysToMigrate");
        t08.checkNotNullParameter(wm6Var, "shouldRunMigration");
        t08.checkNotNullParameter(an6Var, "migrate");
    }

    public /* synthetic */ zqe(Context context, String str, Set set, wm6 wm6Var, an6 an6Var, int i, oo3 oo3Var) {
        this(context, str, (i & 4) != 0 ? bre.getMIGRATE_ALL_KEYS() : set, (i & 8) != 0 ? new c(null) : wm6Var, an6Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public zqe(@dza Context context, @dza String str, @dza Set<String> set, @dza wm6<? super T, ? super uy2<? super Boolean>, ? extends Object> wm6Var, @dza an6<? super cre, ? super T, ? super uy2<? super T>, ? extends Object> an6Var) {
        this(new d(context, str), set, wm6Var, an6Var, context, str);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "sharedPreferencesName");
        t08.checkNotNullParameter(set, "keysToMigrate");
        t08.checkNotNullParameter(wm6Var, "shouldRunMigration");
        t08.checkNotNullParameter(an6Var, "migrate");
    }
}
