package com.eyevue.glassapp.database.device;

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
import defpackage.u33;
import defpackage.zd3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class DeviceListDatabase_Impl extends DeviceListDatabase {
    private volatile DeviceListDao _deviceListDao;

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `DeviceList`");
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
        return new s18(this, new HashMap(0), new HashMap(0), "DeviceList");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 configuration) {
        return configuration.c.create(crf.b.builder(configuration.a).name(configuration.b).callback(new nsd(configuration, new nsd.b(5) { // from class: com.eyevue.glassapp.database.device.DeviceListDatabase_Impl.1
            @Override // nsd.b
            public void createAllTables(brf _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `DeviceList` (`name` TEXT, `mac` TEXT NOT NULL, `projectFunctionType` TEXT, `projectCompatibleSdk` TEXT, `speechProvider` TEXT, `translationProvider` TEXT, `ttsProvider` TEXT, `realtimeProvider` INTEGER NOT NULL DEFAULT -1, `supportLimitChinaModel` INTEGER NOT NULL DEFAULT 0, `projectInfoJson` TEXT, `updateTime` INTEGER NOT NULL, PRIMARY KEY(`mac`))");
                _db.execSQL(msd.g);
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'bc40958b52a7344851b0364070c6e744')");
            }

            @Override // nsd.b
            public void dropAllTables(brf _db) {
                _db.execSQL("DROP TABLE IF EXISTS `DeviceList`");
                if (((lsd) DeviceListDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) DeviceListDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) DeviceListDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // nsd.b
            public void onCreate(brf _db) {
                if (((lsd) DeviceListDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) DeviceListDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) DeviceListDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            @Override // nsd.b
            public void onOpen(brf _db) {
                ((lsd) DeviceListDatabase_Impl.this).mDatabase = _db;
                DeviceListDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (((lsd) DeviceListDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) DeviceListDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) DeviceListDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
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
                HashMap map = new HashMap(11);
                map.put("name", new gwf.a("name", "TEXT", false, 0, null, 1));
                map.put("mac", new gwf.a("mac", "TEXT", true, 1, null, 1));
                map.put("projectFunctionType", new gwf.a("projectFunctionType", "TEXT", false, 0, null, 1));
                map.put("projectCompatibleSdk", new gwf.a("projectCompatibleSdk", "TEXT", false, 0, null, 1));
                map.put("speechProvider", new gwf.a("speechProvider", "TEXT", false, 0, null, 1));
                map.put("translationProvider", new gwf.a("translationProvider", "TEXT", false, 0, null, 1));
                map.put("ttsProvider", new gwf.a("ttsProvider", "TEXT", false, 0, null, 1));
                map.put("realtimeProvider", new gwf.a("realtimeProvider", "INTEGER", true, 0, "-1", 1));
                map.put("supportLimitChinaModel", new gwf.a("supportLimitChinaModel", "INTEGER", true, 0, u33.l, 1));
                map.put("projectInfoJson", new gwf.a("projectInfoJson", "TEXT", false, 0, null, 1));
                map.put("updateTime", new gwf.a("updateTime", "INTEGER", true, 0, null, 1));
                gwf gwfVar = new gwf("DeviceList", map, new HashSet(0), new HashSet(0));
                gwf gwfVar2 = gwf.read(_db, "DeviceList");
                if (gwfVar.equals(gwfVar2)) {
                    return new nsd.c(true, null);
                }
                return new nsd.c(false, "DeviceList(com.eyevue.glassapp.database.device.DeviceInfoBean).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
            }
        }, "bc40958b52a7344851b0364070c6e744", "fd8bfd64e816fb7b5eae831425710da2")).build());
    }

    @Override // defpackage.lsd
    public List<efa> getAutoMigrations(@kya Map<Class<? extends jh0>, jh0> autoMigrationSpecsMap) {
        return Arrays.asList(new efa[0]);
    }

    @Override // com.eyevue.glassapp.database.device.DeviceListDatabase
    public DeviceListDao getDeviceListDao() {
        DeviceListDao deviceListDao;
        if (this._deviceListDao != null) {
            return this._deviceListDao;
        }
        synchronized (this) {
            try {
                if (this._deviceListDao == null) {
                    this._deviceListDao = new DeviceListDao_Impl(this);
                }
                deviceListDao = this._deviceListDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return deviceListDao;
    }

    @Override // defpackage.lsd
    public Set<Class<? extends jh0>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // defpackage.lsd
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(DeviceListDao.class, DeviceListDao_Impl.getRequiredConverters());
        return map;
    }
}
