package defpackage;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.credentials.R;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
public final class pj6 {

    @dza
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @smd(23)
        @dza
        @fpd({fpd.a.LIBRARY})
        @lb8
        public final Bundle getFinalCreateCredentialData(@dza j53 j53Var, @dza Context context) {
            int i;
            t08.checkNotNullParameter(j53Var, "request");
            t08.checkNotNullParameter(context, "context");
            Bundle credentialData = j53Var.getCredentialData();
            Bundle bundle = j53Var.getDisplayInfo().toBundle();
            if (j53Var instanceof t53) {
                i = R.drawable.ic_password;
            } else {
                i = j53Var instanceof x53 ? R.drawable.ic_passkey : R.drawable.ic_other_sign_in;
            }
            bundle.putParcelable(j53.b.i, Icon.createWithResource(context, i));
            credentialData.putBundle(j53.b.f, bundle);
            return credentialData;
        }

        private a() {
        }
    }

    @smd(23)
    @dza
    @fpd({fpd.a.LIBRARY})
    @lb8
    public static final Bundle getFinalCreateCredentialData(@dza j53 j53Var, @dza Context context) {
        return a.getFinalCreateCredentialData(j53Var, context);
    }
}
