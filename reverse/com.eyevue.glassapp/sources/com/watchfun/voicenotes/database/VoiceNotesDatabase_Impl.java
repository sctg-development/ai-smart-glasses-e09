package com.watchfun.voicenotes.database;

import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.voicenotes.CommonWebViewActivity;
import defpackage.brf;
import defpackage.crf;
import defpackage.dr1;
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

/* JADX INFO: loaded from: classes6.dex */
public final class VoiceNotesDatabase_Impl extends VoiceNotesDatabase {
    private volatile VoiceNotesDao _voiceNotesDao;

    @Override // defpackage.lsd
    public void clearAllTables() {
        super.assertNotMainThread();
        brf writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `voicenotes`");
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
        return new s18(this, new HashMap(0), new HashMap(0), "voicenotes");
    }

    @Override // defpackage.lsd
    public crf createOpenHelper(fh3 fh3Var) {
        return fh3Var.c.create(crf.b.builder(fh3Var.a).name(fh3Var.b).callback(new nsd(fh3Var, new nsd.b(2) { // from class: com.watchfun.voicenotes.database.VoiceNotesDatabase_Impl.1
            @Override // nsd.b
            public void createAllTables(brf brfVar) {
                brfVar.execSQL("CREATE TABLE IF NOT EXISTS `voicenotes` (`mid` INTEGER PRIMARY KEY AUTOINCREMENT, `id` TEXT, `meetingType` INTEGER NOT NULL, `device` INTEGER NOT NULL, `downloadStatus` INTEGER NOT NULL, `downloadPos` INTEGER NOT NULL, `fileCrc` TEXT, `fileSize` INTEGER NOT NULL, `title` TEXT, `content` TEXT, `recordPath` TEXT, `language` TEXT, `meetingStatus` INTEGER NOT NULL, `memberNum` INTEGER NOT NULL, `recordTime` INTEGER NOT NULL, `createTime` TEXT, `endTime` TEXT, `createById` TEXT)");
                brfVar.execSQL(msd.g);
                brfVar.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd26957eabff51c8c099e700ef880cce8')");
            }

            @Override // nsd.b
            public void dropAllTables(brf brfVar) {
                brfVar.execSQL("DROP TABLE IF EXISTS `voicenotes`");
                if (((lsd) VoiceNotesDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) VoiceNotesDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) VoiceNotesDatabase_Impl.this).mCallbacks.get(i)).onDestructiveMigration(brfVar);
                    }
                }
            }

            @Override // nsd.b
            public void onCreate(brf brfVar) {
                if (((lsd) VoiceNotesDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) VoiceNotesDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) VoiceNotesDatabase_Impl.this).mCallbacks.get(i)).onCreate(brfVar);
                    }
                }
            }

            @Override // nsd.b
            public void onOpen(brf brfVar) {
                ((lsd) VoiceNotesDatabase_Impl.this).mDatabase = brfVar;
                VoiceNotesDatabase_Impl.this.internalInitInvalidationTracker(brfVar);
                if (((lsd) VoiceNotesDatabase_Impl.this).mCallbacks != null) {
                    int size = ((lsd) VoiceNotesDatabase_Impl.this).mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((lsd.b) ((lsd) VoiceNotesDatabase_Impl.this).mCallbacks.get(i)).onOpen(brfVar);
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
                HashMap map = new HashMap(18);
                map.put("mid", new gwf.a("mid", "INTEGER", false, 1, null, 1));
                map.put("id", new gwf.a("id", "TEXT", false, 0, null, 1));
                map.put("meetingType", new gwf.a("meetingType", "INTEGER", true, 0, null, 1));
                map.put(dr1.w, new gwf.a(dr1.w, "INTEGER", true, 0, null, 1));
                map.put("downloadStatus", new gwf.a("downloadStatus", "INTEGER", true, 0, null, 1));
                map.put("downloadPos", new gwf.a("downloadPos", "INTEGER", true, 0, null, 1));
                map.put("fileCrc", new gwf.a("fileCrc", "TEXT", false, 0, null, 1));
                map.put("fileSize", new gwf.a("fileSize", "INTEGER", true, 0, null, 1));
                map.put(CommonWebViewActivity.N, new gwf.a(CommonWebViewActivity.N, "TEXT", false, 0, null, 1));
                map.put("content", new gwf.a("content", "TEXT", false, 0, null, 1));
                map.put("recordPath", new gwf.a("recordPath", "TEXT", false, 0, null, 1));
                map.put(BaseCallActivity.s1, new gwf.a(BaseCallActivity.s1, "TEXT", false, 0, null, 1));
                map.put("meetingStatus", new gwf.a("meetingStatus", "INTEGER", true, 0, null, 1));
                map.put("memberNum", new gwf.a("memberNum", "INTEGER", true, 0, null, 1));
                map.put("recordTime", new gwf.a("recordTime", "INTEGER", true, 0, null, 1));
                map.put("createTime", new gwf.a("createTime", "TEXT", false, 0, null, 1));
                map.put("endTime", new gwf.a("endTime", "TEXT", false, 0, null, 1));
                map.put("createById", new gwf.a("createById", "TEXT", false, 0, null, 1));
                gwf gwfVar = new gwf("voicenotes", map, new HashSet(0), new HashSet(0));
                gwf gwfVar2 = gwf.read(brfVar, "voicenotes");
                if (gwfVar.equals(gwfVar2)) {
                    return new nsd.c(true, null);
                }
                return new nsd.c(false, "voicenotes(com.watchfun.voicenotes.database.VoiceNotesBean).\n Expected:\n" + gwfVar + "\n Found:\n" + gwfVar2);
            }
        }, "d26957eabff51c8c099e700ef880cce8", "a966003b914a2d82fe8d4b088aeb6b3c")).build());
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
        map.put(VoiceNotesDao.class, VoiceNotesDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // com.watchfun.voicenotes.database.VoiceNotesDatabase
    public VoiceNotesDao messageDao() {
        VoiceNotesDao voiceNotesDao;
        if (this._voiceNotesDao != null) {
            return this._voiceNotesDao;
        }
        synchronized (this) {
            try {
                if (this._voiceNotesDao == null) {
                    this._voiceNotesDao = new VoiceNotesDao_Impl(this);
                }
                voiceNotesDao = this._voiceNotesDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return voiceNotesDao;
    }
}
