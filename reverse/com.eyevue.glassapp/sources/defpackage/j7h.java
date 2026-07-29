package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes5.dex */
public interface j7h {
    @l1b
    String getDisplayName();

    @l1b
    String getEmail();

    @l1b
    String getPhoneNumber();

    @l1b
    Uri getPhotoUrl();

    @kya
    String getProviderId();

    @kya
    String getUid();

    boolean isEmailVerified();
}
