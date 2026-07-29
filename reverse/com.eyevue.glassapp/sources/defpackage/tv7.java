package defpackage;

import android.content.Intent;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialResponse;
import android.service.credentials.BeginGetCredentialResponse;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "IntentHandlerConverters")
@nrf({"ClassVerificationFailure"})
public final class tv7 {
    @smd(34)
    @k1b
    public static final ow0 getBeginGetResponse(@dza Intent intent) {
        BeginGetCredentialResponse beginGetCredentialResponseA;
        t08.checkNotNullParameter(intent, "<this>");
        if (intent.hasExtra("android.service.credentials.extra.BEGIN_GET_CREDENTIAL_RESPONSE") && (beginGetCredentialResponseA = pv7.a(intent.getParcelableExtra("android.service.credentials.extra.BEGIN_GET_CREDENTIAL_RESPONSE", ov7.a()))) != null) {
            return zx0.a.convertToJetpackResponse(beginGetCredentialResponseA);
        }
        return null;
    }

    @smd(34)
    @k1b
    public static final CreateCredentialResponse getCreateCredentialCredentialResponse(@dza Intent intent) {
        t08.checkNotNullParameter(intent, "<this>");
        if (intent.hasExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE")) {
            return a83.a(intent.getParcelableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_RESPONSE", sv7.a()));
        }
        return null;
    }

    @smd(34)
    @k1b
    public static final CreateCredentialException getCreateCredentialException(@dza Intent intent) {
        t08.checkNotNullParameter(intent, "<this>");
        if (intent.hasExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION")) {
            return y73.a(intent.getParcelableExtra("android.service.credentials.extra.CREATE_CREDENTIAL_EXCEPTION", qv7.a()));
        }
        return null;
    }

    @smd(34)
    @k1b
    public static final GetCredentialException getGetCredentialException(@dza Intent intent) {
        t08.checkNotNullParameter(intent, "<this>");
        if (intent.hasExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION")) {
            return c83.a(intent.getParcelableExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION", rv7.a()));
        }
        return null;
    }

    @smd(34)
    @k1b
    public static final GetCredentialResponse getGetCredentialResponse(@dza Intent intent) {
        t08.checkNotNullParameter(intent, "<this>");
        if (intent.hasExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE")) {
            return b83.a(intent.getParcelableExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE", mv7.a()));
        }
        return null;
    }
}
