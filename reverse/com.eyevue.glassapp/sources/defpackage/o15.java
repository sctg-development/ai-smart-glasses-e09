package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.os.PersistableBundle;
import androidx.media3.common.DrmInitData;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface o15 {

    @f4h
    public static final int a = 2;

    @f4h
    public static final int b = 3;

    @f4h
    public static final int c = 1;

    @f4h
    public static final int d = 1;

    @f4h
    public static final int e = 2;

    @f4h
    public static final int f = 3;

    public static final class a implements g {
        public final o15 a;

        public a(o15 o15Var) {
            this.a = o15Var;
        }

        @Override // o15.g
        public o15 acquireExoMediaDrm(UUID uuid) {
            this.a.acquire();
            return this.a;
        }
    }

    public static final class b {
        public static final int d = Integer.MIN_VALUE;
        public static final int e = 0;
        public static final int f = 1;
        public static final int g = 2;
        public static final int h = 3;
        public static final int i = 4;
        public final byte[] a;
        public final String b;
        public final int c;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public b(byte[] bArr, String str) {
            this(bArr, str, Integer.MIN_VALUE);
        }

        public byte[] getData() {
            return this.a;
        }

        public String getLicenseServerUrl() {
            return this.b;
        }

        public int getRequestType() {
            return this.c;
        }

        public b(byte[] bArr, String str, int i2) {
            this.a = bArr;
            this.b = str;
            this.c = i2;
        }
    }

    public static final class c {
        public final int a;
        public final byte[] b;

        public c(int i, byte[] bArr) {
            this.a = i;
            this.b = bArr;
        }

        public byte[] getKeyId() {
            return this.b;
        }

        public int getStatusCode() {
            return this.a;
        }
    }

    public interface d {
        void onEvent(o15 o15Var, @l1b byte[] bArr, int i, int i2, @l1b byte[] bArr2);
    }

    public interface e {
        void onExpirationUpdate(o15 o15Var, byte[] bArr, long j);
    }

    public interface f {
        void onKeyStatusChange(o15 o15Var, byte[] bArr, List<c> list, boolean z);
    }

    public interface g {
        o15 acquireExoMediaDrm(UUID uuid);
    }

    public static final class h {
        public final byte[] a;
        public final String b;

        public h(byte[] bArr, String str) {
            this.a = bArr;
            this.b = str;
        }

        public byte[] getData() {
            return this.a;
        }

        public String getDefaultUrl() {
            return this.b;
        }
    }

    void acquire();

    void closeSession(byte[] bArr);

    v83 createCryptoConfig(byte[] bArr) throws MediaCryptoException;

    int getCryptoType();

    b getKeyRequest(byte[] bArr, @l1b List<DrmInitData.SchemeData> list, int i, @l1b HashMap<String, String> map) throws NotProvisionedException;

    @l1b
    PersistableBundle getMetrics();

    default List<byte[]> getOfflineLicenseKeySetIds() {
        throw new UnsupportedOperationException();
    }

    byte[] getPropertyByteArray(String str);

    String getPropertyString(String str);

    h getProvisionRequest();

    byte[] openSession() throws MediaDrmException;

    @l1b
    byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void provideProvisionResponse(byte[] bArr) throws DeniedByServerException;

    Map<String, String> queryKeyStatus(byte[] bArr);

    void release();

    default void removeOfflineLicense(byte[] bArr) {
        throw new UnsupportedOperationException();
    }

    boolean requiresSecureDecoder(byte[] bArr, String str);

    void restoreKeys(byte[] bArr, byte[] bArr2);

    void setOnEventListener(@l1b d dVar);

    void setOnExpirationUpdateListener(@l1b e eVar);

    void setOnKeyStatusChangeListener(@l1b f fVar);

    default void setPlayerIdForSession(byte[] bArr, uic uicVar) {
    }

    void setPropertyByteArray(String str, byte[] bArr);

    void setPropertyString(String str, String str2);
}
