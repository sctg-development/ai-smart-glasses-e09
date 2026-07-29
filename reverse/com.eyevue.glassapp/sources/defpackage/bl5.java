package defpackage;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
@Deprecated
public class bl5 {
    public final Context a;

    public class a extends FingerprintManager.AuthenticationCallback {
        public final /* synthetic */ c a;

        public a(c cVar) {
            this.a = cVar;
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationError(int i, CharSequence charSequence) {
            this.a.onAuthenticationError(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationFailed() {
            this.a.onAuthenticationFailed();
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationHelp(int i, CharSequence charSequence) {
            this.a.onAuthenticationHelp(i, charSequence);
        }

        @Override // android.hardware.fingerprint.FingerprintManager.AuthenticationCallback
        public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult) {
            this.a.onAuthenticationSucceeded(new d(bl5.a(b.b(authenticationResult))));
        }
    }

    @smd(23)
    public static class b {
        private b() {
        }

        @la4
        @zmd("android.permission.USE_FINGERPRINT")
        public static void a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        @la4
        public static FingerprintManager.CryptoObject b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        @la4
        @zmd("android.permission.USE_FINGERPRINT")
        public static boolean c(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        @la4
        @zmd("android.permission.USE_FINGERPRINT")
        public static boolean d(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        @la4
        public static FingerprintManager getFingerprintManagerOrNull(Context context) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        @la4
        public static e unwrapCryptoObject(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new e(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new e(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new e(cryptoObject.getMac());
            }
            return null;
        }

        @la4
        public static FingerprintManager.CryptoObject wrapCryptoObject(e eVar) {
            if (eVar == null) {
                return null;
            }
            if (eVar.getCipher() != null) {
                return new FingerprintManager.CryptoObject(eVar.getCipher());
            }
            if (eVar.getSignature() != null) {
                return new FingerprintManager.CryptoObject(eVar.getSignature());
            }
            if (eVar.getMac() != null) {
                return new FingerprintManager.CryptoObject(eVar.getMac());
            }
            return null;
        }
    }

    public static abstract class c {
        public void onAuthenticationError(int i, @kya CharSequence charSequence) {
        }

        public void onAuthenticationFailed() {
        }

        public void onAuthenticationHelp(int i, @kya CharSequence charSequence) {
        }

        public void onAuthenticationSucceeded(@kya d dVar) {
        }
    }

    public static final class d {
        public final e a;

        public d(@kya e eVar) {
            this.a = eVar;
        }

        @kya
        public e getCryptoObject() {
            return this.a;
        }
    }

    private bl5(Context context) {
        this.a = context;
    }

    @smd(23)
    public static e a(FingerprintManager.CryptoObject cryptoObject) {
        return b.unwrapCryptoObject(cryptoObject);
    }

    @kya
    public static bl5 from(@kya Context context) {
        return new bl5(context);
    }

    @smd(23)
    @l1b
    private static FingerprintManager getFingerprintManagerOrNull(@kya Context context) {
        return b.getFingerprintManagerOrNull(context);
    }

    @smd(23)
    private static FingerprintManager.AuthenticationCallback wrapCallback(c cVar) {
        return new a(cVar);
    }

    @smd(23)
    private static FingerprintManager.CryptoObject wrapCryptoObject(e eVar) {
        return b.wrapCryptoObject(eVar);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @zmd("android.permission.USE_FINGERPRINT")
    @Deprecated
    public void authenticate(@l1b e eVar, int i, @l1b wo1 wo1Var, @kya c cVar, @l1b Handler handler) {
        authenticate(eVar, i, wo1Var != null ? (CancellationSignal) wo1Var.getCancellationSignalObject() : null, cVar, handler);
    }

    @zmd("android.permission.USE_FINGERPRINT")
    public boolean hasEnrolledFingerprints() {
        FingerprintManager fingerprintManagerOrNull = getFingerprintManagerOrNull(this.a);
        return fingerprintManagerOrNull != null && b.c(fingerprintManagerOrNull);
    }

    @zmd("android.permission.USE_FINGERPRINT")
    public boolean isHardwareDetected() {
        FingerprintManager fingerprintManagerOrNull = getFingerprintManagerOrNull(this.a);
        return fingerprintManagerOrNull != null && b.d(fingerprintManagerOrNull);
    }

    @zmd("android.permission.USE_FINGERPRINT")
    public void authenticate(@l1b e eVar, int i, @l1b CancellationSignal cancellationSignal, @kya c cVar, @l1b Handler handler) {
        FingerprintManager fingerprintManagerOrNull = getFingerprintManagerOrNull(this.a);
        if (fingerprintManagerOrNull != null) {
            b.a(fingerprintManagerOrNull, wrapCryptoObject(eVar), cancellationSignal, i, wrapCallback(cVar), handler);
        }
    }

    public static class e {
        public final Signature a;
        public final Cipher b;
        public final Mac c;

        public e(@kya Signature signature) {
            this.a = signature;
            this.b = null;
            this.c = null;
        }

        @l1b
        public Cipher getCipher() {
            return this.b;
        }

        @l1b
        public Mac getMac() {
            return this.c;
        }

        @l1b
        public Signature getSignature() {
            return this.a;
        }

        public e(@kya Cipher cipher) {
            this.b = cipher;
            this.a = null;
            this.c = null;
        }

        public e(@kya Mac mac) {
            this.c = mac;
            this.b = null;
            this.a = null;
        }
    }
}
