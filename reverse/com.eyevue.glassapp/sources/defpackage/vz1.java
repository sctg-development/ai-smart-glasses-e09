package defpackage;

import android.content.pm.SigningInfo;
import android.service.credentials.ClearCredentialStateRequest;

/* JADX INFO: loaded from: classes3.dex */
@smd(34)
@fpd({fpd.a.LIBRARY_GROUP})
public final class vz1 {

    @dza
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final d0d convertToJetpackRequest$credentials_release(@dza ClearCredentialStateRequest clearCredentialStateRequest) {
            t08.checkNotNullParameter(clearCredentialStateRequest, "request");
            String packageName = clearCredentialStateRequest.getCallingAppInfo().getPackageName();
            t08.checkNotNullExpressionValue(packageName, "request.callingAppInfo.packageName");
            SigningInfo signingInfo = clearCredentialStateRequest.getCallingAppInfo().getSigningInfo();
            t08.checkNotNullExpressionValue(signingInfo, "request.callingAppInfo.signingInfo");
            return new d0d(new bn1(packageName, signingInfo, clearCredentialStateRequest.getCallingAppInfo().getOrigin()));
        }

        private a() {
        }
    }
}
