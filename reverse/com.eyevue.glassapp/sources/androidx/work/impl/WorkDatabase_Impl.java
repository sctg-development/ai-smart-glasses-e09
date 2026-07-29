package androidx.work.impl;

import defpackage.brc;
import defpackage.brf;
import defpackage.crc;
import defpackage.crf;
import defpackage.fh3;
import defpackage.fxh;
import defpackage.gwf;
import defpackage.gxh;
import defpackage.iuf;
import defpackage.ixh;
import defpackage.juf;
import defpackage.jxh;
import defpackage.lsd;
import defpackage.lz3;
import defpackage.m7d;
import defpackage.msd;
import defpackage.mz3;
import defpackage.n7d;
import defpackage.nsd;
import defpackage.s18;
import defpackage.sxh;
import defpackage.txh;
import defpackage.vxh;
import defpackage.wxh;
import defpackage.zd3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public volatile sxh d;
    public volatile lz3 e;
    public volatile vxh f;
    public volatile iuf g;
    public volatile fxh h;
    public volatile ixh i;
    public volatile brc j;
    public volatile m7d k;

    public class a extends nsd.b {
        public a(int version) {
            super(version);
        }

        @Override // nsd.b
        public void createAllTables(brf _db) {
            _db.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            _db.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            _db.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            _db.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            _db.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            _db.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            _db.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            _db.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            _db.execSQL(androidx.work.impl.a.m);
            _db.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            _db.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            _db.execSQL(androidx.work.impl.a.s);
            _db.execSQL(androidx.work.impl.a.w);
            _db.execSQL(msd.g);
            _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // nsd.b
        public void dropAllTables(brf _db) {
            _db.execSQL("DROP TABLE IF EXISTS `Dependency`");
            _db.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
            _db.execSQL("DROP TABLE IF EXISTS `WorkTag`");
            _db.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
            _db.execSQL("DROP TABLE IF EXISTS `WorkName`");
            _db.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
            _db.execSQL("DROP TABLE IF EXISTS `Preference`");
            if (((lsd) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) WorkDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                }
            }
        }

        @Override // nsd.b
        public void onCreate(brf _db) {
            if (((lsd) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) WorkDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                }
            }
        }

        @Override // nsd.b
        public void onOpen(brf _db) {
            ((lsd) WorkDatabase_Impl.this).mDatabase = _db;
            _db.execSQL("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.internalInitInvalidationTracker(_db);
            if (((lsd) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) WorkDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
                }
            }
        }

        @Override // nsd.b
        public void onPostMigrate(brf _db) {
        }

        @Override // nsd.b
        public void onPreMigrate(brf _db) {
            zd3.dropFtsSyncTriggers(_db);
        }

        @Override // nsd.b
        public nsd.c onValidateSchema(brf _db) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new gwf.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new gwf.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new gwf.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new gwf.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new gwf.f("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            hashSet2.add(new gwf.f("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            gwf gwfVar = new gwf("Dependency", map, hashSet, hashSet2);
            gwf gwfVar2 = gwf.read(_db, "Dependency");
            if (!gwfVar.equals(gwfVar2)) {
                return new nsd.c(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
            }
            HashMap map2 = new HashMap(25);
            map2.put("id", new gwf.a("id", "TEXT", true, 1, null, 1));
            map2.put(androidx.media3.exoplayer.offline.a.n, new gwf.a(androidx.media3.exoplayer.offline.a.n, "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new gwf.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new gwf.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new gwf.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new gwf.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new gwf.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new gwf.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new gwf.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new gwf.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new gwf.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new gwf.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("period_start_time", new gwf.a("period_start_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new gwf.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new gwf.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new gwf.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new gwf.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("required_network_type", new gwf.a("required_network_type", "INTEGER", false, 0, null, 1));
            map2.put("requires_charging", new gwf.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new gwf.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new gwf.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new gwf.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new gwf.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new gwf.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new gwf.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new gwf.f("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
            hashSet4.add(new gwf.f("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
            gwf gwfVar3 = new gwf("WorkSpec", map2, hashSet3, hashSet4);
            gwf gwfVar4 = gwf.read(_db, "WorkSpec");
            if (!gwfVar3.equals(gwfVar4)) {
                return new nsd.c(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + gwfVar3 + "\n Found:\n" + gwfVar4);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new gwf.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new gwf.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new gwf.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new gwf.f("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
            gwf gwfVar5 = new gwf("WorkTag", map3, hashSet5, hashSet6);
            gwf gwfVar6 = gwf.read(_db, "WorkTag");
            if (!gwfVar5.equals(gwfVar6)) {
                return new nsd.c(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + gwfVar5 + "\n Found:\n" + gwfVar6);
            }
            HashMap map4 = new HashMap(2);
            map4.put("work_spec_id", new gwf.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("system_id", new gwf.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new gwf.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            gwf gwfVar7 = new gwf("SystemIdInfo", map4, hashSet7, new HashSet(0));
            gwf gwfVar8 = gwf.read(_db, "SystemIdInfo");
            if (!gwfVar7.equals(gwfVar8)) {
                return new nsd.c(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + gwfVar7 + "\n Found:\n" + gwfVar8);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new gwf.a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new gwf.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new gwf.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new gwf.f("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
            gwf gwfVar9 = new gwf("WorkName", map5, hashSet8, hashSet9);
            gwf gwfVar10 = gwf.read(_db, "WorkName");
            if (!gwfVar9.equals(gwfVar10)) {
                return new nsd.c(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + gwfVar9 + "\n Found:\n" + gwfVar10);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new gwf.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put("progress", new gwf.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new gwf.d("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            gwf gwfVar11 = new gwf("WorkProgress", map6, hashSet10, new HashSet(0));
            gwf gwfVar12 = gwf.read(_db, "WorkProgress");
            if (!gwfVar11.equals(gwfVar12)) {
                return new nsd.c(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + gwfVar11 + "\n Found:\n" + gwfVar12);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new gwf.a("key", "TEXT", true, 1, null, 1));
            map7.put("long_value", new gwf.a("long_value", "INTEGER", false, 0, null, 1));
            gwf gwfVar13 = new gwf("Preference", map7, new HashSet(0), new HashSet(0));
            gwf gwfVar14 = gwf.read(_db, "Preference");
            if (gwfVar13.equals(gwfVar14)) {
                return new nsd.c(true, null);
            }
            return new nsd.c(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + gwfVar13 + "\n Found:\n" + gwfVar14);
        }
    }

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("PRAGMA defer_foreign_keys = TRUE");
            writableDatabase.execSQL("DELETE FROM `Dependency`");
            writableDatabase.execSQL("DELETE FROM `WorkSpec`");
            writableDatabase.execSQL("DELETE FROM `WorkTag`");
            writableDatabase.execSQL("DELETE FROM `SystemIdInfo`");
            writableDatabase.execSQL("DELETE FROM `WorkName`");
            writableDatabase.execSQL("DELETE FROM `WorkProgress`");
            writableDatabase.execSQL("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // defpackage.lsd
    public s18 createInvalidationTracker() {
        return new s18(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 configuration) {
        return configuration.c.create(crf.b.builder(configuration.a).name(configuration.b).callback(new nsd(configuration, new a(12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6")).build());
    }

    @Override // androidx.work.impl.WorkDatabase
    public lz3 dependencyDao() {
        lz3 lz3Var;
        if (this.e != null) {
            return this.e;
        }
        synchronized (this) {
            try {
                if (this.e == null) {
                    this.e = new mz3(this);
                }
                lz3Var = this.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lz3Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public brc preferenceDao() {
        brc brcVar;
        if (this.j != null) {
            return this.j;
        }
        synchronized (this) {
            try {
                if (this.j == null) {
                    this.j = new crc(this);
                }
                brcVar = this.j;
            } catch (Throwable th) {
                throw th;
            }
        }
        return brcVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public m7d rawWorkInfoDao() {
        m7d m7dVar;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            try {
                if (this.k == null) {
                    this.k = new n7d(this);
                }
                m7dVar = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m7dVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public iuf systemIdInfoDao() {
        iuf iufVar;
        if (this.g != null) {
            return this.g;
        }
        synchronized (this) {
            try {
                if (this.g == null) {
                    this.g = new juf(this);
                }
                iufVar = this.g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iufVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public fxh workNameDao() {
        fxh fxhVar;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            try {
                if (this.h == null) {
                    this.h = new gxh(this);
                }
                fxhVar = this.h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fxhVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public ixh workProgressDao() {
        ixh ixhVar;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            try {
                if (this.i == null) {
                    this.i = new jxh(this);
                }
                ixhVar = this.i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ixhVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public sxh workSpecDao() {
        sxh sxhVar;
        if (this.d != null) {
            return this.d;
        }
        synchronized (this) {
            try {
                if (this.d == null) {
                    this.d = new txh(this);
                }
                sxhVar = this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sxhVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public vxh workTagDao() {
        vxh vxhVar;
        if (this.f != null) {
            return this.f;
        }
        synchronized (this) {
            try {
                if (this.f == null) {
                    this.f = new wxh(this);
                }
                vxhVar = this.f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return vxhVar;
    }
}
