package com.watchfun.voicenotes.database;

import android.content.Context;
import defpackage.brf;
import defpackage.efa;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;

/* JADX INFO: loaded from: classes6.dex */
@eh3(entities = {VoiceNotesBean.class}, version = 2)
public abstract class VoiceNotesDatabase extends lsd {
    private static volatile VoiceNotesDatabase INSTANCE;
    public static final efa MIGRATION_1_2 = new efa(1, 2) { // from class: com.watchfun.voicenotes.database.VoiceNotesDatabase.1
        @Override // defpackage.efa
        public void migrate(brf brfVar) {
            brfVar.execSQL("ALTER TABLE voicenotes ADD COLUMN id TEXT");
        }
    };

    @fpd({fpd.a.LIBRARY})
    public static VoiceNotesDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (VoiceNotesDatabase.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = (VoiceNotesDatabase) ksd.databaseBuilder(context.getApplicationContext(), VoiceNotesDatabase.class, "voicenotes").addMigrations(MIGRATION_1_2).allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    public abstract VoiceNotesDao messageDao();
}
