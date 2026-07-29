package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface oj4 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;

    public static class a extends IOException {
        public final int a;

        public a(Throwable th, int i) {
            super(th);
            this.a = i;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    static void replaceSession(@l1b oj4 oj4Var, @l1b oj4 oj4Var2) {
        if (oj4Var == oj4Var2) {
            return;
        }
        if (oj4Var2 != null) {
            oj4Var2.acquire(null);
        }
        if (oj4Var != null) {
            oj4Var.release(null);
        }
    }

    void acquire(@l1b vj4.a aVar);

    @l1b
    v83 getCryptoConfig();

    @l1b
    a getError();

    @l1b
    byte[] getOfflineLicenseKeySetId();

    UUID getSchemeUuid();

    int getState();

    default boolean playClearSamplesWithoutKeys() {
        return false;
    }

    @l1b
    Map<String, String> queryKeyStatus();

    void release(@l1b vj4.a aVar);

    boolean requiresSecureDecoder(String str);
}
