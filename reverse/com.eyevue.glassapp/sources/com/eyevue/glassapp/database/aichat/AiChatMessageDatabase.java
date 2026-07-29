package com.eyevue.glassapp.database.aichat;

import android.content.Context;
import defpackage.eh3;
import defpackage.fpd;
import defpackage.ksd;
import defpackage.lsd;

/* JADX INFO: loaded from: classes4.dex */
@eh3(entities = {AiChatMessage.class}, version = 1)
public abstract class AiChatMessageDatabase extends lsd {
    private static volatile AiChatMessageDatabase INSTANCE;

    @fpd({fpd.a.LIBRARY})
    public static AiChatMessageDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (AiChatMessageDatabase.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = (AiChatMessageDatabase) ksd.databaseBuilder(context.getApplicationContext(), AiChatMessageDatabase.class, "AiChat").allowMainThreadQueries().build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    public abstract AiChatMessageDao messageDao();
}
