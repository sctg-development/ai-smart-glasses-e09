package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
public class hhc extends Exception {
    public static final int A1 = 4003;
    public static final int B1 = 4004;
    public static final int C = -100;
    public static final int C1 = 4005;
    public static final int D1 = 4006;
    public static final int E1 = 5001;
    public static final int F = -102;
    public static final int F1 = 5002;
    public static final int G1 = 5003;
    public static final int H = -103;
    public static final int H1 = 5004;
    public static final int I1 = 6000;
    public static final int J1 = 6001;
    public static final int K1 = 6002;
    public static final int L = -104;
    public static final int L1 = 6003;
    public static final int M = -105;
    public static final int M1 = 6004;
    public static final int N = -106;
    public static final int N1 = 6005;
    public static final int O1 = 6006;
    public static final int P1 = 6007;
    public static final int Q = -107;
    public static final int Q1 = 6008;

    @f4h
    public static final int R1 = 7000;

    @f4h
    public static final int S1 = 7001;
    public static final int T1 = 1000000;
    public static final int X = -108;
    public static final int Y = -109;
    public static final int Z = -110;

    @f4h
    public static final int a2 = 1000;
    public static final int d = -2;
    public static final int e = -3;
    public static final int f = -4;
    public static final int g1 = 1000;
    public static final int h1 = 1001;
    public static final int i1 = 1002;
    public static final int j1 = 1003;
    public static final int k1 = 1004;
    public static final int l1 = 2000;
    public static final int m = -6;
    public static final int m1 = 2001;
    public static final int n1 = 2002;
    public static final int o1 = 2003;
    public static final int p1 = 2004;
    public static final int q1 = 2005;
    public static final int r1 = 2006;
    public static final int s1 = 2007;
    public static final int t1 = 2008;
    public static final int u1 = 3001;
    public static final int v1 = 3002;
    public static final int w1 = 3003;
    public static final int x1 = 3004;
    public static final int y1 = 4001;
    public static final int z1 = 4002;
    public final int a;
    public final long b;

    @f4h
    public final Bundle c;
    public static final String U1 = x8h.intToStringMaxRadix(0);
    public static final String V1 = x8h.intToStringMaxRadix(1);
    public static final String W1 = x8h.intToStringMaxRadix(2);
    public static final String X1 = x8h.intToStringMaxRadix(3);
    public static final String Y1 = x8h.intToStringMaxRadix(4);
    public static final String Z1 = x8h.intToStringMaxRadix(5);

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @f4h
    public hhc(@l1b String str, @l1b Throwable th, int i) {
        this(str, th, i, Bundle.EMPTY, v22.a.elapsedRealtime());
    }

    @f4h
    public static boolean areErrorInfosEqual(@l1b hhc hhcVar, @l1b hhc hhcVar2) {
        if (hhcVar != null) {
            return hhcVar.errorInfoEquals(hhcVar2);
        }
        return hhcVar2 == null;
    }

    private static RemoteException createRemoteException(@l1b String str) {
        return new RemoteException(str);
    }

    private static Throwable createThrowable(Class<?> cls, @l1b String str) throws Exception {
        return (Throwable) cls.getConstructor(String.class).newInstance(str);
    }

    @f4h
    public static hhc fromBundle(Bundle bundle) {
        return new hhc(bundle);
    }

