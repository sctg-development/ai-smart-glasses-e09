package com.google.android.gms.auth;

import android.accounts.Account;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.kya;
import defpackage.pxf;
import defpackage.zmd;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class GoogleAuthUtil extends zzl {
    public static final int CHANGE_TYPE_ACCOUNT_ADDED = 1;
    public static final int CHANGE_TYPE_ACCOUNT_REMOVED = 2;
    public static final int CHANGE_TYPE_ACCOUNT_RENAMED_FROM = 3;
    public static final int CHANGE_TYPE_ACCOUNT_RENAMED_TO = 4;

    @kya
    public static final String GOOGLE_ACCOUNT_TYPE = "com.google";

    @kya
    public static final String KEY_SUPPRESS_PROGRESS_SCREEN = "suppressProgressScreen";

    @kya
    public static final String WORK_ACCOUNT_TYPE = "com.google.work";

    private GoogleAuthUtil() {
    }

    public static void clearToken(@kya Context context, @kya String str) throws GoogleAuthException, IOException {
        zzl.clearToken(context, str);
    }

    @kya
    public static List<AccountChangeEvent> getAccountChangeEvents(@kya Context context, int i, @kya String str) throws GoogleAuthException, IOException {
        return zzl.getAccountChangeEvents(context, i, str);
    }

    @kya
    public static String getAccountId(@kya Context context, @kya String str) throws GoogleAuthException, IOException {
        return zzl.getAccountId(context, str);
    }

    @kya
    public static String getToken(@kya Context context, @kya Account account, @kya String str) throws IOException, GoogleAuthException {
        return zzl.getToken(context, account, str);
    }

    @kya
    public static String getTokenWithNotification(@kya Context context, @kya Account account, @kya String str, @kya Bundle bundle) throws IOException, GoogleAuthException {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putBoolean("handle_notification", true);
        return zzg(context, account, str, bundle).zza();
    }

    @zmd("android.permission.MANAGE_ACCOUNTS")
    @Deprecated
    public static void invalidateToken(@kya Context context, @kya String str) {
        zzl.invalidateToken(context, str);
    }

    @kya
    @pxf(23)
    public static Bundle removeAccount(@kya Context context, @kya Account account) throws GoogleAuthException, IOException {
        return zzl.removeAccount(context, account);
    }

    @kya
    @pxf(26)
    public static Boolean requestGoogleAccountsAccess(@kya Context context) throws GoogleAuthException, IOException {
        return zzl.requestGoogleAccountsAccess(context);
    }

    private static TokenData zzg(Context context, Account account, String str, Bundle bundle) throws GoogleAuthException, IOException {
        try {
            TokenData tokenDataZza = zzl.zza(context, account, str, bundle);
            GooglePlayServicesUtilLight.cancelAvailabilityErrorNotifications(context);
            return tokenDataZza;
        } catch (GooglePlayServicesAvailabilityException e) {
            GooglePlayServicesUtil.showErrorNotification(e.getConnectionStatusCode(), context);
            Log.w("GoogleAuthUtil", "Error when getting token", e);
            throw new UserRecoverableNotifiedException("User intervention required. Notification has been pushed.", e);
        } catch (UserRecoverableAuthException e2) {
            GooglePlayServicesUtilLight.cancelAvailabilityErrorNotifications(context);
            Log.w("GoogleAuthUtil", "Error when getting token", e2);
            throw new UserRecoverableNotifiedException("User intervention required. Notification has been pushed.", e2);
        }
    }

    @kya
    public static String getToken(@kya Context context, @kya Account account, @kya String str, @kya Bundle bundle) throws IOException, GoogleAuthException {
        return zzl.getToken(context, account, str, bundle);
    }

    @kya
    @Deprecated
    public static String getToken(@kya Context context, @kya String str, @kya String str2) throws IOException, GoogleAuthException {
        return zzl.getToken(context, str, str2);
    }

    @kya
    @Deprecated
    public static String getToken(@kya Context context, @kya String str, @kya String str2, @kya Bundle bundle) throws IOException, GoogleAuthException {
        return zzl.getToken(context, str, str2, bundle);
    }

    @kya
    public static String getTokenWithNotification(@kya Context context, @kya Account account, @kya String str, @kya Bundle bundle, @kya Intent intent) throws IOException, GoogleAuthException {
        zzl.zzf(intent);
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putParcelable("callback_intent", intent);
        bundle.putBoolean("handle_notification", true);
        return zzg(context, account, str, bundle).zza();
    }

    @kya
    public static String getTokenWithNotification(@kya Context context, @kya Account account, @kya String str, @kya Bundle bundle, @kya String str2, @kya Bundle bundle2) throws IOException, GoogleAuthException {
        Preconditions.checkNotEmpty(str2, "Authority cannot be empty or null.");
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        ContentResolver.validateSyncExtrasBundle(bundle2);
        bundle.putString("authority", str2);
        bundle.putBundle("sync_extras", bundle2);
        bundle.putBoolean("handle_notification", true);
        return zzg(context, account, str, bundle).zza();
    }

    @kya
    @Deprecated
    public static String getTokenWithNotification(@kya Context context, @kya String str, @kya String str2, @kya Bundle bundle) throws IOException, GoogleAuthException {
        return getTokenWithNotification(context, new Account(str, "com.google"), str2, bundle);
    }

    @kya
    @Deprecated
    public static String getTokenWithNotification(@kya Context context, @kya String str, @kya String str2, @kya Bundle bundle, @kya Intent intent) throws IOException, GoogleAuthException {
        return getTokenWithNotification(context, new Account(str, "com.google"), str2, bundle, intent);
    }

    @kya
    @Deprecated
    public static String getTokenWithNotification(@kya Context context, @kya String str, @kya String str2, @kya Bundle bundle, @kya String str3, @kya Bundle bundle2) throws IOException, GoogleAuthException {
        return getTokenWithNotification(context, new Account(str, "com.google"), str2, bundle, str3, bundle2);
    }
}
