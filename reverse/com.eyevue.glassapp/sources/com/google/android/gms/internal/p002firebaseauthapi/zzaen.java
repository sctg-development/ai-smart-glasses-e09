package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.internal.zzal;
import defpackage.bm5;
import defpackage.dm5;
import defpackage.em5;
import defpackage.fm5;
import defpackage.gl5;
import defpackage.ko5;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.om5;
import defpackage.pl5;
import defpackage.pm5;
import defpackage.s9i;
import defpackage.u9i;
import defpackage.ul5;
import defpackage.uq9;
import defpackage.vl5;
import defpackage.wl5;
import defpackage.wn5;
import defpackage.xl5;
import defpackage.xn5;
import defpackage.zl5;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaen {

    @mkh
    private static final SparseArray<Pair<String, String>> zza;

    static {
        SparseArray<Pair<String, String>> sparseArray = new SparseArray<>();
        zza = sparseArray;
        sparseArray.put(17000, new Pair<>("ERROR_INVALID_CUSTOM_TOKEN", "The custom token format is incorrect. Please check the documentation."));
        sparseArray.put(om5.c, new Pair<>("ERROR_CUSTOM_TOKEN_MISMATCH", "The custom token corresponds to a different audience."));
        sparseArray.put(om5.d, new Pair<>("ERROR_INVALID_CREDENTIAL", "The supplied auth credential is incorrect, malformed or has expired."));
        sparseArray.put(om5.h, new Pair<>("ERROR_INVALID_EMAIL", "The email address is badly formatted."));
        sparseArray.put(om5.i, new Pair<>("ERROR_WRONG_PASSWORD", "The password is invalid or the user does not have a password."));
        sparseArray.put(om5.t, new Pair<>("ERROR_USER_MISMATCH", "The supplied credentials do not correspond to the previously signed in user."));
        sparseArray.put(om5.m, new Pair<>("ERROR_REQUIRES_RECENT_LOGIN", "This operation is sensitive and requires recent authentication. Log in again before retrying this request."));
        sparseArray.put(om5.l, new Pair<>("ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL", "An account already exists with the same email address but different sign-in credentials. Sign in using a provider associated with this email address."));
        sparseArray.put(om5.g, new Pair<>("ERROR_EMAIL_ALREADY_IN_USE", "The email address is already in use by another account."));
        sparseArray.put(om5.u, new Pair<>("ERROR_CREDENTIAL_ALREADY_IN_USE", "This credential is already associated with a different user account."));
        sparseArray.put(om5.e, new Pair<>("ERROR_USER_DISABLED", "The user account has been disabled by an administrator."));
        sparseArray.put(om5.r, new Pair<>("ERROR_USER_TOKEN_EXPIRED", "The user's credential is no longer valid. The user must sign in again."));
        sparseArray.put(om5.k, new Pair<>("ERROR_USER_NOT_FOUND", "There is no user record corresponding to this identifier. The user may have been deleted."));
        sparseArray.put(om5.p, new Pair<>("ERROR_INVALID_USER_TOKEN", "This user's credential isn't valid for this project. This can happen if the user's token has been tampered with, or if the user isn't for the project associated with this API key."));
        sparseArray.put(om5.f, new Pair<>("ERROR_OPERATION_NOT_ALLOWED", "This operation is not allowed. This may be because the given sign-in provider is disabled for this Firebase project. Enable it in the Firebase console, under the sign-in method tab of the Auth section."));
        sparseArray.put(17026, new Pair<>("ERROR_WEAK_PASSWORD", "The given password is invalid."));
        sparseArray.put(uq9.h1, new Pair<>("ERROR_EXPIRED_ACTION_CODE", "The out of band code has expired."));
        sparseArray.put(17030, new Pair<>("ERROR_INVALID_ACTION_CODE", "The out of band code is invalid. This can happen if the code is malformed, expired, or has already been used."));
        sparseArray.put(17031, new Pair<>("ERROR_INVALID_MESSAGE_PAYLOAD", "The email template corresponding to this action contains invalid characters in its message. Please fix by going to the Auth email templates section in the Firebase Console."));
        sparseArray.put(17033, new Pair<>("ERROR_INVALID_RECIPIENT_EMAIL", "The email corresponding to this action failed to send as the provided recipient email address is invalid."));
        sparseArray.put(17032, new Pair<>("ERROR_INVALID_SENDER", "The email template corresponding to this action contains an invalid sender email or name. Please fix by going to the Auth email templates section in the Firebase Console."));
        sparseArray.put(17034, new Pair<>("ERROR_MISSING_EMAIL", "An email address must be provided."));
        sparseArray.put(17035, new Pair<>("ERROR_MISSING_PASSWORD", "A password must be provided."));
        sparseArray.put(17041, new Pair<>("ERROR_MISSING_PHONE_NUMBER", "To send verification codes, provide a phone number for the recipient."));
        sparseArray.put(17042, new Pair<>("ERROR_INVALID_PHONE_NUMBER", "The format of the phone number provided is incorrect. Please enter the phone number in a format that can be parsed into E.164 format. E.164 phone numbers are written in the format [+][country code][subscriber number including area code]."));
        sparseArray.put(17043, new Pair<>("ERROR_MISSING_VERIFICATION_CODE", "The verification code from SMS/TOTP is empty. Please enter the verification code."));
        sparseArray.put(17044, new Pair<>("ERROR_INVALID_VERIFICATION_CODE", "The verification code from SMS/TOTP is invalid. Please check and enter the correct verification code again."));
        sparseArray.put(17045, new Pair<>("ERROR_MISSING_VERIFICATION_ID", "The Phone Auth Credential was created with an empty verification ID."));
        sparseArray.put(17046, new Pair<>("ERROR_INVALID_VERIFICATION_ID", "The verification ID used to create the phone auth credential is invalid."));
        sparseArray.put(17049, new Pair<>("ERROR_RETRY_PHONE_AUTH", "An error occurred during authentication using the PhoneAuthCredential. Please retry authentication."));
        sparseArray.put(17051, new Pair<>("ERROR_SESSION_EXPIRED", "The sms code has expired. Please re-send the verification code to try again."));
        sparseArray.put(17052, new Pair<>("ERROR_QUOTA_EXCEEDED", "This project's quota for this operation has been exceeded."));
        sparseArray.put(om5.w, new Pair<>("ERROR_APP_NOT_AUTHORIZED", "This app is not authorized to use Firebase Authentication. Please verify that the correct package name, SHA-1, and SHA-256 are configured in the Firebase Console."));
        sparseArray.put(17063, new Pair<>("ERROR_API_NOT_AVAILABLE_WITHOUT_GOOGLE_PLAY", "The API that you are calling is not available on devices without Google Play services."));
        sparseArray.put(17062, new Pair<>("ERROR_WEB_INTERNAL_ERROR", "There was an internal error in the web widget."));
        sparseArray.put(17064, new Pair<>("ERROR_INVALID_CERT_HASH", "There was an error while trying to get your package certificate hash."));
        sparseArray.put(17065, new Pair<>("ERROR_WEB_STORAGE_UNSUPPORTED", "This browser is not supported or 3rd party cookies and data may be disabled."));
        sparseArray.put(17038, new Pair<>("ERROR_UNAUTHORIZED_DOMAIN", "The configured custom domain is not allowlisted. Please allowlist the domain in the Firebase console -> Authentication -> Settings -> Authorized domains tab."));
        sparseArray.put(17040, new Pair<>("ERROR_MISSING_CONTINUE_URI", "A continue URL must be provided in the request."));
        sparseArray.put(17068, new Pair<>("ERROR_DYNAMIC_LINK_NOT_ACTIVATED", "Please activate Dynamic Links in the Firebase Console and agree to the terms and conditions."));
        sparseArray.put(17071, new Pair<>("ERROR_INVALID_PROVIDER_ID", "The provider ID provided for the attempted web operation is invalid."));
        sparseArray.put(17057, new Pair<>("ERROR_WEB_CONTEXT_ALREADY_PRESENTED", "A headful operation is already in progress. Please wait for that to finish."));
        sparseArray.put(17058, new Pair<>("ERROR_WEB_CONTEXT_CANCELED", "The web operation was canceled by the user."));
        sparseArray.put(17072, new Pair<>("ERROR_TENANT_ID_MISMATCH", "The provided tenant ID does not match the Auth instance's tenant ID."));
        sparseArray.put(17073, new Pair<>("ERROR_UNSUPPORTED_TENANT_OPERATION", "This operation is not supported in a multi-tenant context."));
        sparseArray.put(17074, new Pair<>("ERROR_INVALID_DYNAMIC_LINK_DOMAIN", "The provided dynamic link domain is not configured or authorized for the current project."));
        sparseArray.put(17214, new Pair<>("ERROR_INVALID_HOSTING_LINK_DOMAIN", "The provided hosting link domain is not configured in Firebase Hosting or is not owned by the current project. This cannot be a default hosting domain (web.app or firebaseapp.com). "));
        sparseArray.put(17075, new Pair<>("ERROR_REJECTED_CREDENTIAL", "The request contains malformed or mismatching credentials."));
        sparseArray.put(17077, new Pair<>("ERROR_PHONE_NUMBER_NOT_FOUND", "The provided phone number does not match any of the second factor phone numbers associated with this user."));
        sparseArray.put(17079, new Pair<>("ERROR_INVALID_TENANT_ID", "The Auth instance's tenant ID is invalid."));
        sparseArray.put(17078, new Pair<>("ERROR_SECOND_FACTOR_REQUIRED", "Please complete a second factor challenge to finish signing into this account."));
        sparseArray.put(17080, new Pair<>("ERROR_API_NOT_AVAILABLE", "The API that you are calling is not available."));
        sparseArray.put(17081, new Pair<>("ERROR_MISSING_MULTI_FACTOR_SESSION", "The request is missing proof of first factor successful sign-in."));
        sparseArray.put(17082, new Pair<>("ERROR_MISSING_MULTI_FACTOR_INFO", "No second factor identifier is provided."));
        sparseArray.put(17083, new Pair<>("ERROR_INVALID_MULTI_FACTOR_SESSION", "The request does not contain a valid proof of first factor successful sign-in."));
        sparseArray.put(17084, new Pair<>("ERROR_MULTI_FACTOR_INFO_NOT_FOUND", "The user does not have a second factor matching the identifier provided."));
        sparseArray.put(17085, new Pair<>("ERROR_ADMIN_RESTRICTED_OPERATION", "This operation is restricted to administrators only."));
        sparseArray.put(17086, new Pair<>("ERROR_UNVERIFIED_EMAIL", "This operation requires a verified email."));
        sparseArray.put(17087, new Pair<>("ERROR_SECOND_FACTOR_ALREADY_ENROLLED", "The second factor is already enrolled on this account."));
        sparseArray.put(17088, new Pair<>("ERROR_MAXIMUM_SECOND_FACTOR_COUNT_EXCEEDED", "The maximum allowed number of second factors on a user has been exceeded."));
        sparseArray.put(17089, new Pair<>("ERROR_UNSUPPORTED_FIRST_FACTOR", "Enrolling a second factor or signing in with a multi-factor account requires sign-in with a supported first factor."));
        sparseArray.put(17090, new Pair<>("ERROR_EMAIL_CHANGE_NEEDS_VERIFICATION", "Multi-factor users must always have a verified email."));
        sparseArray.put(17091, new Pair<>("ERROR_INTERNAL_SUCCESS_SIGN_OUT", "This is an internal error code indicating that the operation was successful but the user needs to be signed out."));
        sparseArray.put(17093, new Pair<>("ERROR_MISSING_CLIENT_IDENTIFIER", "This request is missing a valid app identifier, meaning that Play Integrity checks, and reCAPTCHA checks were unsuccessful. Please try again, or check the logcat for more details."));
        sparseArray.put(17209, new Pair<>("ERROR_PASSKEY_ENROLLMENT_NOT_FOUND", "Cannot find the passkey linked to the current account."));
        sparseArray.put(17210, new Pair<>("ERROR_INVALID_AUTHENTICATOR_RESPONSE", "The response from Credential Manager is either not parseable, missing required fields or has invalid values for certain fields."));
        sparseArray.put(BZip2Constants.MAX_SELECTORS, new Pair<>("ERROR_ALTERNATE_CLIENT_IDENTIFIER_REQUIRED", "This request contains an app identifier which could not be verified. Please try again with a different identifier(like reCAPTCHA). Check the logcat for more details."));
        sparseArray.put(17094, new Pair<>("ERROR_MISSING_OR_INVALID_NONCE", "The request does not contain a valid nonce. This can occur if the SHA-256 hash of the provided raw nonce does not match the hashed nonce in the ID token payload."));
        sparseArray.put(18001, new Pair<>("ERROR_USER_CANCELLED", "The user did not grant your application the permissions it requested."));
        sparseArray.put(17095, new Pair<>("ERROR_UNSUPPORTED_PASSTHROUGH_OPERATION", "This operation is not supported while in passthrough mode."));
        sparseArray.put(17096, new Pair<>("ERROR_TOKEN_REFRESH_UNAVAILABLE", "No refresh token is available."));
        sparseArray.put(17201, new Pair<>("ERROR_MISSING_RECAPTCHA_TOKEN", "The request is missing a reCAPTCHA token."));
        sparseArray.put(17202, new Pair<>("ERROR_INVALID_RECAPTCHA_TOKEN", "The request contains an invalid reCAPTCHA token."));
        sparseArray.put(17203, new Pair<>("ERROR_INVALID_RECAPTCHA_ACTION", "The request contains an invalid ReCAPTCHA action."));
        sparseArray.put(17200, new Pair<>("ERROR_RECAPTCHA_NOT_ENABLED", "ReCAPTCHA is not enabled."));
        sparseArray.put(17204, new Pair<>("ERROR_MISSING_CLIENT_TYPE", "The request is missing the ReCAPTCHA client type."));
        sparseArray.put(17205, new Pair<>("ERROR_MISSING_RECAPTCHA_VERSION", "The request is missing the ReCAPTCHA version."));
        sparseArray.put(17206, new Pair<>("ERROR_INVALID_RECAPTCHA_VERSION", "The request contains an invalid ReCAPTCHA version."));
        sparseArray.put(17207, new Pair<>("ERROR_INVALID_REQ_TYPE", "The request is invalid. This can occur if input parameters are missing or malformed."));
        sparseArray.put(17056, new Pair<>("ERROR_CAPTCHA_CHECK_FAILED", "The ReCAPTCHA assessment failed for this request."));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc  */
    public static pm5 zza(Status status) {
        int statusCode = status.getStatusCode();
        String strZza = zza(zzb(statusCode), status);
        if (statusCode == 17020) {
            return new wn5(zza("A network error (such as timeout, interrupted connection or unreachable host) has occurred.", status));
        }
        if (statusCode != 17021) {
            if (statusCode != 17051) {
                if (statusCode == 17052) {
                    return new ko5(strZza);
                }
                switch (statusCode) {
                    case 17000:
                    case om5.c /* 17002 */:
                    case om5.d /* 17004 */:
                    case om5.h /* 17008 */:
                    case om5.i /* 17009 */:
                    case 17049:
                    case 17077:
                    case 17081:
                    case 17082:
                    case 17083:
                    case 17084:
                    case 17094:
                        break;
                    case om5.e /* 17005 */:
                    case om5.k /* 17011 */:
                        break;
                    case om5.f /* 17006 */:
                    case 17038:
                    case 17068:
                    case 17079:
                    case 17085:
                    case 17086:
                    case 17087:
                    case 17088:
                    case 17089:
                    case 17090:
                    case 17091:
                    case 17093:
                    case 17095:
                    case 17096:
                    case 17201:
                    case 17202:
                    case 17203:
                    case 17204:
                    case 17205:
                    case 17206:
                    case 17207:
                    case 17209:
                    case 17210:
                    case 17214:
                    case 18001:
                    case BZip2Constants.MAX_SELECTORS /* 18002 */:
                        return new vl5(zza(statusCode), strZza);
                    case om5.g /* 17007 */:
                    case om5.l /* 17012 */:
                        return new dm5(zza(statusCode), strZza);
                    case om5.j /* 17010 */:
                        return new ko5(zza("We have blocked all requests from this device due to unusual activity. Try again later.", status));
                    case 17080:
                        return new gl5(strZza);
                    case 17200:
                        return new s9i(zza(statusCode), strZza);
                    case om5.x /* 17495 */:
                        return new xn5(zza("Please sign in before trying to get a token.", status));
                    case om5.y /* 17499 */:
                        return new pm5(zza("An internal error has occurred.", status));
                    default:
                        switch (statusCode) {
                            case om5.m /* 17014 */:
                                return new bm5(zza(statusCode), strZza);
                            case om5.n /* 17015 */:
                                return new pm5(zza("User has already been linked to the given provider.", status));
                            case om5.o /* 17016 */:
                                return new pm5(zza("User was not linked to an account with the given provider.", status));
                            case om5.p /* 17017 */:
                                break;
                            default:
                                switch (statusCode) {
                                    case om5.t /* 17024 */:
                                        break;
                                    case om5.u /* 17025 */:
                                        return new dm5(zza(statusCode), strZza);
                                    case 17026:
                                        return new em5(zza(statusCode), strZza, status.getStatusMessage());
                                    default:
                                        switch (statusCode) {
                                            case om5.w /* 17028 */:
                                                return new vl5(zza(statusCode), strZza);
                                            case uq9.h1 /* 17029 */:
                                            case 17030:
                                                return new pl5(zza(statusCode), strZza);
                                            case 17031:
                                            case 17032:
                                            case 17033:
                                                return new ul5(zza(statusCode), strZza);
                                            case 17034:
                                            case 17035:
                                                break;
                                            default:
                                                switch (statusCode) {
                                                    case 17040:
                                                        return new vl5(zza(statusCode), strZza);
                                                    case 17041:
                                                    case 17042:
                                                    case 17043:
                                                    case 17044:
                                                    case 17045:
                                                    case 17046:
                                                        break;
                                                    default:
                                                        switch (statusCode) {
                                                            case 17056:
                                                                return new u9i(zza(statusCode), strZza);
                                                            default:
                                                                switch (statusCode) {
                                                                    case 17061:
                                                                        return new wn5(zza("There was a failure in the connection between the web widget and the Firebase Auth backend.", status));
                                                                    case 17062:
                                                                    case 17065:
                                                                        break;
                                                                    case 17063:
                                                                        return new gl5(strZza);
                                                                    default:
                                                                        switch (statusCode) {
                                                                            case 17071:
                                                                            case 17072:
                                                                            case 17073:
                                                                            case 17074:
                                                                                break;
                                                                            case 17075:
                                                                                break;
                                                                            default:
                                                                                return new pm5("An internal error has occurred.");
                                                                        }
                                                                    case 17064:
                                                                        return new vl5(zza(statusCode), strZza);
                                                                }
                                                            case 17057:
                                                            case 17058:
                                                                return new fm5(zza(statusCode), strZza);
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            return new wl5(zza(statusCode), strZza);
        }
        return new xl5(zza(statusCode), strZza);
    }

    private static String zzb(int i) {
        Pair<String, String> pair = zza.get(i);
        return pair != null ? (String) pair.second : "An internal error has occurred.";
    }

    public static boolean zzc(Exception exc) {
        if (exc instanceof vl5) {
            return ((vl5) exc).getErrorCode().endsWith("INVALID_RECAPTCHA_TOKEN");
        }
        return false;
    }

    public static boolean zzd(Exception exc) {
        if (exc instanceof vl5) {
            return ((vl5) exc).getErrorCode().endsWith("MISSING_RECAPTCHA_TOKEN");
        }
        return false;
    }

    public static boolean zzb(Exception exc) {
        if (exc instanceof vl5) {
            return ((vl5) exc).getErrorCode().endsWith("APP_NOT_AUTHORIZED");
        }
        return false;
    }

    public static pm5 zza(Status status, AuthCredential authCredential, @l1b String str, @l1b String str2) {
        int statusCode = status.getStatusCode();
        if (statusCode != 17012 && statusCode != 17007 && statusCode != 17025) {
            return zza(status);
        }
        return new dm5(zza(statusCode), zza(zzb(statusCode), status)).zza(authCredential).zza(str);
    }

    public static zl5 zza(FirebaseAuth firebaseAuth, zzaas zzaasVar, @l1b FirebaseUser firebaseUser) {
        zzu.zza(firebaseAuth);
        zzu.zza(zzaasVar);
        Pair<String, String> pair = zza.get(17078);
        return new zl5((String) pair.first, (String) pair.second, zzal.zza(zzaasVar, firebaseAuth, firebaseUser));
    }

    private static String zza(int i) {
        Pair<String, String> pair = zza.get(i);
        return pair != null ? (String) pair.first : "INTERNAL_ERROR";
    }

    private static String zza(String str, Status status) {
        if (TextUtils.isEmpty(status.getStatusMessage())) {
            return str;
        }
        return String.format(str + " [ %s ]", status.getStatusMessage());
    }

    public static boolean zza(Exception exc) {
        if (exc instanceof vl5) {
            return ((vl5) exc).getErrorCode().endsWith("ALTERNATE_CLIENT_IDENTIFIER_REQUIRED");
        }
        return false;
    }
}
