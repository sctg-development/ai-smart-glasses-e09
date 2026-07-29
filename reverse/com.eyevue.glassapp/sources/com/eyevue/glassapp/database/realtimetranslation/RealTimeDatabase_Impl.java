package com.eyevue.glassapp.database.realtimetranslation;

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
public final class RealTimeDatabase_Impl extends RealTimeDatabase {
    private volatile RealTimeMessageDao _realTimeMessageDao;

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `realtimeMessageTb`");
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
        return new s18(this, new HashMap(0), new HashMap(0), "realtimeMessageTb");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 configuration) {
        return configuration.c.create(crf.b.builder(configuration.a).name(configuration.b).callback(new nsd(configuration, new nsd.b(1) { // from class: com.eyevue.glassapp.database.realtimetranslation.RealTimeDatabase_Impl.1
            @Override // nsd.b
            public void createAllTables(brf _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `realtimeMessageTb` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `result` TEXT, `transResult` TEXT, `type` INTEGER NOT NULL, `multipleOptions` INTEGER NOT NULL, `voicePath` TEXT, `voiceTime` INTEGER NOT NULL, `messageTime` INTEGER NOT NULL, `isPause` INTEGER NOT NULL, `voiceName` TEXT, `isGptOrXF` INTEGER NOT NULL, `isLangCode` TEXT)");
                _db.execSQL(msd.g);
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '156675a2796f140d9214f8b99b4dd463')");
            }

            @Override // nsd.b
            public void dropAllTables(brf _db) {
                _db.execSQL("DROP TABLE IF EXISTS `realtimeMessageTb`");
                if (((lsd) RealTimeDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) RealTimeDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) RealTimeDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // nsd.b
            public void onCreate(brf _db) {
                if (((lsd) RealTimeDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) RealTimeDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) RealTimeDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            @Override // nsd.b
            public void onOpen(brf _db) {
                ((lsd) RealTimeDatabase_Impl.this).mDatabase = _db;
                RealTimeDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (((lsd) RealTimeDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) RealTimeDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) RealTimeDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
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
                HashMap map = new HashMap(12);
                map.put("id", new gwf.a("id", "INTEGER", false, 1, null, 1));
                map.put("result", new gwf.a("result", "TEXT", false, 0, null, 1));
                map.put("transResult", new gwf.a("transResult", "TEXT", false, 0, null, 1));
                map.put("type", new gwf.a("type", "INTEGER", true, 0, null, 1));
                map.put("multipleOptions", new gwf.a("multipleOptions", "INTEGER", true, 0, null, 1));
                map.put("voicePath", new gwf.a("voicePath", "TEXT", false, 0, null, 1));
                map.put("voiceTime", new gwf.a("voiceTime", "INTEGER", true, 0, null, 1));
                map.put("messageTime", new gwf.a("messageTime", "INTEGER", true, 0, null, 1));
                map.put("isPause", new gwf.a("isPause", "INTEGER", true, 0, null, 1));
                map.put("voiceName", new gwf.a("voiceName", "TEXT", false, 0, null, 1));
                map.put("isGptOrXF", new gwf.a("isGptOrXF", "INTEGER", true, 0, null, 1));
                map.put("isLangCode", new gwf.a("isLangCode", "TEXT", false, 0, null, 1));
                gwf gwfVar = new gwf("realtimeMessageTb", map, new HashSet(0), new HashSet(0));
                gwf gwfVar2 = gwf.read(_db, "realtimeMessageTb");
                if (gwfVar.equals(gwfVar2)) {
                    return new nsd.c(true, null);
                }
                return new nsd.c(false, "realtimeMessageTb(com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageTb).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
            }
        }, "156675a2796f140d9214f8b99b4dd463", "34ed8101bd55535abcf9cace3c01716f")).build());
    }

    @Override // defpackage.lsd
    public List<efa> getAutoMigrations(@kya Map<Class<? extends jh0>, jh0> autoMigrationSpecsMap) {
        return Arrays.asList(new efa[0]);
    }

    @Override // com.eyevue.glassapp.database.realtimetranslation.RealTimeDatabase
    public RealTimeMessageDao getRealTimeMessageDao() {
        RealTimeMessageDao realTimeMessageDao;
        if (this._realTimeMessageDao != null) {
            return this._realTimeMessageDao;
        }
        synchronized (this) {
            try {
                if (this._realTimeMessageDao == null) {
                    this._realTimeMessageDao = new RealTimeMessageDao_Impl(this);
                }
                realTimeMessageDao = this._realTimeMessageDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return realTimeMessageDao;
    }

    @Override // defpackage.lsd
    public Set<Class<? extends jh0>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // defpackage.lsd
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(RealTimeMessageDao.class, RealTimeMessageDao_Impl.getRequiredConverters());
        return map;
    }
}
