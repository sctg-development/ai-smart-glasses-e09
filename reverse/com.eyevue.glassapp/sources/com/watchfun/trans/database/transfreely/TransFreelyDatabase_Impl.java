package com.watchfun.trans.database.transfreely;

import defpackage.brf;
import defpackage.crf;
import defpackage.djg;
import defpackage.efa;
import defpackage.ejg;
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

/* JADX INFO: loaded from: classes6.dex */
public final class TransFreelyDatabase_Impl extends TransFreelyDatabase {
    public volatile djg b;

    public class a extends nsd.b {
        public a(int version) {
            super(version);
        }

        @Override // nsd.b
        public void createAllTables(brf _db) {
            _db.execSQL("CREATE TABLE IF NOT EXISTS `transFreelyNew` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `result` TEXT, `transResult` TEXT, `type` INTEGER NOT NULL, `multipleOptions` INTEGER NOT NULL, `voicePath` TEXT, `voiceTime` INTEGER NOT NULL, `messageTime` INTEGER NOT NULL, `isPause` INTEGER NOT NULL, `voiceName` TEXT, `isGptOrXF` INTEGER NOT NULL, `isLangCode` TEXT)");
            _db.execSQL(msd.g);
            _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4d7fb37d5b8725f26301f3b7dabde398')");
        }

        @Override // nsd.b
        public void dropAllTables(brf _db) {
            _db.execSQL("DROP TABLE IF EXISTS `transFreelyNew`");
            if (((lsd) TransFreelyDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) TransFreelyDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) TransFreelyDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                }
            }
        }

        @Override // nsd.b
        public void onCreate(brf _db) {
            if (((lsd) TransFreelyDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) TransFreelyDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) TransFreelyDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                }
            }
        }

        @Override // nsd.b
        public void onOpen(brf _db) {
            ((lsd) TransFreelyDatabase_Impl.this).mDatabase = _db;
            TransFreelyDatabase_Impl.this.internalInitInvalidationTracker(_db);
            if (((lsd) TransFreelyDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) TransFreelyDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) TransFreelyDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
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
            map.put("id", new gwf.a("id", "INTEGER", true, 1, null, 1));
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
            gwf gwfVar = new gwf("transFreelyNew", map, new HashSet(0), new HashSet(0));
            gwf gwfVar2 = gwf.read(_db, "transFreelyNew");
            if (gwfVar.equals(gwfVar2)) {
                return new nsd.c(true, null);
            }
            return new nsd.c(false, "transFreelyNew(com.watchfun.trans.database.transfreely.TransFreelyMessage).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
        }
    }

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `transFreelyNew`");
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
        return new s18(this, new HashMap(0), new HashMap(0), "transFreelyNew");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 configuration) {
        return configuration.c.create(crf.b.builder(configuration.a).name(configuration.b).callback(new nsd(configuration, new a(1), "4d7fb37d5b8725f26301f3b7dabde398", "d86c60338dd8f66158bc959da3fd8bed")).build());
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
        map.put(djg.class, ejg.getRequiredConverters());
        return map;
    }

    @Override // com.watchfun.trans.database.transfreely.TransFreelyDatabase
    public djg messageDao() {
        djg djgVar;
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.b = new ejg(this);
                }
                djgVar = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return djgVar;
    }
}
