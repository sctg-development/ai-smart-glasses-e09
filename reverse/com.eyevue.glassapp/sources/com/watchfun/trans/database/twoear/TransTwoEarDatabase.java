package com.watchfun.trans.database.twoear;

import android.content.Context;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;
import defpackage.xlg;
import defpackage.zlg;

/* JADX INFO: loaded from: classes6.dex */
@eh3(entities = {zlg.class}, version = 1)
public abstract class TransTwoEarDatabase extends lsd {
    public static volatile TransTwoEarDatabase a;

    @fpd({fpd.a.LIBRARY})
    public static TransTwoEarDatabase getDatabase(Context context) {
        if (a == null) {
            synchronized (TransTwoEarDatabase.class) {
                try {
                    if (a == null) {
                        a = (TransTwoEarDatabase) ksd.databaseBuilder(context.getApplicationContext(), TransTwoEarDatabase.class, "twoEarTransAi").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public abstract xlg messageDao();
}
