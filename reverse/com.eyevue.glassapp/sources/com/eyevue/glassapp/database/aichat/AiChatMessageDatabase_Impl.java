package com.eyevue.glassapp.database.aichat;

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
public final class AiChatMessageDatabase_Impl extends AiChatMessageDatabase {
    private volatile AiChatMessageDao _aiChatMessageDao;

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `AiChat`");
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
        return new s18(this, new HashMap(0), new HashMap(0), "AiChat");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 configuration) {
        return configuration.c.create(crf.b.builder(configuration.a).name(configuration.b).callback(new nsd(configuration, new nsd.b(1) { // from class: com.eyevue.glassapp.database.aichat.AiChatMessageDatabase_Impl.1
            @Override // nsd.b
            public void createAllTables(brf _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `AiChat` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `msgId` TEXT, `msgType` INTEGER NOT NULL, `messageTime` INTEGER NOT NULL, `content` TEXT, `voicePath` TEXT, `imagePath` TEXT)");
                _db.execSQL(msd.g);
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '47ad3e8cc849f9b2ceff0566aa684282')");
            }

            @Override // nsd.b
            public void dropAllTables(brf _db) {
                _db.execSQL("DROP TABLE IF EXISTS `AiChat`");
                if (((lsd) AiChatMessageDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) AiChatMessageDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) AiChatMessageDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // nsd.b
            public void onCreate(brf _db) {
                if (((lsd) AiChatMessageDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) AiChatMessageDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) AiChatMessageDatabase_Impl.this).mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            @Override // nsd.b
            public void onOpen(brf _db) {
                ((lsd) AiChatMessageDatabase_Impl.this).mDatabase = _db;
                AiChatMessageDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (((lsd) AiChatMessageDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) AiChatMessageDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) AiChatMessageDatabase_Impl.this).mCallbacks.get(i)).onOpen(_db);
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
                HashMap map = new HashMap(7);
                map.put("id", new gwf.a("id", "INTEGER", true, 1, null, 1));
                map.put("msgId", new gwf.a("msgId", "TEXT", false, 0, null, 1));
                map.put("msgType", new gwf.a("msgType", "INTEGER", true, 0, null, 1));
                map.put("messageTime", new gwf.a("messageTime", "INTEGER", true, 0, null, 1));
                map.put("content", new gwf.a("content", "TEXT", false, 0, null, 1));
                map.put("voicePath", new gwf.a("voicePath", "TEXT", false, 0, null, 1));
                map.put("imagePath", new gwf.a("imagePath", "TEXT", false, 0, null, 1));
                gwf gwfVar = new gwf("AiChat", map, new HashSet(0), new HashSet(0));
                gwf gwfVar2 = gwf.read(_db, "AiChat");
                if (gwfVar.equals(gwfVar2)) {
                    return new nsd.c(true, null);
                }
                return new nsd.c(false, "AiChat(com.eyevue.glassapp.database.aichat.AiChatMessage).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
            }
        }, "47ad3e8cc849f9b2ceff0566aa684282", "f89df65324adcd0ef579ea6e670801bf")).build());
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
        map.put(AiChatMessageDao.class, AiChatMessageDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.eyevue.glassapp.database.aichat.AiChatMessageDatabase
    public AiChatMessageDao messageDao() {
        AiChatMessageDao aiChatMessageDao;
        if (this._aiChatMessageDao != null) {
            return this._aiChatMessageDao;
        }
        synchronized (this) {
            try {
                if (this._aiChatMessageDao == null) {
                    this._aiChatMessageDao = new AiChatMessageDao_Impl(this);
                }
                aiChatMessageDao = this._aiChatMessageDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aiChatMessageDao;
    }
}
