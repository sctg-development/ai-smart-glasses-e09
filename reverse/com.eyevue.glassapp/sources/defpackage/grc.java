package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "PreferenceDataStoreFile")
public final class grc {
    @dza
    public static final File preferencesDataStoreFile(@dza Context context, @dza String str) {
        t08.checkNotNullParameter(context, "<this>");
        t08.checkNotNullParameter(str, "name");
        return wg3.dataStoreFile(context, str + ".preferences_pb");
    }
}
