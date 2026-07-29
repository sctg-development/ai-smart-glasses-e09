package com.watchfun.trans.database.transmachinepublic;

import android.content.Context;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;
import defpackage.pkg;
import defpackage.rkg;

/* JADX INFO: loaded from: classes6.dex */
@eh3(entities = {rkg.class}, version = 1)
public abstract class TransMachinePublicDatabase extends lsd {
    public static volatile TransMachinePublicDatabase a;

    @fpd({fpd.a.LIBRARY})
    public static TransMachinePublicDatabase getDatabase(Context context) {
        if (a == null) {
            synchronized (TransMachinePublicDatabase.class) {
                try {
                    if (a == null) {
                        a = (TransMachinePublicDatabase) ksd.databaseBuilder(context.getApplicationContext(), TransMachinePublicDatabase.class, "transMachineAiPublic").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public abstract pkg messageDao();
}
