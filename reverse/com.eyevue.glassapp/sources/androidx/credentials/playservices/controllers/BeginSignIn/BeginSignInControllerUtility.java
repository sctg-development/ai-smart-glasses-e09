package androidx.credentials.playservices.controllers.BeginSignIn;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.credentials.playservices.controllers.CreatePublicKeyCredential.PublicKeyCredentialControllerUtility;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import defpackage.dza;
import defpackage.es6;
import defpackage.ls6;
import defpackage.n63;
import defpackage.oo3;
import defpackage.os6;
import defpackage.rr6;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public final class BeginSignInControllerUtility {
    private static final long AUTH_MIN_VERSION_JSON_PARSING = 231815000;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final String TAG = "BeginSignInUtility";

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private final BeginSignInRequest.GoogleIdTokenRequestOptions convertToGoogleIdTokenOption(es6 es6Var) {
            BeginSignInRequest.GoogleIdTokenRequestOptions.Builder supported = BeginSignInRequest.GoogleIdTokenRequestOptions.builder().setFilterByAuthorizedAccounts(es6Var.getFilterByAuthorizedAccounts()).setNonce(es6Var.getNonce()).setRequestVerifiedPhoneNumber(es6Var.getRequestVerifiedPhoneNumber()).setServerClientId(es6Var.getServerClientId()).setSupported(true);
            t08.checkNotNullExpressionValue(supported, "builder()\n              …      .setSupported(true)");
            if (es6Var.getLinkedServiceId() != null) {
                String linkedServiceId = es6Var.getLinkedServiceId();
                t08.checkNotNull(linkedServiceId);
                supported.associateLinkedAccounts(linkedServiceId, es6Var.getIdTokenDepositionScopes());
            }
            BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptionsBuild = supported.build();
            t08.checkNotNullExpressionValue(googleIdTokenRequestOptionsBuild, "idTokenOption.build()");
            return googleIdTokenRequestOptionsBuild;
        }

        private final long determineDeviceGMSVersionCode(Context context) {
            PackageManager packageManager = context.getPackageManager();
            t08.checkNotNullExpressionValue(packageManager, "context.packageManager");
            return packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        }

        private final boolean needsBackwardsCompatibleRequest(long j) {
            return j < BeginSignInControllerUtility.AUTH_MIN_VERSION_JSON_PARSING;
        }

        @dza
        public final BeginSignInRequest constructBeginSignInRequest$credentials_play_services_auth_release(@dza rr6 rr6Var, @dza Context context) {
            t08.checkNotNullParameter(rr6Var, "request");
            t08.checkNotNullParameter(context, "context");
            BeginSignInRequest.Builder builder = new BeginSignInRequest.Builder();
            boolean z = false;
            boolean z2 = false;
            for (n63 n63Var : rr6Var.getCredentialOptions()) {
                if (n63Var instanceof ls6) {
                    builder.setPasswordRequestOptions(new BeginSignInRequest.PasswordRequestOptions.Builder().setSupported(true).build());
                    z = z || n63Var.isAutoSelectAllowed();
                } else if ((n63Var instanceof os6) && !z2) {
                    if (needsBackwardsCompatibleRequest(determineDeviceGMSVersionCode(context))) {
                        builder.setPasskeysSignInRequestOptions(PublicKeyCredentialControllerUtility.Companion.convertToPlayAuthPasskeyRequest((os6) n63Var));
                    } else {
                        builder.setPasskeyJsonSignInRequestOptions(PublicKeyCredentialControllerUtility.Companion.convertToPlayAuthPasskeyJsonRequest((os6) n63Var));
                    }
                    z2 = true;
                } else if (n63Var instanceof es6) {
                    es6 es6Var = (es6) n63Var;
                    builder.setGoogleIdTokenRequestOptions(convertToGoogleIdTokenOption(es6Var));
                    if (z || es6Var.getAutoSelectEnabled()) {
                    }
                }
            }
            BeginSignInRequest beginSignInRequestBuild = builder.setAutoSelectEnabled(z).build();
            t08.checkNotNullExpressionValue(beginSignInRequestBuild, "requestBuilder\n         …\n                .build()");
            return beginSignInRequestBuild;
        }

        private Companion() {
        }
    }
}
