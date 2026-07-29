package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "DataStoreFile")
public final class wg3 {
    @dza
    public static final File dataStoreFile(@dza Context context, @dza String str) {
        t08.checkNotNullParameter(context, "<this>");
        t08.checkNotNullParameter(str, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/" + str);
    }
}
