package androidx.credentials.playservices.controllers.CreatePublicKeyCredential;

import android.util.Base64;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.GoogleThirdPartyPaymentExtension;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredential;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethodExtension;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import defpackage.ax4;
import defpackage.d53;
import defpackage.dza;
import defpackage.eu2;
import defpackage.f53;
import defpackage.hza;
import defpackage.i2h;
import defpackage.ibe;
import defpackage.jza;
import defpackage.k;
import defpackage.k1b;
import defpackage.kf3;
import defpackage.kt4;
import defpackage.l18;
import defpackage.lb8;
import defpackage.mr6;
import defpackage.ms6;
import defpackage.ncg;
import defpackage.oo3;
import defpackage.or6;
import defpackage.os6;
import defpackage.p02;
import defpackage.pg9;
import defpackage.pua;
import defpackage.qc4;
import defpackage.qz3;
import defpackage.rtg;
import defpackage.t08;
import defpackage.tr6;
import defpackage.v53;
import defpackage.x53;
import defpackage.xya;
import defpackage.zlf;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class PublicKeyCredentialControllerUtility {
    private static final int FLAGS = 11;

    @dza
    private static final String TAG = "PublicKeyUtility";

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final String JSON_KEY_CLIENT_DATA = "clientDataJSON";

    @dza
    private static final String JSON_KEY_ATTESTATION_OBJ = "attestationObject";

    @dza
    private static final String JSON_KEY_AUTH_DATA = "authenticatorData";

    @dza
    private static final String JSON_KEY_SIGNATURE = "signature";

    @dza
    private static final String JSON_KEY_USER_HANDLE = "userHandle";

    @dza
    private static final String JSON_KEY_RESPONSE = "response";

    @dza
    private static final String JSON_KEY_ID = "id";

    @dza
    private static final String JSON_KEY_RAW_ID = "rawId";

    @dza
    private static final String JSON_KEY_TYPE = "type";

    @dza
    private static final String JSON_KEY_RPID = "rpId";

    @dza
    private static final String JSON_KEY_CHALLENGE = ClientData.KEY_CHALLENGE;

    @dza
    private static final String JSON_KEY_APPID = "appid";

    @dza
    private static final String JSON_KEY_THIRD_PARTY_PAYMENT = "thirdPartyPayment";

    @dza
    private static final String JSON_KEY_AUTH_SELECTION = "authenticatorSelection";

    @dza
    private static final String JSON_KEY_REQUIRE_RES_KEY = "requireResidentKey";

    @dza
    private static final String JSON_KEY_RES_KEY = "residentKey";

    @dza
    private static final String JSON_KEY_AUTH_ATTACHMENT = "authenticatorAttachment";

    @dza
    private static final String JSON_KEY_TIMEOUT = p02.g.b;

    @dza
    private static final String JSON_KEY_EXCLUDE_CREDENTIALS = "excludeCredentials";

    @dza
    private static final String JSON_KEY_TRANSPORTS = "transports";

    @dza
    private static final String JSON_KEY_RP = "rp";

    @dza
    private static final String JSON_KEY_NAME = "name";

    @dza
    private static final String JSON_KEY_ICON = "icon";

    @dza
    private static final String JSON_KEY_ALG = "alg";

    @dza
    private static final String JSON_KEY_USER = "user";

    @dza
    private static final String JSON_KEY_DISPLAY_NAME = FileProvider.Y;

    @dza
    private static final String JSON_KEY_USER_VERIFICATION_METHOD = "userVerificationMethod";

    @dza
    private static final String JSON_KEY_KEY_PROTECTION_TYPE = "keyProtectionType";

    @dza
    private static final String JSON_KEY_MATCHER_PROTECTION_TYPE = "matcherProtectionType";

    @dza
    private static final String JSON_KEY_EXTENSTIONS = "extensions";

    @dza
    private static final String JSON_KEY_ATTESTATION = "attestation";

    @dza
    private static final String JSON_KEY_PUB_KEY_CRED_PARAMS = "pubKeyCredParams";

    @dza
    private static final String JSON_KEY_CLIENT_EXTENSION_RESULTS = "clientExtensionResults";

    @dza
    private static final String JSON_KEY_RK = "rk";

    @dza
    private static final String JSON_KEY_CRED_PROPS = "credProps";

    @dza
    private static final LinkedHashMap<ErrorCode, qc4> orderedErrorCodeToExceptions = pg9.linkedMapOf(rtg.to(ErrorCode.UNKNOWN_ERR, new i2h()), rtg.to(ErrorCode.ABORT_ERR, new k()), rtg.to(ErrorCode.ATTESTATION_NOT_PRIVATE_ERR, new hza()), rtg.to(ErrorCode.CONSTRAINT_ERR, new eu2()), rtg.to(ErrorCode.DATA_ERR, new kf3()), rtg.to(ErrorCode.INVALID_STATE_ERR, new l18()), rtg.to(ErrorCode.ENCODING_ERR, new kt4()), rtg.to(ErrorCode.NETWORK_ERR, new pua()), rtg.to(ErrorCode.NOT_ALLOWED_ERR, new xya()), rtg.to(ErrorCode.NOT_SUPPORTED_ERR, new jza()), rtg.to(ErrorCode.SECURITY_ERR, new ibe()), rtg.to(ErrorCode.TIMEOUT_ERR, new ncg()));

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private final byte[] getChallenge(JSONObject jSONObject) throws JSONException {
            String strOptString = jSONObject.optString(getJSON_KEY_CHALLENGE$credentials_play_services_auth_release(), "");
            t08.checkNotNullExpressionValue(strOptString, "challengeB64");
            if (strOptString.length() != 0) {
                return b64Decode(strOptString);
            }
            throw new JSONException("Challenge not found in request or is unexpectedly empty");
        }

        public final void addAuthenticatorAttestationResponse$credentials_play_services_auth_release(@dza byte[] bArr, @dza byte[] bArr2, @dza String[] strArr, @dza JSONObject jSONObject) throws JSONException {
            t08.checkNotNullParameter(bArr, "clientDataJSON");
            t08.checkNotNullParameter(bArr2, "attestationObject");
            t08.checkNotNullParameter(strArr, "transportArray");
            t08.checkNotNullParameter(jSONObject, "json");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(getJSON_KEY_CLIENT_DATA$credentials_play_services_auth_release(), b64Encode(bArr));
            jSONObject2.put(getJSON_KEY_ATTESTATION_OBJ$credentials_play_services_auth_release(), b64Encode(bArr2));
            jSONObject2.put(getJSON_KEY_TRANSPORTS$credentials_play_services_auth_release(), new JSONArray(strArr));
            jSONObject.put(getJSON_KEY_RESPONSE$credentials_play_services_auth_release(), jSONObject2);
        }

        @dza
        public final byte[] b64Decode(@dza String str) {
            t08.checkNotNullParameter(str, "str");
            byte[] bArrDecode = Base64.decode(str, 11);
            t08.checkNotNullExpressionValue(bArrDecode, "decode(str, FLAGS)");
            return bArrDecode;
        }

        @dza
        public final String b64Encode(@dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "data");
            String strEncodeToString = Base64.encodeToString(bArr, 11);
            t08.checkNotNullExpressionValue(strEncodeToString, "encodeToString(data, FLAGS)");
            return strEncodeToString;
        }

        @dza
        public final or6 beginSignInPublicKeyCredentialResponseContainsError$credentials_play_services_auth_release(@dza ErrorCode errorCode, @k1b String str) {
            t08.checkNotNullParameter(errorCode, ax4.e);
            qc4 qc4Var = getOrderedErrorCodeToExceptions$credentials_play_services_auth_release().get(errorCode);
            if (qc4Var != null) {
                return (errorCode == ErrorCode.CONSTRAINT_ERR && str != null && zlf.contains$default((CharSequence) str, (CharSequence) "Unable to get sync account", false, 2, (Object) null)) ? new mr6("Passkey retrieval was cancelled by the user.") : new ms6(qc4Var, str);
            }
            return new ms6(new i2h(), "unknown fido gms exception - " + str);
        }

        public final boolean checkAlgSupported(int i) {
            try {
                COSEAlgorithmIdentifier.fromCoseValue(i);
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }

        @lb8
        @dza
        public final PublicKeyCredentialCreationOptions convert(@dza x53 x53Var) {
            t08.checkNotNullParameter(x53Var, "request");
            return convertJSON$credentials_play_services_auth_release(new JSONObject(x53Var.getRequestJson()));
        }

        @dza
        public final PublicKeyCredentialCreationOptions convertJSON$credentials_play_services_auth_release(@dza JSONObject jSONObject) throws JSONException, v53 {
            t08.checkNotNullParameter(jSONObject, "json");
            PublicKeyCredentialCreationOptions.Builder builder = new PublicKeyCredentialCreationOptions.Builder();
            parseRequiredChallengeAndUser$credentials_play_services_auth_release(jSONObject, builder);
            parseRequiredRpAndParams$credentials_play_services_auth_release(jSONObject, builder);
            parseOptionalWithRequiredDefaultsAttestationAndExcludeCredentials$credentials_play_services_auth_release(jSONObject, builder);
            parseOptionalTimeout$credentials_play_services_auth_release(jSONObject, builder);
            parseOptionalAuthenticatorSelection$credentials_play_services_auth_release(jSONObject, builder);
            parseOptionalExtensions$credentials_play_services_auth_release(jSONObject, builder);
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptionsBuild = builder.build();
            t08.checkNotNullExpressionValue(publicKeyCredentialCreationOptionsBuild, "builder.build()");
            return publicKeyCredentialCreationOptionsBuild;
        }

        @dza
        public final BeginSignInRequest.PasskeyJsonRequestOptions convertToPlayAuthPasskeyJsonRequest(@dza os6 os6Var) {
            t08.checkNotNullParameter(os6Var, "option");
            BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptionsBuild = new BeginSignInRequest.PasskeyJsonRequestOptions.Builder().setSupported(true).setRequestJson(os6Var.getRequestJson()).build();
            t08.checkNotNullExpressionValue(passkeyJsonRequestOptionsBuild, "Builder()\n        .setSu…estJson)\n        .build()");
            return passkeyJsonRequestOptionsBuild;
        }

        @qz3(message = "Upgrade GMS version so 'convertToPlayAuthPasskeyJsonRequest' is used")
        @dza
        public final BeginSignInRequest.PasskeysRequestOptions convertToPlayAuthPasskeyRequest(@dza os6 os6Var) throws JSONException {
            t08.checkNotNullParameter(os6Var, "option");
            JSONObject jSONObject = new JSONObject(os6Var.getRequestJson());
            String strOptString = jSONObject.optString(getJSON_KEY_RPID$credentials_play_services_auth_release(), "");
            t08.checkNotNullExpressionValue(strOptString, "rpId");
            if (strOptString.length() == 0) {
                throw new JSONException("GetPublicKeyCredentialOption - rpId not specified in the request or is unexpectedly empty");
            }
            BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptionsBuild = new BeginSignInRequest.PasskeysRequestOptions.Builder().setSupported(true).setRpId(strOptString).setChallenge(getChallenge(jSONObject)).build();
            t08.checkNotNullExpressionValue(passkeysRequestOptionsBuild, "Builder()\n        .setSu…allenge)\n        .build()");
            return passkeysRequestOptionsBuild;
        }

        @dza
        public final String getJSON_KEY_ALG$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ALG;
        }

        @dza
        public final String getJSON_KEY_APPID$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_APPID;
        }

        @dza
        public final String getJSON_KEY_ATTESTATION$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ATTESTATION;
        }

        @dza
        public final String getJSON_KEY_ATTESTATION_OBJ$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ATTESTATION_OBJ;
        }

        @dza
        public final String getJSON_KEY_AUTH_ATTACHMENT$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_AUTH_ATTACHMENT;
        }

        @dza
        public final String getJSON_KEY_AUTH_DATA$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_AUTH_DATA;
        }

        @dza
        public final String getJSON_KEY_AUTH_SELECTION$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_AUTH_SELECTION;
        }

        @dza
        public final String getJSON_KEY_CHALLENGE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_CHALLENGE;
        }

        @dza
        public final String getJSON_KEY_CLIENT_DATA$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_CLIENT_DATA;
        }

        @dza
        public final String getJSON_KEY_CLIENT_EXTENSION_RESULTS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_CLIENT_EXTENSION_RESULTS;
        }

        @dza
        public final String getJSON_KEY_CRED_PROPS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_CRED_PROPS;
        }

        @dza
        public final String getJSON_KEY_DISPLAY_NAME$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_DISPLAY_NAME;
        }

        @dza
        public final String getJSON_KEY_EXCLUDE_CREDENTIALS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_EXCLUDE_CREDENTIALS;
        }

        @dza
        public final String getJSON_KEY_EXTENSTIONS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_EXTENSTIONS;
        }

        @dza
        public final String getJSON_KEY_ICON$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ICON;
        }

        @dza
        public final String getJSON_KEY_ID$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_ID;
        }

        @dza
        public final String getJSON_KEY_KEY_PROTECTION_TYPE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_KEY_PROTECTION_TYPE;
        }

        @dza
        public final String getJSON_KEY_MATCHER_PROTECTION_TYPE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_MATCHER_PROTECTION_TYPE;
        }

        @dza
        public final String getJSON_KEY_NAME$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_NAME;
        }

        @dza
        public final String getJSON_KEY_PUB_KEY_CRED_PARAMS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_PUB_KEY_CRED_PARAMS;
        }

        @dza
        public final String getJSON_KEY_RAW_ID$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RAW_ID;
        }

        @dza
        public final String getJSON_KEY_REQUIRE_RES_KEY$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_REQUIRE_RES_KEY;
        }

        @dza
        public final String getJSON_KEY_RESPONSE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RESPONSE;
        }

        @dza
        public final String getJSON_KEY_RES_KEY$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RES_KEY;
        }

        @dza
        public final String getJSON_KEY_RK$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RK;
        }

        @dza
        public final String getJSON_KEY_RP$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RP;
        }

        @dza
        public final String getJSON_KEY_RPID$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_RPID;
        }

        @dza
        public final String getJSON_KEY_SIGNATURE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_SIGNATURE;
        }

        @dza
        public final String getJSON_KEY_THIRD_PARTY_PAYMENT$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_THIRD_PARTY_PAYMENT;
        }

        @dza
        public final String getJSON_KEY_TIMEOUT$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_TIMEOUT;
        }

        @dza
        public final String getJSON_KEY_TRANSPORTS$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_TRANSPORTS;
        }

        @dza
        public final String getJSON_KEY_TYPE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_TYPE;
        }

        @dza
        public final String getJSON_KEY_USER$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_USER;
        }

        @dza
        public final String getJSON_KEY_USER_HANDLE$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_USER_HANDLE;
        }

        @dza
        public final String getJSON_KEY_USER_VERIFICATION_METHOD$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.JSON_KEY_USER_VERIFICATION_METHOD;
        }

        @dza
        public final LinkedHashMap<ErrorCode, qc4> getOrderedErrorCodeToExceptions$credentials_play_services_auth_release() {
            return PublicKeyCredentialControllerUtility.orderedErrorCodeToExceptions;
        }

        public final void parseOptionalAuthenticatorSelection$credentials_play_services_auth_release(@dza JSONObject jSONObject, @dza PublicKeyCredentialCreationOptions.Builder builder) throws JSONException {
            t08.checkNotNullParameter(jSONObject, "json");
            t08.checkNotNullParameter(builder, "builder");
            if (jSONObject.has(getJSON_KEY_AUTH_SELECTION$credentials_play_services_auth_release())) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(getJSON_KEY_AUTH_SELECTION$credentials_play_services_auth_release());
                AuthenticatorSelectionCriteria.Builder builder2 = new AuthenticatorSelectionCriteria.Builder();
                boolean zOptBoolean = jSONObject2.optBoolean(getJSON_KEY_REQUIRE_RES_KEY$credentials_play_services_auth_release(), false);
                String strOptString = jSONObject2.optString(getJSON_KEY_RES_KEY$credentials_play_services_auth_release(), "");
                t08.checkNotNullExpressionValue(strOptString, "residentKey");
                builder2.setRequireResidentKey(Boolean.valueOf(zOptBoolean)).setResidentKeyRequirement(strOptString.length() > 0 ? ResidentKeyRequirement.fromString(strOptString) : null);
                String strOptString2 = jSONObject2.optString(getJSON_KEY_AUTH_ATTACHMENT$credentials_play_services_auth_release(), "");
                t08.checkNotNullExpressionValue(strOptString2, "authenticatorAttachmentString");
                if (strOptString2.length() > 0) {
                    builder2.setAttachment(Attachment.fromString(strOptString2));
                }
                builder.setAuthenticatorSelection(builder2.build());
            }
        }

        public final void parseOptionalExtensions$credentials_play_services_auth_release(@dza JSONObject jSONObject, @dza PublicKeyCredentialCreationOptions.Builder builder) throws JSONException {
            t08.checkNotNullParameter(jSONObject, "json");
            t08.checkNotNullParameter(builder, "builder");
            if (jSONObject.has(getJSON_KEY_EXTENSTIONS$credentials_play_services_auth_release())) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(getJSON_KEY_EXTENSTIONS$credentials_play_services_auth_release());
                AuthenticationExtensions.Builder builder2 = new AuthenticationExtensions.Builder();
                String strOptString = jSONObject2.optString(getJSON_KEY_APPID$credentials_play_services_auth_release(), "");
                t08.checkNotNullExpressionValue(strOptString, "appIdExtension");
                if (strOptString.length() > 0) {
                    builder2.setFido2Extension(new FidoAppIdExtension(strOptString));
                }
                if (jSONObject2.optBoolean(getJSON_KEY_THIRD_PARTY_PAYMENT$credentials_play_services_auth_release(), false)) {
                    builder2.setGoogleThirdPartyPaymentExtension(new GoogleThirdPartyPaymentExtension(true));
                }
                if (jSONObject2.optBoolean("uvm", false)) {
                    builder2.setUserVerificationMethodExtension(new UserVerificationMethodExtension(true));
                }
                builder.setAuthenticationExtensions(builder2.build());
            }
        }

        public final void parseOptionalTimeout$credentials_play_services_auth_release(@dza JSONObject jSONObject, @dza PublicKeyCredentialCreationOptions.Builder builder) {
            t08.checkNotNullParameter(jSONObject, "json");
            t08.checkNotNullParameter(builder, "builder");
            if (jSONObject.has(getJSON_KEY_TIMEOUT$credentials_play_services_auth_release())) {
                builder.setTimeoutSeconds(Double.valueOf(jSONObject.getLong(getJSON_KEY_TIMEOUT$credentials_play_services_auth_release()) / ((double) 1000)));
            }
        }

        public final void parseOptionalWithRequiredDefaultsAttestationAndExcludeCredentials$credentials_play_services_auth_release(@dza JSONObject jSONObject, @dza PublicKeyCredentialCreationOptions.Builder builder) throws JSONException, v53 {
            ArrayList arrayList;
            t08.checkNotNullParameter(jSONObject, "json");
            t08.checkNotNullParameter(builder, "builder");
            ArrayList arrayList2 = new ArrayList();
            if (jSONObject.has(getJSON_KEY_EXCLUDE_CREDENTIALS$credentials_play_services_auth_release())) {
                JSONArray jSONArray = jSONObject.getJSONArray(getJSON_KEY_EXCLUDE_CREDENTIALS$credentials_play_services_auth_release());
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    String string = jSONObject2.getString(getJSON_KEY_ID$credentials_play_services_auth_release());
                    t08.checkNotNullExpressionValue(string, "descriptorJSON.getString(JSON_KEY_ID)");
                    byte[] bArrB64Decode = b64Decode(string);
                    String string2 = jSONObject2.getString(getJSON_KEY_TYPE$credentials_play_services_auth_release());
                    t08.checkNotNullExpressionValue(string2, "descriptorType");
                    if (string2.length() == 0) {
                        throw new JSONException("PublicKeyCredentialDescriptor type value is not found or unexpectedly empty");
                    }
                    if (bArrB64Decode.length == 0) {
                        throw new JSONException("PublicKeyCredentialDescriptor id value is not found or unexpectedly empty");
                    }
                    if (jSONObject2.has(getJSON_KEY_TRANSPORTS$credentials_play_services_auth_release())) {
                        arrayList = new ArrayList();
                        JSONArray jSONArray2 = jSONObject2.getJSONArray(getJSON_KEY_TRANSPORTS$credentials_play_services_auth_release());
                        int length2 = jSONArray2.length();
                        for (int i2 = 0; i2 < length2; i2++) {
                            try {
                                Transport transportFromString = Transport.fromString(jSONArray2.getString(i2));
                                t08.checkNotNullExpressionValue(transportFromString, "fromString(descriptorTransports.getString(j))");
                                arrayList.add(transportFromString);
                            } catch (Transport.UnsupportedTransportException e) {
                                throw new v53(new kt4(), e.getMessage());
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    arrayList2.add(new PublicKeyCredentialDescriptor(string2, bArrB64Decode, arrayList));
                }
            }
            builder.setExcludeList(arrayList2);
            String strOptString = jSONObject.optString(getJSON_KEY_ATTESTATION$credentials_play_services_auth_release(), "none");
            t08.checkNotNullExpressionValue(strOptString, "attestationString");
            builder.setAttestationConveyancePreference(AttestationConveyancePreference.fromString(strOptString.length() != 0 ? strOptString : "none"));
        }

        public final void parseRequiredChallengeAndUser$credentials_play_services_auth_release(@dza JSONObject jSONObject, @dza PublicKeyCredentialCreationOptions.Builder builder) throws JSONException {
            t08.checkNotNullParameter(jSONObject, "json");
            t08.checkNotNullParameter(builder, "builder");
            builder.setChallenge(getChallenge(jSONObject));
            JSONObject jSONObject2 = jSONObject.getJSONObject(getJSON_KEY_USER$credentials_play_services_auth_release());
            String string = jSONObject2.getString(getJSON_KEY_ID$credentials_play_services_auth_release());
            t08.checkNotNullExpressionValue(string, "user.getString(JSON_KEY_ID)");
            byte[] bArrB64Decode = b64Decode(string);
            String string2 = jSONObject2.getString(getJSON_KEY_NAME$credentials_play_services_auth_release());
            String string3 = jSONObject2.getString(getJSON_KEY_DISPLAY_NAME$credentials_play_services_auth_release());
            String strOptString = jSONObject2.optString(getJSON_KEY_ICON$credentials_play_services_auth_release(), "");
            t08.checkNotNullExpressionValue(string3, FileProvider.Y);
            if (string3.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing displayName or they are unexpectedly empty");
            }
            if (bArrB64Decode.length == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user id or they are unexpectedly empty");
            }
            t08.checkNotNullExpressionValue(string2, "userName");
            if (string2.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions UserEntity missing user name or they are unexpectedly empty");
            }
            builder.setUser(new PublicKeyCredentialUserEntity(bArrB64Decode, string2, strOptString, string3));
        }

        public final void parseRequiredRpAndParams$credentials_play_services_auth_release(@dza JSONObject jSONObject, @dza PublicKeyCredentialCreationOptions.Builder builder) throws JSONException {
            t08.checkNotNullParameter(jSONObject, "json");
            t08.checkNotNullParameter(builder, "builder");
            JSONObject jSONObject2 = jSONObject.getJSONObject(getJSON_KEY_RP$credentials_play_services_auth_release());
            String string = jSONObject2.getString(getJSON_KEY_ID$credentials_play_services_auth_release());
            String strOptString = jSONObject2.optString(getJSON_KEY_NAME$credentials_play_services_auth_release(), "");
            String strOptString2 = jSONObject2.optString(getJSON_KEY_ICON$credentials_play_services_auth_release(), "");
            t08.checkNotNull(strOptString2);
            if (strOptString2.length() == 0) {
                strOptString2 = null;
            }
            t08.checkNotNullExpressionValue(strOptString, "rpName");
            if (strOptString.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions rp name is missing or unexpectedly empty");
            }
            t08.checkNotNullExpressionValue(string, "rpId");
            if (string.length() == 0) {
                throw new JSONException("PublicKeyCredentialCreationOptions rp ID is missing or unexpectedly empty");
            }
            builder.setRp(new PublicKeyCredentialRpEntity(string, strOptString, strOptString2));
            JSONArray jSONArray = jSONObject.getJSONArray(getJSON_KEY_PUB_KEY_CRED_PARAMS$credentials_play_services_auth_release());
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                int i2 = (int) jSONObject3.getLong(getJSON_KEY_ALG$credentials_play_services_auth_release());
                String strOptString3 = jSONObject3.optString(getJSON_KEY_TYPE$credentials_play_services_auth_release(), "");
                t08.checkNotNullExpressionValue(strOptString3, "typeParam");
                if (strOptString3.length() == 0) {
                    throw new JSONException("PublicKeyCredentialCreationOptions PublicKeyCredentialParameter type missing or unexpectedly empty");
                }
                if (checkAlgSupported(i2)) {
                    arrayList.add(new PublicKeyCredentialParameters(strOptString3, i2));
                }
            }
            builder.setParameters(arrayList);
        }

        @k1b
        public final f53 publicKeyCredentialResponseContainsError(@dza PublicKeyCredential publicKeyCredential) {
            t08.checkNotNullParameter(publicKeyCredential, "cred");
            AuthenticatorResponse response = publicKeyCredential.getResponse();
            t08.checkNotNullExpressionValue(response, "cred.response");
            if (!(response instanceof AuthenticatorErrorResponse)) {
                return null;
            }
            AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) response;
            ErrorCode errorCode = authenticatorErrorResponse.getErrorCode();
            t08.checkNotNullExpressionValue(errorCode, "authenticatorResponse.errorCode");
            qc4 qc4Var = getOrderedErrorCodeToExceptions$credentials_play_services_auth_release().get(errorCode);
            String errorMessage = authenticatorErrorResponse.getErrorMessage();
            if (qc4Var != null) {
                return (errorCode == ErrorCode.CONSTRAINT_ERR && errorMessage != null && zlf.contains$default((CharSequence) errorMessage, (CharSequence) "Unable to get sync account", false, 2, (Object) null)) ? new d53("Passkey registration was cancelled by the user.") : new v53(qc4Var, errorMessage);
            }
            return new v53(new i2h(), "unknown fido gms exception - " + errorMessage);
        }

        @dza
        public final String toAssertPasskeyResponse(@dza SignInCredential signInCredential) throws or6 {
            t08.checkNotNullParameter(signInCredential, "cred");
            JSONObject jSONObject = new JSONObject();
            PublicKeyCredential publicKeyCredential = signInCredential.getPublicKeyCredential();
            AuthenticatorResponse response = publicKeyCredential != null ? publicKeyCredential.getResponse() : null;
            t08.checkNotNull(response);
            if (response instanceof AuthenticatorErrorResponse) {
                AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) response;
                ErrorCode errorCode = authenticatorErrorResponse.getErrorCode();
                t08.checkNotNullExpressionValue(errorCode, "authenticatorResponse.errorCode");
                throw beginSignInPublicKeyCredentialResponseContainsError$credentials_play_services_auth_release(errorCode, authenticatorErrorResponse.getErrorMessage());
            }
            if (!(response instanceof AuthenticatorAssertionResponse)) {
                Log.e(PublicKeyCredentialControllerUtility.TAG, "AuthenticatorResponse expected assertion response but got: " + response.getClass().getName());
                String string = jSONObject.toString();
                t08.checkNotNullExpressionValue(string, "json.toString()");
                return string;
            }
            try {
                String json = publicKeyCredential.toJson();
                t08.checkNotNullExpressionValue(json, "publicKeyCred.toJson()");
                return json;
            } catch (Throwable th) {
                throw new tr6("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage());
            }
        }

        private Companion() {
        }
    }

    @lb8
    @dza
    public static final PublicKeyCredentialCreationOptions convert(@dza x53 x53Var) {
        return Companion.convert(x53Var);
    }
}
