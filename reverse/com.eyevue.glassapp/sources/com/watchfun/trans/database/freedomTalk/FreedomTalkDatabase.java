package com.watchfun.trans.database.freedomTalk;

import android.content.Context;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;
import defpackage.rk6;
import defpackage.tk6;

/* JADX INFO: loaded from: classes6.dex */
@eh3(entities = {tk6.class}, version = 1)
public abstract class FreedomTalkDatabase extends lsd {
    public static volatile FreedomTalkDatabase a;

    @fpd({fpd.a.LIBRARY})
    public static FreedomTalkDatabase getDatabase(Context context) {
        if (a == null) {
            synchronized (FreedomTalkDatabase.class) {
                try {
                    if (a == null) {
                        a = (FreedomTalkDatabase) ksd.databaseBuilder(context.getApplicationContext(), FreedomTalkDatabase.class, "freedomTalkAi").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public abstract rk6 messageDao();
}
