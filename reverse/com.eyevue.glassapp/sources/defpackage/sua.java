package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class sua {
    public static String getCurrentDomainInfo() {
        wc4 wc4Var = wc4.getInstance();
        return "Current: " + wc4Var.getCurrentHost() + ", Switched: " + wc4Var.isDomainSwitched();
    }

    public static void logFailure(String str, Exception exc) {
        logFailure(null, str, exc);
    }

    public static void logNetworkEvent(String str, int i, String str2) {
        logNetworkEvent(null, str, i, str2);
    }

    public static void logSuccess(String str, Object obj) {
        if (!(obj instanceof jp0)) {
            logNetworkEvent(str, 200, "Success");
        } else {
            jp0 jp0Var = (jp0) obj;
            logNetworkEvent(str, jp0Var.getCode(), jp0Var.getMsg());
        }
    }

    public static void logFailure(String str, String str2, Exception exc) {
        int code;
        String message;
        String message2 = exc.getMessage();
        if (exc instanceof yy4.a) {
            yy4.a aVar = (yy4.a) exc;
            code = aVar.getCode();
            message = aVar.getMessage();
        } else {
            code = -1;
            message = message2;
        }
        logNetworkEvent(str, str2, code, message);
    }

    public static void logNetworkEvent(String str, String str2, int i, String str3) {
        String currentHost;
        String domainStatus;
        wc4 wc4Var = wc4.getInstance();
        String strResolveOriginalHost = wc4Var.resolveOriginalHost(str);
        if (strResolveOriginalHost == null || strResolveOriginalHost.length() == 0) {
            currentHost = wc4Var.getCurrentHost();
            domainStatus = wc4Var.getDomainStatus();
        } else {
            currentHost = wc4Var.getCurrentHost(strResolveOriginalHost);
            domainStatus = wc4Var.getDomainStatus(strResolveOriginalHost);
        }
        String str4 = " reqHost = " + currentHost + " reqUrl = " + str2 + " reqProtol = https  resCode = " + i + " resultCode = " + i + " resMsg = " + str3;
        r59.dOnlyEvent(str4);
        r59.d("NetworkLogUtils", str4);
        r59.d("NetworkLogUtils", "domainStatus =" + domainStatus);
    }
}
