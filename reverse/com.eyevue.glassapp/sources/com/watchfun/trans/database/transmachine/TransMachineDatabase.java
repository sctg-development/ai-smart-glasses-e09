package com.watchfun.trans.database.transmachine;

import android.content.Context;
import defpackage.eh3;
import defpackage.ekg;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;
import defpackage.nkg;
import defpackage.tkg;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes6.dex */
@eh3(entities = {nkg.class, tkg.class}, version = 1)
public abstract class TransMachineDatabase extends lsd {
    public static volatile TransMachineDatabase a;
    public static final ExecutorService b = Executors.newFixedThreadPool(4);

    @fpd({fpd.a.LIBRARY})
    public static TransMachineDatabase getDatabase(Context context) {
        if (a == null) {
            synchronized (TransMachineDatabase.class) {
                try {
                    if (a == null) {
                        a = (TransMachineDatabase) ksd.databaseBuilder(context.getApplicationContext(), TransMachineDatabase.class, "transMachineMsg").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static ExecutorService getDatabaseWriteExecutor() {
        return b;
    }

    public abstract ekg messageDao();
}
