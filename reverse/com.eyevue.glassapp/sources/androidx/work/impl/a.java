package androidx.work.impl;

import android.content.Context;
import defpackage.brf;
import defpackage.efa;
import defpackage.fpd;
import defpackage.irc;
import defpackage.ke7;
import defpackage.kya;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class a {
    public static final int a = 1;
    public static final int b = 2;
    public static final int c = 3;
    public static final int d = 4;
    public static final int e = 5;
    public static final int f = 6;
    public static final int g = 7;
    public static final int h = 8;
    public static final int i = 9;
    public static final int j = 10;
    public static final int k = 11;
    public static final int l = 12;
    public static final String m = "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
    public static final String n = "INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo";
    public static final String o = "UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0";
    public static final String p = "DROP TABLE IF EXISTS alarmInfo";
    public static final String q = "ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1";
    public static final String r = "ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1";
    public static final String s = "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )";
    public static final String t = "CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)";
    public static final String u = "ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0";
    public static final String v = "INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)";
    public static final String w = "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))";
    public static final String x = "ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0";

    @kya
    public static efa y = new C0188a(1, 2);

    @kya
    public static efa z = new b(3, 4);

    @kya
    public static efa A = new c(4, 5);

    @kya
    public static efa B = new d(6, 7);

    @kya
    public static efa C = new e(7, 8);

    @kya
    public static efa D = new f(8, 9);

    @kya
    public static efa E = new g(11, 12);

    /* JADX INFO: renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    public class C0188a extends efa {
        public C0188a(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            database.execSQL(a.m);
            database.execSQL(a.n);
            database.execSQL(a.p);
            database.execSQL("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    public class b extends efa {
        public b(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            database.execSQL(a.o);
        }
    }

    public class c extends efa {
        public c(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            database.execSQL(a.q);
            database.execSQL(a.r);
        }
    }

    public class d extends efa {
        public d(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            database.execSQL(a.s);
        }
    }

    public class e extends efa {
        public e(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            database.execSQL(a.t);
        }
    }

    public class f extends efa {
        public f(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            database.execSQL(a.u);
        }
    }

    public class g extends efa {
        public g(int startVersion, int endVersion) {
            super(startVersion, endVersion);
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            database.execSQL(a.x);
        }
    }

    public static class h extends efa {
        public final Context a;

        public h(@kya Context context, int startVersion, int endVersion) {
            super(startVersion, endVersion);
            this.a = context;
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            if (this.endVersion >= 10) {
                database.execSQL(a.v, new Object[]{irc.d, 1});
            } else {
                this.a.getSharedPreferences(irc.b, 0).edit().putBoolean(irc.d, true).apply();
            }
        }
    }

    public static class i extends efa {
        public final Context a;

        public i(@kya Context context) {
            super(9, 10);
            this.a = context;
        }

        @Override // defpackage.efa
        public void migrate(@kya brf database) {
            database.execSQL(a.w);
            irc.migrateLegacyPreferences(this.a, database);
            ke7.migrateLegacyIdGenerator(this.a, database);
        }
    }

    private a() {
    }
}
