package com.watchfun.aichat.database;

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
import defpackage.up6;
import defpackage.vp6;
import defpackage.zd3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class GPTMessageDatabase_Impl extends GPTMessageDatabase {
    public volatile up6 b;

    public class a extends nsd.b {
        public a(int i) {
            super(i);
        }

        @Override // nsd.b
        public void createAllTables(brf brfVar) {
            brfVar.execSQL("CREATE TABLE IF NOT EXISTS `gptAiChat` (`id` INTEGER NOT NULL, `defaultCharacters` TEXT, `reasoningResult` TEXT, `result` TEXT, `type` INTEGER NOT NULL, `multipleOptions` INTEGER NOT NULL, `voicePath` TEXT, `msgId` TEXT NOT NULL, `voiceTime` INTEGER NOT NULL, `messageTime` INTEGER NOT NULL, `isPause` INTEGER NOT NULL, PRIMARY KEY(`id`, `msgId`))");
            brfVar.execSQL(msd.g);
            brfVar.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '217cfabaa270a3429bc4ebb61568052a')");
        }

        @Override // nsd.b
        public void dropAllTables(brf brfVar) {
            brfVar.execSQL("DROP TABLE IF EXISTS `gptAiChat`");
            if (((lsd) GPTMessageDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) GPTMessageDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) GPTMessageDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(brfVar);
                }
            }
        }

        @Override // nsd.b
        public void onCreate(brf brfVar) {
            if (((lsd) GPTMessageDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) GPTMessageDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) GPTMessageDatabase_Impl.this).mCallbacks.get(i)).onCreate(brfVar);
                }
            }
        }

        @Override // nsd.b
        public void onOpen(brf brfVar) {
            ((lsd) GPTMessageDatabase_Impl.this).mDatabase = brfVar;
            GPTMessageDatabase_Impl.this.internalInitInvalidationTracker(brfVar);
            if (((lsd) GPTMessageDatabase_Impl.this).mCallbacks != null) {
                int size = ((lsd) GPTMessageDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((lsd.b) ((lsd) GPTMessageDatabase_Impl.this).mCallbacks.get(i)).onOpen(brfVar);
                }
            }
        }

        @Override // nsd.b
        public void onPostMigrate(brf brfVar) {
        }

        @Override // nsd.b
        public void onPreMigrate(brf brfVar) {
            zd3.dropFtsSyncTriggers(brfVar);
        }

        @Override // nsd.b
        public nsd.c onValidateSchema(brf brfVar) {
            HashMap map = new HashMap(11);
            map.put("id", new gwf.a("id", "INTEGER", true, 1, null, 1));
            map.put("defaultCharacters", new gwf.a("defaultCharacters", "TEXT", false, 0, null, 1));
            map.put("reasoningResult", new gwf.a("reasoningResult", "TEXT", false, 0, null, 1));
            map.put("result", new gwf.a("result", "TEXT", false, 0, null, 1));
            map.put("type", new gwf.a("type", "INTEGER", true, 0, null, 1));
            map.put("multipleOptions", new gwf.a("multipleOptions", "INTEGER", true, 0, null, 1));
            map.put("voicePath", new gwf.a("voicePath", "TEXT", false, 0, null, 1));
            map.put("msgId", new gwf.a("msgId", "TEXT", true, 2, null, 1));
            map.put("voiceTime", new gwf.a("voiceTime", "INTEGER", true, 0, null, 1));
            map.put("messageTime", new gwf.a("messageTime", "INTEGER", true, 0, null, 1));
            map.put("isPause", new gwf.a("isPause", "INTEGER", true, 0, null, 1));
            gwf gwfVar = new gwf("gptAiChat", map, new HashSet(0), new HashSet(0));
            gwf gwfVar2 = gwf.read(brfVar, "gptAiChat");
            if (gwfVar.equals(gwfVar2)) {
                return new nsd.c(true, null);
            }
            return new nsd.c(false, "gptAiChat(com.watchfun.aichat.database.GPTAiMessage).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
        }
    }

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `gptAiChat`");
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
        return new s18(this, new HashMap(0), new HashMap(0), "gptAiChat");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 fh3Var) {
        return fh3Var.c.create(crf.b.builder(fh3Var.a).name(fh3Var.b).callback(new nsd(fh3Var, new a(1), "217cfabaa270a3429bc4ebb61568052a", "a37789a390d2d0c37567d13296c0814c")).build());
    }

    @Override // defpackage.lsd
    public List<efa> getAutoMigrations(@kya Map<Class<? extends jh0>, jh0> map) {
        return Arrays.asList(new efa[0]);
    }

    @Override // defpackage.lsd
    public Set<Class<? extends jh0>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // defpackage.lsd
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(up6.class, vp6.getRequiredConverters());
        return map;
    }

    @Override // com.watchfun.aichat.database.GPTMessageDatabase
    public up6 messageDao() {
        up6 up6Var;
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b == null) {
                    this.b = new vp6(this);
                }
                up6Var = this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return up6Var;
    }
}
