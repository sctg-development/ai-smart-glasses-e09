package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.room.MultiInstanceInvalidationService;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class fh3 {

    @dza
    @cb8
    public final Context a;

    @cb8
    @k1b
    public final String b;

    @dza
    @cb8
    public final crf.c c;

    @dza
    @cb8
    public final lsd.e d;

    @cb8
    @k1b
    public final List<lsd.b> e;

    @cb8
    public final boolean f;

    @dza
    @cb8
    public final lsd.d g;

    @dza
    @cb8
    public final Executor h;

    @dza
    @cb8
    public final Executor i;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @cb8
    @k1b
    public final Intent j;

    @cb8
    public final boolean k;

    @cb8
    public final boolean l;

    @k1b
    public final Set<Integer> m;

    @cb8
    @k1b
    public final String n;

    @cb8
    @k1b
    public final File o;

    @cb8
    @k1b
    public final Callable<InputStream> p;

    @cb8
    @k1b
    public final lsd.f q;

    @dza
    @cb8
    public final List<Object> r;

    @dza
    @cb8
    public final List<jh0> s;

    @cb8
    public final boolean t;

    /* JADX WARN: Multi-variable type inference failed */
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @nrf({"LambdaLast"})
    public fh3(@dza Context context, @k1b String str, @dza crf.c cVar, @dza lsd.e eVar, @k1b List<? extends lsd.b> list, boolean z, @dza lsd.d dVar, @dza Executor executor, @dza Executor executor2, @k1b Intent intent, boolean z2, boolean z3, @k1b Set<Integer> set, @k1b String str2, @k1b File file, @k1b Callable<InputStream> callable, @k1b lsd.f fVar, @dza List<? extends Object> list2, @dza List<? extends jh0> list3) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        t08.checkNotNullParameter(eVar, "migrationContainer");
        t08.checkNotNullParameter(dVar, "journalMode");
        t08.checkNotNullParameter(executor, "queryExecutor");
        t08.checkNotNullParameter(executor2, "transactionExecutor");
        t08.checkNotNullParameter(list2, "typeConverters");
        t08.checkNotNullParameter(list3, "autoMigrationSpecs");
        this.a = context;
        this.b = str;
        this.c = cVar;
        this.d = eVar;
        this.e = list;
        this.f = z;
        this.g = dVar;
        this.h = executor;
        this.i = executor2;
        this.j = intent;
        this.k = z2;
        this.l = z3;
        this.m = set;
        this.n = str2;
        this.o = file;
        this.p = callable;
        this.q = fVar;
        this.r = list2;
        this.s = list3;
        this.t = intent != null;
    }

    public boolean isMigrationRequired(int i, int i2) {
        if ((i > i2 && this.l) || !this.k) {
            return false;
        }
        Set<Integer> set = this.m;
        return set == null || !set.contains(Integer.valueOf(i));
    }

    @qz3(message = "Use [isMigrationRequired(int, int)] which takes\n      [allowDestructiveMigrationOnDowngrade] into account.", replaceWith = @bkd(expression = "isMigrationRequired(version, version + 1)", imports = {}))
    public boolean isMigrationRequiredFrom(int i) {
        return isMigrationRequired(i, i + 1);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @qz3(message = "This constructor is deprecated.", replaceWith = @bkd(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public fh3(@dza Context context, @k1b String str, @dza crf.c cVar, @dza lsd.e eVar, @k1b List<? extends lsd.b> list, boolean z, @dza lsd.d dVar, @dza Executor executor, boolean z2, @k1b Set<Integer> set) {
        this(context, str, cVar, eVar, list, z, dVar, executor, executor, (Intent) null, z2, false, set, (String) null, (File) null, (Callable<InputStream>) null, (lsd.f) null, (List<? extends Object>) t82.emptyList(), (List<? extends jh0>) t82.emptyList());
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        t08.checkNotNullParameter(eVar, "migrationContainer");
        t08.checkNotNullParameter(dVar, "journalMode");
        t08.checkNotNullParameter(executor, "queryExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @qz3(message = "This constructor is deprecated.", replaceWith = @bkd(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public fh3(@dza Context context, @k1b String str, @dza crf.c cVar, @dza lsd.e eVar, @k1b List<? extends lsd.b> list, boolean z, @dza lsd.d dVar, @dza Executor executor, @dza Executor executor2, boolean z2, boolean z3, boolean z4, @k1b Set<Integer> set) {
        this(context, str, cVar, eVar, list, z, dVar, executor, executor2, z2 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z3, z4, set, (String) null, (File) null, (Callable<InputStream>) null, (lsd.f) null, (List<? extends Object>) t82.emptyList(), (List<? extends jh0>) t82.emptyList());
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        t08.checkNotNullParameter(eVar, "migrationContainer");
        t08.checkNotNullParameter(dVar, "journalMode");
        t08.checkNotNullParameter(executor, "queryExecutor");
        t08.checkNotNullParameter(executor2, "transactionExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @qz3(message = "This constructor is deprecated.", replaceWith = @bkd(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public fh3(@dza Context context, @k1b String str, @dza crf.c cVar, @dza lsd.e eVar, @k1b List<? extends lsd.b> list, boolean z, @dza lsd.d dVar, @dza Executor executor, @dza Executor executor2, boolean z2, boolean z3, boolean z4, @k1b Set<Integer> set, @k1b String str2, @k1b File file) {
        this(context, str, cVar, eVar, list, z, dVar, executor, executor2, z2 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z3, z4, set, str2, file, (Callable<InputStream>) null, (lsd.f) null, (List<? extends Object>) t82.emptyList(), (List<? extends jh0>) t82.emptyList());
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        t08.checkNotNullParameter(eVar, "migrationContainer");
        t08.checkNotNullParameter(dVar, "journalMode");
        t08.checkNotNullParameter(executor, "queryExecutor");
        t08.checkNotNullParameter(executor2, "transactionExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @qz3(message = "This constructor is deprecated.", replaceWith = @bkd(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public fh3(@dza Context context, @k1b String str, @dza crf.c cVar, @dza lsd.e eVar, @k1b List<? extends lsd.b> list, boolean z, @dza lsd.d dVar, @dza Executor executor, @dza Executor executor2, boolean z2, boolean z3, boolean z4, @k1b Set<Integer> set, @k1b String str2, @k1b File file, @k1b Callable<InputStream> callable) {
        this(context, str, cVar, eVar, list, z, dVar, executor, executor2, z2 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z3, z4, set, str2, file, callable, (lsd.f) null, (List<? extends Object>) t82.emptyList(), (List<? extends jh0>) t82.emptyList());
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        t08.checkNotNullParameter(eVar, "migrationContainer");
        t08.checkNotNullParameter(dVar, "journalMode");
        t08.checkNotNullParameter(executor, "queryExecutor");
        t08.checkNotNullParameter(executor2, "transactionExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @qz3(message = "This constructor is deprecated.", replaceWith = @bkd(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @nrf({"LambdaLast"})
    public fh3(@dza Context context, @k1b String str, @dza crf.c cVar, @dza lsd.e eVar, @k1b List<? extends lsd.b> list, boolean z, @dza lsd.d dVar, @dza Executor executor, @dza Executor executor2, boolean z2, boolean z3, boolean z4, @k1b Set<Integer> set, @k1b String str2, @k1b File file, @k1b Callable<InputStream> callable, @k1b lsd.f fVar) {
        this(context, str, cVar, eVar, list, z, dVar, executor, executor2, z2 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z3, z4, set, str2, file, callable, fVar, (List<? extends Object>) t82.emptyList(), (List<? extends jh0>) t82.emptyList());
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        t08.checkNotNullParameter(eVar, "migrationContainer");
        t08.checkNotNullParameter(dVar, "journalMode");
        t08.checkNotNullParameter(executor, "queryExecutor");
        t08.checkNotNullParameter(executor2, "transactionExecutor");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @qz3(message = "This constructor is deprecated.", replaceWith = @bkd(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @nrf({"LambdaLast"})
    public fh3(@dza Context context, @k1b String str, @dza crf.c cVar, @dza lsd.e eVar, @k1b List<? extends lsd.b> list, boolean z, @dza lsd.d dVar, @dza Executor executor, @dza Executor executor2, boolean z2, boolean z3, boolean z4, @k1b Set<Integer> set, @k1b String str2, @k1b File file, @k1b Callable<InputStream> callable, @k1b lsd.f fVar, @dza List<? extends Object> list2) {
        this(context, str, cVar, eVar, list, z, dVar, executor, executor2, z2 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z3, z4, set, str2, file, callable, fVar, list2, (List<? extends jh0>) t82.emptyList());
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        t08.checkNotNullParameter(eVar, "migrationContainer");
        t08.checkNotNullParameter(dVar, "journalMode");
        t08.checkNotNullParameter(executor, "queryExecutor");
        t08.checkNotNullParameter(executor2, "transactionExecutor");
        t08.checkNotNullParameter(list2, "typeConverters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @qz3(message = "This constructor is deprecated.", replaceWith = @bkd(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @nrf({"LambdaLast"})
    public fh3(@dza Context context, @k1b String str, @dza crf.c cVar, @dza lsd.e eVar, @k1b List<? extends lsd.b> list, boolean z, @dza lsd.d dVar, @dza Executor executor, @dza Executor executor2, boolean z2, boolean z3, boolean z4, @k1b Set<Integer> set, @k1b String str2, @k1b File file, @k1b Callable<InputStream> callable, @k1b lsd.f fVar, @dza List<? extends Object> list2, @dza List<? extends jh0> list3) {
        this(context, str, cVar, eVar, list, z, dVar, executor, executor2, z2 ? new Intent(context, (Class<?>) MultiInstanceInvalidationService.class) : null, z3, z4, set, str2, file, callable, (lsd.f) null, list2, list3);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(cVar, "sqliteOpenHelperFactory");
        t08.checkNotNullParameter(eVar, "migrationContainer");
        t08.checkNotNullParameter(dVar, "journalMode");
        t08.checkNotNullParameter(executor, "queryExecutor");
        t08.checkNotNullParameter(executor2, "transactionExecutor");
        t08.checkNotNullParameter(list2, "typeConverters");
        t08.checkNotNullParameter(list3, "autoMigrationSpecs");
    }
}
