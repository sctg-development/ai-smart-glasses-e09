package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes7.dex */
public final class oz4 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String constructMessage(File file, File file2, String str) {
        StringBuilder sb = new StringBuilder(file.toString());
        if (file2 != null) {
            sb.append(" -> " + file2);
        }
        if (str != null) {
            sb.append(": " + str);
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
