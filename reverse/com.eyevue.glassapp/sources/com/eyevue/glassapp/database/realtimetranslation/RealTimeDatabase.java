package com.eyevue.glassapp.database.realtimetranslation;

import android.content.Context;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;

/* JADX INFO: loaded from: classes4.dex */
@eh3(entities = {RealTimeMessageTb.class}, version = 1)
public abstract class RealTimeDatabase extends lsd {
    private static volatile RealTimeDatabase INSTANCE;

    @fpd({fpd.a.LIBRARY})
    public static RealTimeDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (RealTimeDatabase.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = (RealTimeDatabase) ksd.databaseBuilder(context.getApplicationContext(), RealTimeDatabase.class, "realtimeMessageTb").allowMainThreadQueries().fallbackToDestructiveMigration().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    public abstract RealTimeMessageDao getRealTimeMessageDao();
}
