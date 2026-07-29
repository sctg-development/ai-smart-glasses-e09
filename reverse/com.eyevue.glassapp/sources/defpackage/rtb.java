package defpackage;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class rtb {
    public static final String a = "PackageIdentity";

    @smd(28)
    public static class a implements c {
        @Override // rtb.c
        @l1b
        public List<byte[]> getFingerprintsForPackage(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 134217728);
            ArrayList arrayList = new ArrayList();
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                for (Signature signature : signingInfo.getApkContentsSigners()) {
                    arrayList.add(rtb.a(signature));
                }
            } else {
                arrayList.add(rtb.a(signingInfo.getSigningCertificateHistory()[0]));
            }
            return arrayList;
        }

        @Override // rtb.c
        public boolean packageMatchesToken(String str, PackageManager packageManager, eeg eegVar) throws PackageManager.NameNotFoundException, IOException {
            List<byte[]> fingerprintsForPackage;
            if (eegVar.getPackageName().equals(str) && (fingerprintsForPackage = getFingerprintsForPackage(str, packageManager)) != null) {
                return fingerprintsForPackage.size() == 1 ? packageManager.hasSigningCertificate(str, eegVar.getFingerprint(0), 1) : eegVar.equals(eeg.b(str, fingerprintsForPackage));
            }
            return false;
        }
    }

    public static class b implements c {
        @Override // rtb.c
        @l1b
        @nrf({"PackageManagerGetSignatures"})
        public List<byte[]> getFingerprintsForPackage(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
            ArrayList arrayList = new ArrayList(packageInfo.signatures.length);
            for (Signature signature : packageInfo.signatures) {
                byte[] bArrA = rtb.a(signature);
                if (bArrA == null) {
                    return null;
                }
                arrayList.add(bArrA);
            }
            return arrayList;
        }

        @Override // rtb.c
        public boolean packageMatchesToken(String str, PackageManager packageManager, eeg eegVar) throws PackageManager.NameNotFoundException, IOException {
            List<byte[]> fingerprintsForPackage;
            if (str.equals(eegVar.getPackageName()) && (fingerprintsForPackage = getFingerprintsForPackage(str, packageManager)) != null) {
                return eegVar.equals(eeg.b(str, fingerprintsForPackage));
            }
            return false;
        }
    }

    public interface c {
        @l1b
        List<byte[]> getFingerprintsForPackage(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException;

        boolean packageMatchesToken(String str, PackageManager packageManager, eeg eegVar) throws PackageManager.NameNotFoundException, IOException;
    }

    private rtb() {
    }

    @l1b
    public static byte[] a(Signature signature) {
        try {
            return MessageDigest.getInstance("SHA256").digest(signature.toByteArray());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    @l1b
    public static List<byte[]> b(String str, PackageManager packageManager) {
        try {
            return getImpl().getFingerprintsForPackage(str, packageManager);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(a, "Could not get fingerprint for package.", e);
            return null;
        }
    }

    public static boolean c(String str, PackageManager packageManager, eeg eegVar) {
        try {
            return getImpl().packageMatchesToken(str, packageManager, eegVar);
        } catch (PackageManager.NameNotFoundException | IOException e) {
            Log.e(a, "Could not check if package matches token.", e);
            return false;
        }
    }

    private static c getImpl() {
        return Build.VERSION.SDK_INT >= 28 ? new a() : new b();
    }
}