    @l1b
    private static Throwable getCauseFromBundle(Bundle bundle) {
        String string = bundle.getString(X1);
        String string2 = bundle.getString(Y1);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName(string, true, hhc.class.getClassLoader());
            Throwable thCreateThrowable = Throwable.class.isAssignableFrom(cls) ? createThrowable(cls, string2) : null;
            if (thCreateThrowable != null) {
                return thCreateThrowable;
            }
        } catch (Throwable unused) {
        }
        return createRemoteException(string2);
    }

    public static String getErrorCodeName(int i) {
        if (i == -100) {
            return "ERROR_CODE_DISCONNECTED";
        }
        if (i == -6) {
            return "ERROR_CODE_NOT_SUPPORTED";
        }
        if (i == -4) {
            return "ERROR_CODE_PERMISSION_DENIED";
        }
        if (i == -3) {
            return "ERROR_CODE_BAD_VALUE";
        }
        if (i == -2) {
            return "ERROR_CODE_INVALID_STATE";
        }
        if (i == 7000) {
            return "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
        }
        if (i == 7001) {
            return "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
        }
        switch (i) {
            case -110:
                return "ERROR_CODE_CONTENT_ALREADY_PLAYING";
            case Y /* -109 */:
                return "ERROR_CODE_END_OF_PLAYLIST";
            case X /* -108 */:
                return "ERROR_CODE_SETUP_REQUIRED";
            case Q /* -107 */:
                return "ERROR_CODE_SKIP_LIMIT_REACHED";
            case N /* -106 */:
                return "ERROR_CODE_NOT_AVAILABLE_IN_REGION";
            case M /* -105 */:
                return "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED";
            case L /* -104 */:
                return "ERROR_CODE_CONCURRENT_STREAM_LIMIT";
            case H /* -103 */:
                return "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED";
            case F /* -102 */:
                return "ERROR_CODE_AUTHENTICATION_EXPIRED";
            default:
                switch (i) {
                    case 1000:
                        return "ERROR_CODE_UNSPECIFIED";
                    case 1001:
                        return "ERROR_CODE_REMOTE_ERROR";
                    case 1002:
                        return "ERROR_CODE_BEHIND_LIVE_WINDOW";
                    case 1003:
                        return "ERROR_CODE_TIMEOUT";
                    case 1004:
                        return "ERROR_CODE_FAILED_RUNTIME_CHECK";
                    default:
                        switch (i) {
                            case 2000:
                                return "ERROR_CODE_IO_UNSPECIFIED";
                            case 2001:
                                return "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                            case n1 /* 2002 */:
                                return "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                            case o1 /* 2003 */:
                                return "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                            case p1 /* 2004 */:
                                return "ERROR_CODE_IO_BAD_HTTP_STATUS";
                            case q1 /* 2005 */:
                                return "ERROR_CODE_IO_FILE_NOT_FOUND";
                            case r1 /* 2006 */:
                                return "ERROR_CODE_IO_NO_PERMISSION";
                            case s1 /* 2007 */:
                                return "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                            case 2008:
                                return "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                            default:
                                switch (i) {
                                    case 3001:
                                        return "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                                    case 3002:
                                        return "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                                    case 3003:
                                        return "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                                    case 3004:
                                        return "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                                    default:
                                        switch (i) {
                                            case y1 /* 4001 */:
                                                return "ERROR_CODE_DECODER_INIT_FAILED";
                                            case z1 /* 4002 */:
                                                return "ERROR_CODE_DECODER_QUERY_FAILED";
                                            case A1 /* 4003 */:
                                                return "ERROR_CODE_DECODING_FAILED";
                                            case B1 /* 4004 */:
                                                return "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                            case C1 /* 4005 */:
                                                return "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                            case D1 /* 4006 */:
                                                return "ERROR_CODE_DECODING_RESOURCES_RECLAIMED";
                                            default:
                                                switch (i) {
                                                    case E1 /* 5001 */:
                                                        return "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                                    case F1 /* 5002 */:
                                                        return "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                                    case G1 /* 5003 */:
                                                        return "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
                                                    case H1 /* 5004 */:
                                                        return "ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED";
                                                    default:
                                                        switch (i) {
                                                            case 6000:
                                                                return "ERROR_CODE_DRM_UNSPECIFIED";
                                                            case J1 /* 6001 */:
                                                                return "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                                            case K1 /* 6002 */:
                                                                return "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                                            case L1 /* 6003 */:
                                                                return "ERROR_CODE_DRM_CONTENT_ERROR";
                                                            case M1 /* 6004 */:
                                                                return "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                                            case N1 /* 6005 */:
                                                                return "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                                            case O1 /* 6006 */:
                                                                return "ERROR_CODE_DRM_SYSTEM_ERROR";
                                                            case P1 /* 6007 */:
                                                                return "ERROR_CODE_DRM_DEVICE_REVOKED";
                                                            case Q1 /* 6008 */:
                                                                return "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                                            default:
                                                                return i >= 1000000 ? "custom error code" : "invalid error code";
                                                        }
                                                }
                                        }
                                }
                        }
                }
        }
    }

    private static Bundle getExtrasFromBundle(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(Z1);
        return bundle2 != null ? bundle2 : Bundle.EMPTY;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (r3 == null) goto L22;
     */
    @defpackage.em1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean errorInfoEquals(@defpackage.l1b defpackage.hhc r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L4
            return r0
        L4:
            r1 = 0
            if (r7 == 0) goto L60
            java.lang.Class r2 = r6.getClass()
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L12
            goto L60
        L12:
            java.lang.Throwable r2 = r6.getCause()
            java.lang.Throwable r3 = r7.getCause()
            if (r2 == 0) goto L3c
            if (r3 == 0) goto L3c
            java.lang.String r4 = r2.getMessage()
            java.lang.String r5 = r3.getMessage()
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 != 0) goto L2d
            return r1
        L2d:
            java.lang.Class r2 = r2.getClass()
            java.lang.Class r3 = r3.getClass()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L41
            return r1
        L3c:
            if (r2 != 0) goto L60
            if (r3 == 0) goto L41
            goto L60
        L41:
            int r2 = r6.a
            int r3 = r7.a
            if (r2 != r3) goto L5e
            java.lang.String r2 = r6.getMessage()
            java.lang.String r3 = r7.getMessage()
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L5e
            long r2 = r6.b
            long r4 = r7.b
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 != 0) goto L5e
            goto L5f
        L5e:
            r0 = r1
        L5f:
            return r0
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hhc.errorInfoEquals(hhc):boolean");
    }

    @em1
    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(U1, this.a);
        bundle.putLong(V1, this.b);
        bundle.putString(W1, getMessage());
        bundle.putBundle(Z1, this.c);
        Throwable cause = getCause();
        if (cause != null) {
            bundle.putString(X1, cause.getClass().getName());
            bundle.putString(Y1, cause.getMessage());
        }
        return bundle;
    }

    @f4h
    public hhc(@l1b String str, @l1b Throwable th, int i, Bundle bundle) {
        this(str, th, i, bundle, v22.a.elapsedRealtime());
    }

    @f4h
    public hhc(Bundle bundle) {
        this(bundle.getString(W1), getCauseFromBundle(bundle), bundle.getInt(U1, 1000), getExtrasFromBundle(bundle), bundle.getLong(V1, SystemClock.elapsedRealtime()));
    }

    @f4h
    public hhc(@l1b String str, @l1b Throwable th, int i, Bundle bundle, long j) {
        super(str, th);
        this.a = i;
        this.c = bundle;
        this.b = j;
    }

    public final String getErrorCodeName() {
        return getErrorCodeName(this.a);
    }
}
