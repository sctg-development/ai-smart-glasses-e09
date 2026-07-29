package defpackage;

import com.watchfun.callvideo.base.BaseCallActivity;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import okhttp3.Request;

/* JADX INFO: loaded from: classes5.dex */
public class e67 {
    public static final String a = "HeadersUtils";
    public static fd7 b;

    public static void buildWebsocketHeader(Request.Builder builder) {
        fd7 fd7Var = b;
        if (fd7Var == null) {
            r59.w(a, "IHeaderProvider not initialized, skip common headers");
            return;
        }
        builder.addHeader("phoneBrand", fd7Var.getPhoneBrand());
        builder.addHeader("phoneModel", b.getPhoneModel());
        builder.addHeader("appVersion", b.getAppVersion());
        builder.addHeader("osVersion", b.getOsVersion());
        builder.addHeader("osType", b.getOsType());
        builder.addHeader(wgf.f, b.getProject());
        builder.addHeader("mac", b.getMacAddress());
        builder.addHeader("deviceName", getValueEncoded(b.getDeviceName()));
        builder.addHeader("uid", b.getUid());
        builder.addHeader("appType", b.getAppType());
        builder.addHeader("customerId", b.getCustomerId());
        builder.addHeader(if7.h, b.getToken());
        builder.addHeader("userId", b.getUserId());
        builder.addHeader(BaseCallActivity.s1, b.getLanguage());
        builder.addHeader("latitude", b.getLatitude());
        builder.addHeader("longitude", b.getLongitude());
        builder.addHeader("isInChina", b.getIsInChina());
    }

    public static String getValueEncoded(String str) {
        if (str == null) {
            return "null";
        }
        String strReplace = str.replace("\n", "");
        int length = strReplace.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strReplace.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                try {
                    return URLEncoder.encode(strReplace, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return strReplace;
    }

    public static void init(fd7 fd7Var) {
        b = fd7Var;
    }
}
