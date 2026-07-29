package com.watchfun.trans.database.transear;

import android.content.Context;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.ljg;
import defpackage.lsd;
import defpackage.mjg;

/* JADX INFO: loaded from: classes6.dex */
@eh3(entities = {ljg.class}, version = 1)
public abstract class TransHeadSetMessageDatabase extends lsd {
    public static volatile TransHeadSetMessageDatabase a;

    @fpd({fpd.a.LIBRARY})
    public static TransHeadSetMessageDatabase getDatabase(Context context) {
        if (a == null) {
            synchronized (TransHeadSetMessageDatabase.class) {
                try {
                    if (a == null) {
                        a = (TransHeadSetMessageDatabase) ksd.databaseBuilder(context.getApplicationContext(), TransHeadSetMessageDatabase.class, "transHeadSetAi").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public abstract mjg messageDao();
}
