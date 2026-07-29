package androidx.work.impl;

import android.content.Context;
import defpackage.arc;
import defpackage.brc;
import defpackage.brf;
import defpackage.crf;
import defpackage.eh3;
import defpackage.exh;
import defpackage.fpd;
import defpackage.fxh;
import defpackage.huf;
import defpackage.hxh;
import defpackage.hz3;
import defpackage.iuf;
import defpackage.iug;
import defpackage.ixh;
import defpackage.kk6;
import defpackage.ksd;
import defpackage.kya;
import defpackage.lsd;
import defpackage.lz3;
import defpackage.m7d;
import defpackage.rxh;
import defpackage.sxh;
import defpackage.twh;
import defpackage.uxh;
import defpackage.vxh;
import defpackage.yxh;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@iug({androidx.work.b.class, yxh.class})
@eh3(entities = {hz3.class, rxh.class, uxh.class, huf.class, exh.class, hxh.class, arc.class}, version = 12)
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class WorkDatabase extends lsd {
    public static final String a = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ";
    public static final String b = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    public static final long c = TimeUnit.DAYS.toMillis(1);

    public class a implements crf.c {
        public final /* synthetic */ Context a;

        public a(final Context val$context) {
            this.a = val$context;
        }

        @Override // crf.c
        @kya
        public crf create(@kya crf.b configuration) {
            crf.b.a aVarBuilder = crf.b.builder(this.a);
            aVarBuilder.name(configuration.b).callback(configuration.c).noBackupDirectory(true);
            return new kk6().create(aVarBuilder.build());
        }
    }

    public class b extends lsd.b {
        @Override // lsd.b
        public void onOpen(@kya brf db) {
            super.onOpen(db);
            db.beginTransaction();
            try {
                db.execSQL(WorkDatabase.c());
                db.setTransactionSuccessful();
            } finally {
                db.endTransaction();
            }
        }
    }

    public static lsd.b a() {
        return new b();
    }

    public static long b() {
        return System.currentTimeMillis() - c;
    }

    @kya
    public static String c() {
        return a + b() + b;
    }

    @kya
    public static WorkDatabase create(@kya final Context context, @kya Executor queryExecutor, boolean useTestDatabase) {
        lsd.a aVarDatabaseBuilder;
        if (useTestDatabase) {
            aVarDatabaseBuilder = ksd.inMemoryDatabaseBuilder(context, WorkDatabase.class).allowMainThreadQueries();
        } else {
            aVarDatabaseBuilder = ksd.databaseBuilder(context, WorkDatabase.class, twh.getWorkDatabaseName());
            aVarDatabaseBuilder.openHelperFactory(new a(context));
        }
        return (WorkDatabase) aVarDatabaseBuilder.setQueryExecutor(queryExecutor).addCallback(a()).addMigrations(androidx.work.impl.a.y).addMigrations(new androidx.work.impl.a.h(context, 2, 3)).addMigrations(androidx.work.impl.a.z).addMigrations(androidx.work.impl.a.A).addMigrations(new androidx.work.impl.a.h(context, 5, 6)).addMigrations(androidx.work.impl.a.B).addMigrations(androidx.work.impl.a.C).addMigrations(androidx.work.impl.a.D).addMigrations(new androidx.work.impl.a.i(context)).addMigrations(new androidx.work.impl.a.h(context, 10, 11)).addMigrations(androidx.work.impl.a.E).fallbackToDestructiveMigration().build();
    }

    @kya
    public abstract lz3 dependencyDao();

    @kya
    public abstract brc preferenceDao();

    @kya
    public abstract m7d rawWorkInfoDao();

    @kya
    public abstract iuf systemIdInfoDao();

    @kya
    public abstract fxh workNameDao();

    @kya
    public abstract ixh workProgressDao();

    @kya
    public abstract sxh workSpecDao();

    @kya
    public abstract vxh workTagDao();
}
