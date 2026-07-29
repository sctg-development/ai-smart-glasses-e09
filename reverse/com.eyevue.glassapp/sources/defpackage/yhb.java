package defpackage;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class yhb {
    public static final int a = 1;
    public static final int b = 0;
    public static final int c = 2;
    public static final String d = "base";
    public static final String e = "cn";
    public static final String f = "https://offline.watchfun.cn/resource/base.zip";
    public static final String g = "https://offline.watchfun.cn/resource/language/";

    public static boolean checkCnResource() {
        List<ce4> allDownloadData = cf4.getInstance().getAllDownloadData();
        String cnResourceUrl = getCnResourceUrl();
        boolean z = false;
        for (ce4 ce4Var : allDownloadData) {
            if (TextUtils.equals(ce4Var.getUrl(), cnResourceUrl) && ce4Var.getDownloadStatus() == of4.SUCCESS) {
                z = true;
            }
        }
        return z;
    }

    public static boolean checkOfflineBaseResource() {
        boolean z = false;
        for (ce4 ce4Var : cf4.getInstance().getAllDownloadData()) {
            if (TextUtils.equals(ce4Var.getUrl(), f) && ce4Var.getDownloadStatus() == of4.SUCCESS) {
                z = true;
            }
        }
        return z;
    }

    public static int checkOfflineResource(phb offlineLanguageType) {
        if (offlineLanguageType == null) {
            return 0;
        }
        List<ce4> allDownloadData = cf4.getInstance().getAllDownloadData();
        String str = g + offlineLanguageType.getCode() + bib.h;
        boolean z = false;
        boolean z2 = false;
        for (ce4 ce4Var : allDownloadData) {
            if (TextUtils.equals(ce4Var.getUrl(), str)) {
                if (ce4Var.getDownloadStatus() == of4.SUCCESS) {
                    z2 = true;
                }
            } else if (TextUtils.equals(ce4Var.getUrl(), f) && ce4Var.getDownloadStatus() == of4.SUCCESS) {
                z = true;
            }
        }
        if (z) {
            return (z2 && z) ? 1 : 0;
        }
        return 2;
    }

    public static String getCnResourceUrl() {
        return "https://offline.watchfun.cn/resource/language/cn.zip";
    }
}
