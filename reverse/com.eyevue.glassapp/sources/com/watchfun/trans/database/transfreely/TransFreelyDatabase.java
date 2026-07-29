package com.watchfun.trans.database.transfreely;

import android.content.Context;
import defpackage.djg;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.jjg;
import defpackage.ksd;
import defpackage.lsd;

/* JADX INFO: loaded from: classes6.dex */
@eh3(entities = {jjg.class}, version = 1)
public abstract class TransFreelyDatabase extends lsd {
    public static volatile TransFreelyDatabase a;

    @fpd({fpd.a.LIBRARY})
    public static TransFreelyDatabase getDatabase(Context context) {
        if (a == null) {
            synchronized (TransFreelyDatabase.class) {
                try {
                    if (a == null) {
                        a = (TransFreelyDatabase) ksd.databaseBuilder(context.getApplicationContext(), TransFreelyDatabase.class, "transFreelyNew").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public abstract djg messageDao();
}
