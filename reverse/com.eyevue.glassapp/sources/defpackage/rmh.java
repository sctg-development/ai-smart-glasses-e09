package defpackage;

import android.text.TextUtils;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class rmh {
    public static final String a = "VoiceNoteUploadUtils";

    private rmh() {
    }

    public static String startFileUpload(ri5 ri5Var, File file, String str, Map<String, String> map) {
        if (ri5Var == null || file == null || !file.exists() || !file.isFile() || TextUtils.isEmpty(str)) {
            return null;
        }
        String strAddUploadTask = ri5Var.addUploadTask(new ri5.g(file, str, map, null, false));
        StringBuilder sb = new StringBuilder();
        sb.append("Added upload task : ");
        sb.append(strAddUploadTask);
        return strAddUploadTask;
    }
}
