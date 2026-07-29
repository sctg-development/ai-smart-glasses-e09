package androidx.credentials.playservices.controllers;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.ResultReceiver;
import defpackage.d53;
import defpackage.dza;
import defpackage.f53;
import defpackage.g53;
import defpackage.k1b;
import defpackage.kwa;
import defpackage.l53;
import defpackage.lb8;
import defpackage.mr6;
import defpackage.oo3;
import defpackage.or6;
import defpackage.pr6;
import defpackage.t08;
import defpackage.tr6;
import defpackage.vne;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class CredentialProviderBaseController {

    @dza
    public static final String ACTIVITY_REQUEST_CODE_TAG = "ACTIVITY_REQUEST_CODE";

    @dza
    public static final String BEGIN_SIGN_IN_TAG = "BEGIN_SIGN_IN";

    @dza
    public static final String CREATE_CANCELED = "CREATE_CANCELED";

    @dza
    public static final String CREATE_INTERRUPTED = "CREATE_INTERRUPTED";

    @dza
    public static final String CREATE_PASSWORD_TAG = "CREATE_PASSWORD";

    @dza
    public static final String CREATE_PUBLIC_KEY_CREDENTIAL_TAG = "CREATE_PUBLIC_KEY_CREDENTIAL";

    @dza
    public static final String CREATE_UNKNOWN = "CREATE_UNKNOWN";

    @dza
    public static final String EXCEPTION_MESSAGE_TAG = "EXCEPTION_MESSAGE";

    @dza
    public static final String EXCEPTION_TYPE_TAG = "EXCEPTION_TYPE";

    @dza
    public static final String FAILURE_RESPONSE_TAG = "FAILURE_RESPONSE";

    @dza
    public static final String GET_CANCELED = "GET_CANCELED_TAG";

    @dza
    public static final String GET_INTERRUPTED = "GET_INTERRUPTED";

    @dza
    public static final String GET_NO_CREDENTIALS = "GET_NO_CREDENTIALS";

    @dza
    public static final String GET_UNKNOWN = "GET_UNKNOWN";

    @dza
    public static final String REQUEST_TAG = "REQUEST_TYPE";

    @dza
    public static final String RESULT_DATA_TAG = "RESULT_DATA";

    @dza
    public static final String RESULT_RECEIVER_TAG = "RESULT_RECEIVER";

    @dza
    public static final String SIGN_IN_INTENT_TAG = "SIGN_IN_INTENT";

    @dza
    public static final String TYPE_TAG = "TYPE";

    @dza
    private final Context context;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final Set<Integer> retryables = vne.setOf((Object[]) new Integer[]{7, 20});
    private static final int CONTROLLER_REQUEST_CODE = 1;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        public static /* synthetic */ void getCONTROLLER_REQUEST_CODE$annotations() {
        }

        @dza
        public final f53 createCredentialExceptionTypeToException$credentials_play_services_auth_release(@k1b String str, @k1b String str2) {
            if (t08.areEqual(str, CredentialProviderBaseController.CREATE_CANCELED)) {
                return new d53(str2);
            }
            return t08.areEqual(str, CredentialProviderBaseController.CREATE_INTERRUPTED) ? new g53(str2) : new l53(str2);
        }

        public final int getCONTROLLER_REQUEST_CODE() {
            return CredentialProviderBaseController.CONTROLLER_REQUEST_CODE;
        }

        @dza
        public final or6 getCredentialExceptionTypeToException$credentials_play_services_auth_release(@k1b String str, @k1b String str2) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1567968963) {
                    if (iHashCode != -154594663) {
                        if (iHashCode == 1996705159 && str.equals(CredentialProviderBaseController.GET_NO_CREDENTIALS)) {
                            return new kwa(str2);
                        }
                    } else if (str.equals(CredentialProviderBaseController.GET_INTERRUPTED)) {
                        return new pr6(str2);
                    }
                } else if (str.equals(CredentialProviderBaseController.GET_CANCELED)) {
                    return new mr6(str2);
                }
            }
            return new tr6(str2);
        }

        @dza
        public final Set<Integer> getRetryables() {
            return CredentialProviderBaseController.retryables;
        }

        private Companion() {
        }
    }

    public CredentialProviderBaseController(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static final int getCONTROLLER_REQUEST_CODE() {
        return Companion.getCONTROLLER_REQUEST_CODE();
    }

    public final void generateHiddenActivityIntent(@dza ResultReceiver resultReceiver, @dza Intent intent, @dza String str) {
        t08.checkNotNullParameter(resultReceiver, "resultReceiver");
        t08.checkNotNullParameter(intent, "hiddenIntent");
        t08.checkNotNullParameter(str, "typeTag");
        intent.putExtra("TYPE", str);
        intent.putExtra(ACTIVITY_REQUEST_CODE_TAG, CONTROLLER_REQUEST_CODE);
        intent.putExtra(RESULT_RECEIVER_TAG, toIpcFriendlyResultReceiver(resultReceiver));
        intent.setFlags(65536);
    }

    @k1b
    public final <T extends ResultReceiver> ResultReceiver toIpcFriendlyResultReceiver(T t) {
        Parcel parcelObtain = Parcel.obtain();
        t08.checkNotNullExpressionValue(parcelObtain, "obtain()");
        t08.checkNotNull(t);
        t.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        ResultReceiver resultReceiver = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcelObtain);
        parcelObtain.recycle();
        return resultReceiver;
    }
}
