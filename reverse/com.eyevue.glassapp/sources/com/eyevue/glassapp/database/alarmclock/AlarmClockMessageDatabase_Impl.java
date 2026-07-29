package com.eyevue.glassapp.database.alarmclock;

import com.eyevue.glassapp.services.AlarmReceiver;
import defpackage.brf;
import defpackage.crf;
import defpackage.efa;
import defpackage.fh3;
import defpackage.gwf;
import defpackage.jh0;
import defpackage.kya;
import defpackage.lsd;
import defpackage.msd;
import defpackage.nsd;
import defpackage.s18;
import defpackage.zd3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class AlarmClockMessageDatabase_Impl extends AlarmClockMessageDatabase {
    private volatile AlarmClockMessageDao _alarmClockMessageDao;

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `AlarmClock`");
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
        return new s18(this, new HashMap(0), new HashMap(0), "AlarmClock");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 configuration) {
        return configuration.c.create(crf.b.builder(configuration.a).name(configuration.b).callback(new nsd(configuration, new nsd.b(1) { // from class: com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDatabase_Impl.1
            @Override // nsd.b
            public void createAllTables(brf _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `AlarmClock` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `alarmDescription` TEXT, `alarmTitle` TEXT, `alarmTime` INTEGER NOT NULL, `alarmRepeat` INTEGER NOT NULL, `isSyncCalendar` INTEGER NOT NULL, `isOutOfTime` INTEGER NOT NULL, `isOpen` INTEGER NOT NULL, `createTime` INTEGER NOT NULL, `calendarId` INTEGER NOT NULL)");
                _db.execSQL(msd.g);
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '33255e174dae91d48dac91a94b855e3a')");
            }

            @Override // nsd.b
            public void dropAllTables(brf _db) {
                _db.execSQL("DROP TABLE IF EXISTS `AlarmClock`");
                if (((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // nsd.b
            public void onCreate(brf _db) {
                if (((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            @Override // nsd.b
            public void onOpen(brf _db) {
                ((lsd) AlarmClockMessageDatabase_Impl.this).mDatabase = _db;
                AlarmClockMessageDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) AlarmClockMessageDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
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
                HashMap map = new HashMap(10);
                map.put("id", new gwf.a("id", "INTEGER", true, 1, null, 1));
                map.put("alarmDescription", new gwf.a("alarmDescription", "TEXT", false, 0, null, 1));
                map.put("alarmTitle", new gwf.a("alarmTitle", "TEXT", false, 0, null, 1));
                map.put("alarmTime", new gwf.a("alarmTime", "INTEGER", true, 0, null, 1));
                map.put("alarmRepeat", new gwf.a("alarmRepeat", "INTEGER", true, 0, null, 1));
                map.put("isSyncCalendar", new gwf.a("isSyncCalendar", "INTEGER", true, 0, null, 1));
                map.put("isOutOfTime", new gwf.a("isOutOfTime", "INTEGER", true, 0, null, 1));
                map.put("isOpen", new gwf.a("isOpen", "INTEGER", true, 0, null, 1));
                map.put("createTime", new gwf.a("createTime", "INTEGER", true, 0, null, 1));
                map.put(AlarmReceiver.e, new gwf.a(AlarmReceiver.e, "INTEGER", true, 0, null, 1));
                gwf gwfVar = new gwf("AlarmClock", map, new HashSet(0), new HashSet(0));
                gwf gwfVar2 = gwf.read(_db, "AlarmClock");
                if (gwfVar.equals(gwfVar2)) {
                    return new nsd.c(true, null);
                }
                return new nsd.c(false, "AlarmClock(com.eyevue.glassapp.database.alarmclock.AlarmClockMessage).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
            }
        }, "33255e174dae91d48dac91a94b855e3a", "1e45769704f951988a6fd711727c737b")).build());
    }

    @Override // defpackage.lsd
    public List<efa> getAutoMigrations(@kya Map<Class<? extends jh0>, jh0> autoMigrationSpecsMap) {
        return Arrays.asList(new efa[0]);
    }

    @Override // defpackage.lsd
    public Set<Class<? extends jh0>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // defpackage.lsd
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(AlarmClockMessageDao.class, AlarmClockMessageDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.eyevue.glassapp.database.alarmclock.AlarmClockMessageDatabase
    public AlarmClockMessageDao messageDao() {
        AlarmClockMessageDao alarmClockMessageDao;
        if (this._alarmClockMessageDao != null) {
            return this._alarmClockMessageDao;
        }
        synchronized (this) {
            try {
                if (this._alarmClockMessageDao == null) {
                    this._alarmClockMessageDao = new AlarmClockMessageDao_Impl(this);
                }
                alarmClockMessageDao = this._alarmClockMessageDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return alarmClockMessageDao;
    }
}
