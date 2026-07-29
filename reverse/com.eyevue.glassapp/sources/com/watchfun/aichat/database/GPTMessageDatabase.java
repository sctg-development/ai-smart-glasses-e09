package com.watchfun.aichat.database;

import android.content.Context;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;
import defpackage.sp6;
import defpackage.up6;

/* JADX INFO: loaded from: classes5.dex */
@eh3(entities = {sp6.class}, version = 1)
public abstract class GPTMessageDatabase extends lsd {
    public static volatile GPTMessageDatabase a;

    @fpd({fpd.a.LIBRARY})
    public static GPTMessageDatabase getDatabase(Context context) {
        if (a == null) {
            synchronized (GPTMessageDatabase.class) {
                try {
                    if (a == null) {
                        a = (GPTMessageDatabase) ksd.databaseBuilder(context.getApplicationContext(), GPTMessageDatabase.class, "gptAiChat").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public abstract up6 messageDao();
}
