package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class pl6 {
    private static String a(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return "";
        }
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].isDirectory()) {
                String strA = a(fileArrListFiles[i], str);
                if (!strA.isEmpty()) {
                    return strA;
                }
            } else if (fileArrListFiles[i].getName().equals(str)) {
                return fileArrListFiles[i].getPath();
            }
        }
        return "";
    }

    public static String getFilePath(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        return a(new File(context.getFilesDir().toString() + "/aikit_resources/"), str);
    }
}
