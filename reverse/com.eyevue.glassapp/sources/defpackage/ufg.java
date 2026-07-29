package defpackage;

import android.app.Activity;

/* JADX INFO: loaded from: classes5.dex */
public interface ufg {
    @kya
    String generateQrCodeUrl();

    @kya
    String generateQrCodeUrl(@kya String str, @kya String str2);

    int getCodeIntervalSeconds();

    int getCodeLength();

    long getEnrollmentCompletionDeadline();

    @kya
    String getHashAlgorithm();

    @kya
    String getSessionInfo();

    @kya
    String getSharedSecretKey();

    void openInOtpApp(@kya String str);

    void openInOtpApp(@kya String str, @kya String str2, @kya Activity activity);
}
