package defpackage;

import com.blankj.utilcode.util.f;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class sc4 {
    public static final String a = "DomainAwareErrorHandler";
    public static final Set<Integer> b = new HashSet(Arrays.asList(Integer.valueOf(yy4.d), 429, 500, 502, 503, 504));
    public static final Set<Integer> c = new HashSet(Arrays.asList(1002, 1005, 1006));
    public static final Set<Integer> d = new HashSet(Arrays.asList(1000, 1001, 1003, 1007));

    private static int extractAppErrorCode(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has(ax4.e)) {
                return jSONObject.getInt(ax4.e);
            }
            return -1;
        } catch (JSONException unused) {
            f.d(a, "Failed to parse app error code from response");
            return -1;
        } catch (Exception e) {
            f.e(a, "Unexpected error while extracting app error code", e);
            return -1;
        }
    }

    private static String extractErrorMessage(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return jSONObject.has(ax4.h) ? jSONObject.getString(ax4.h) : "";
        } catch (JSONException unused) {
            f.d(a, "Failed to parse error message from response");
            return "";
        }
    }

    public static Set<Integer> getCautionAppCodes() {
        return new HashSet(d);
    }

    public static Set<Integer> getSwitchDomainAppCodes() {
        return new HashSet(c);
    }

    public static Set<Integer> getSwitchDomainHttpCodes() {
        return new HashSet(b);
    }

    private static boolean isNetworkRelatedError(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains("network") || lowerCase.contains(p02.g.b) || lowerCase.contains("connection") || lowerCase.contains("ssl") || lowerCase.contains("certificate");
    }

    public static boolean shouldSwitchDomain(int i, String str, boolean z) {
        return z ? shouldSwitchDomainByHttpCode(i) : shouldSwitchDomainByAppError(i, str);
    }

    public static boolean shouldSwitchDomainByAppError(int i, String str) {
        if (c.contains(Integer.valueOf(i))) {
            f.w(a, "Network-related app error " + i + ", should switch domain");
            return true;
        }
        if (!d.contains(Integer.valueOf(i))) {
            return isNetworkRelatedError(str);
        }
        f.w(a, "Business logic error " + i + ", no domain switch needed");
        return false;
    }

    public static boolean shouldSwitchDomainByHttpCode(int i) {
        return b.contains(Integer.valueOf(i));
    }

    public static boolean shouldSwitchDomainByResponse(String str) {
        int iExtractAppErrorCode = extractAppErrorCode(str);
        if (iExtractAppErrorCode != -1) {
            return shouldSwitchDomainByAppError(iExtractAppErrorCode, extractErrorMessage(str));
        }
        return false;
    }
}
