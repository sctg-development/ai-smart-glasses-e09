package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Build;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zj4 {
    public static final int a = 5;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;

    @smd(23)
    public static final class a {
        private a() {
        }

        public static boolean isMediaDrmResetException(@l1b Throwable th) {
            return th instanceof MediaDrmResetException;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    private zj4() {
    }

    public static byte[] executePost(hg3 hg3Var, String str, @l1b byte[] bArr, Map<String, String> map) throws w0a {
        bhf bhfVar = new bhf(hg3Var);
        qg3 qg3VarBuild = new qg3.b().setUri(str).setHttpRequestHeaders(map).setHttpMethod(2).setHttpBody(bArr).setFlags(1).build();
        int i = 0;
        qg3 qg3VarBuild2 = qg3VarBuild;
        while (true) {
            try {
                og3 og3Var = new og3(bhfVar, qg3VarBuild2);
                try {
                    try {
                        byte[] byteArray = si1.toByteArray(og3Var);
                        x8h.closeQuietly(og3Var);
                        return byteArray;
                    } catch (ka7.f e) {
                        String redirectUrl = getRedirectUrl(e, i);
                        if (redirectUrl == null) {
                            throw e;
                        }
                        i++;
                        qg3VarBuild2 = qg3VarBuild2.buildUpon().setUri(redirectUrl).build();
                        x8h.closeQuietly(og3Var);
                    }
                } catch (Throwable th) {
                    x8h.closeQuietly(og3Var);
                    throw th;
                }
            } catch (Exception e2) {
                throw new w0a(qg3VarBuild, bhfVar.getLastOpenedUri(), bhfVar.getResponseHeaders(), bhfVar.getBytesRead(), e2);
            }
        }
    }

    public static int getErrorCodeForMediaDrmException(Throwable th, int i) {
        if (th instanceof MediaDrm.MediaDrmStateException) {
            return x8h.getErrorCodeForMediaDrmErrorCode(x8h.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
        if (a.isMediaDrmResetException(th)) {
            return hhc.O1;
        }
        if ((th instanceof NotProvisionedException) || isFailureToConstructNotProvisionedException(th)) {
            return hhc.K1;
        }
        if (th instanceof DeniedByServerException) {
            return hhc.P1;
        }
        if (th instanceof i4h) {
            return hhc.J1;
        }
        if (th instanceof ep3.e) {
            return hhc.L1;
        }
        if (th instanceof xf8) {
            return hhc.Q1;
        }
        if (i == 1) {
            return hhc.O1;
        }
        if (i == 2) {
            return hhc.M1;
        }
        if (i == 3) {
            return hhc.K1;
        }
        throw new IllegalArgumentException();
    }

    @l1b
    private static String getRedirectUrl(ka7.f fVar, int i) {
        Map<String, List<String>> map;
        List<String> list;
        int i2 = fVar.C;
        if ((i2 != 307 && i2 != 308) || i >= 5 || (map = fVar.H) == null || (list = map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static boolean isFailureToConstructNotProvisionedException(@l1b Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    public static boolean isFailureToConstructResourceBusyException(@l1b Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
