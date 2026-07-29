package com.watchfun.trans.database.transmachine;

import defpackage.brf;
import defpackage.crf;
import defpackage.efa;
import defpackage.ekg;
import defpackage.fh3;
import defpackage.fkg;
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
public final class TransMachineDatabase_Impl extends TransMachineDatabase {
    public volatile ekg c;

    public class a extends nsd.b {
        public a(int version) {
            super(version);
        }

        @Override // nsd.b
        public void createAllTables(brf _db) {
            _db.execSQL("CREATE TABLE IF NOT EXISTS `transMachineMsg` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `result` TEXT, `transResult` TEXT, `type` INTEGER NOT NULL, `multipleOptions` INTEGER NOT NULL, `voicePath` TEXT, `voiceTime` INTEGER NOT NULL, `messageTime` INTEGER NOT NULL, `isPause` INTEGER NOT NULL, `voiceName` TEXT, `isGptOrXF` INTEGER NOT NULL, `isLangCode` TEXT, `sourceLanguage` TEXT, `transLanguage` TEXT, `isLanguageChange` INTEGER NOT NULL)");
            _db.execSQL("CREATE TABLE IF NOT EXISTS `transMachineRecord` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT, `date` TEXT, `time` INTEGER NOT NULL, `sourcePcmPath` TEXT, `sourceVoicePath` TEXT, `transVoicePath` TEXT, `messageListJson` TEXT, `duration` INTEGER NOT NULL)");
            _db.execSQL(msd.g);
            _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd910e6494fb170581c5661f83921a2f5')");
        }

        @Override // nsd.b
        public void dropAllTables(brf _db) {
            _db.execSQL("DROP TABLE IF EXISTS `transMachineMsg`");
            _db.execSQL("DROP TABLE IF EXISTS `transMachineRecord`");
            if (((lsd) TransMachineDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) TransMachineDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) TransMachineDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                }
            }
        }

        @Override // nsd.b
        public void onCreate(brf _db) {
            if (((lsd) TransMachineDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) TransMachineDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) TransMachineDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                }
            }
        }

        @Override // nsd.b
        public void onOpen(brf _db) {
            ((lsd) TransMachineDatabase_Impl.this).mDatabase = _db;
            TransMachineDatabase_Impl.this.internalInitInvalidationTracker(_db);
            if (((lsd) TransMachineDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) TransMachineDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) TransMachineDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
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
            HashMap map = new HashMap(15);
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
            map.put("sourceLanguage", new gwf.a("sourceLanguage", "TEXT", false, 0, null, 1));
            map.put("transLanguage", new gwf.a("transLanguage", "TEXT", false, 0, null, 1));
            map.put("isLanguageChange", new gwf.a("isLanguageChange", "INTEGER", true, 0, null, 1));
            gwf gwfVar = new gwf("transMachineMsg", map, new HashSet(0), new HashSet(0));
            gwf gwfVar2 = gwf.read(_db, "transMachineMsg");
            if (!gwfVar.equals(gwfVar2)) {
                return new nsd.c(false, "transMachineMsg(com.watchfun.trans.database.transmachine.TransMachineMessage).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
            }
            HashMap map2 = new HashMap(9);
            map2.put("id", new gwf.a("id", "INTEGER", true, 1, null, 1));
            map2.put("name", new gwf.a("name", "TEXT", false, 0, null, 1));
            map2.put("date", new gwf.a("date", "TEXT", false, 0, null, 1));
            map2.put(androidx.appcompat.widget.a.s, new gwf.a(androidx.appcompat.widget.a.s, "INTEGER", true, 0, null, 1));
            map2.put("sourcePcmPath", new gwf.a("sourcePcmPath", "TEXT", false, 0, null, 1));
            map2.put("sourceVoicePath", new gwf.a("sourceVoicePath", "TEXT", false, 0, null, 1));
            map2.put("transVoicePath", new gwf.a("transVoicePath", "TEXT", false, 0, null, 1));
            map2.put("messageListJson", new gwf.a("messageListJson", "TEXT", false, 0, null, 1));
            map2.put("duration", new gwf.a("duration", "INTEGER", true, 0, null, 1));
            gwf gwfVar3 = new gwf("transMachineRecord", map2, new HashSet(0), new HashSet(0));
            gwf gwfVar4 = gwf.read(_db, "transMachineRecord");
            if (gwfVar3.equals(gwfVar4)) {
                return new nsd.c(true, null);
            }
            return new nsd.c(false, "transMachineRecord(com.watchfun.trans.database.transmachine.TransMachineRecord).\n Expected:\n" + gwfVar3 + "\n Found:\n" + gwfVar4);
        }
    }

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `transMachineMsg`");
            writableDatabase.execSQL("DELETE FROM `transMachineRecord`");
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
        return new s18(this, new HashMap(0), new HashMap(0), "transMachineMsg", "transMachineRecord");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 configuration) {
        return configuration.c.create(crf.b.builder(configuration.a).name(configuration.b).callback(new nsd(configuration, new a(1), "d910e6494fb170581c5661f83921a2f5", "9969699a00e1912c2ee47a03805c732a")).build());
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
        map.put(ekg.class, fkg.getRequiredConverters());
        return map;
    }

    @Override // com.watchfun.trans.database.transmachine.TransMachineDatabase
    public ekg messageDao() {
        ekg ekgVar;
        if (this.c != null) {
            return this.c;
        }
        synchronized (this) {
            try {
                if (this.c == null) {
                    this.c = new fkg(this);
                }
                ekgVar = this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ekgVar;
    }
}
