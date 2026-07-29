package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"PrivateConstructorForUtilityClass"})
public final class tq7 {
    public static final String a = "InputConnectionCompat";
    public static final String b = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
    public static final String c = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
    public static final String d = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    public static final String e = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    public static final String f = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    public static final String g = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    public static final String h = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    public static final String i = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    public static final String j = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    public static final String k = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    public static final String l = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    public static final String m = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    public static final String n = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    public static final String o = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    public static final int p = 1;
    public static final String q = "androidx.core.view.extra.INPUT_CONTENT_INFO";

    public class a extends InputConnectionWrapper {
        public final /* synthetic */ d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InputConnection inputConnection, boolean z, d dVar) {
            super(inputConnection, z);
            this.a = dVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
            if (this.a.onCommitContent(uq7.wrap(inputContentInfo), i, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i, bundle);
        }
    }

    public class b extends InputConnectionWrapper {
        public final /* synthetic */ d a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InputConnection inputConnection, boolean z, d dVar) {
            super(inputConnection, z);
            this.a = dVar;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (tq7.b(str, bundle, this.a)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    @smd(25)
    public static class c {
        private c() {
        }

        @la4
        public static boolean a(InputConnection inputConnection, InputContentInfo inputContentInfo, int i, Bundle bundle) {
            return inputConnection.commitContent(inputContentInfo, i, bundle);
        }
    }

    public interface d {
        boolean onCommitContent(@kya uq7 uq7Var, int i, @l1b Bundle bundle);
    }

    @Deprecated
    public tq7() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static boolean b(@l1b String str, @l1b Bundle bundle, @kya d dVar) throws Throwable {
        boolean z;
        ResultReceiver resultReceiver;
        boolean zOnCommitContent;
        ?? r0 = 0;
        r0 = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals(b, str)) {
            z = false;
        } else {
            if (!TextUtils.equals(c, str)) {
                return false;
            }
            z = true;
        }
        try {
            ResultReceiver resultReceiver2 = (ResultReceiver) bundle.getParcelable(z ? o : n);
            try {
                Uri uri = (Uri) bundle.getParcelable(z ? e : d);
                ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z ? g : f);
                Uri uri2 = (Uri) bundle.getParcelable(z ? i : h);
                int i2 = bundle.getInt(z ? m : l);
                Bundle bundle2 = (Bundle) bundle.getParcelable(z ? k : j);
                if (uri != null && clipDescription != null) {
                    zOnCommitContent = dVar.onCommitContent(new uq7(uri, clipDescription, uri2), i2, bundle2);
                }
                if (resultReceiver2 != 0) {
                    r0 = zOnCommitContent;
                    resultReceiver2.send(r0, null);
                }
                r0 = zOnCommitContent;
                return r0;
            } catch (Throwable th) {
                th = th;
                resultReceiver = resultReceiver2;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            resultReceiver = null;
        }
    }

    public static boolean commitContent(@kya InputConnection inputConnection, @kya EditorInfo editorInfo, @kya uq7 uq7Var, int i2, @l1b Bundle bundle) {
        return c.a(inputConnection, (InputContentInfo) uq7Var.unwrap(), i2, bundle);
    }

    @kya
    private static d createOnCommitContentListenerUsingPerformReceiveContent(@kya final View view) {
        fqc.checkNotNull(view);
        return new d() { // from class: sq7
            @Override // tq7.d
            public final boolean onCommitContent(uq7 uq7Var, int i2, Bundle bundle) {
                return tq7.lambda$createOnCommitContentListenerUsingPerformReceiveContent$0(view, uq7Var, i2, bundle);
            }
        };
    }

    @kya
    @Deprecated
    public static InputConnection createWrapper(@kya InputConnection inputConnection, @kya EditorInfo editorInfo, @kya d dVar) {
        w3b.requireNonNull(inputConnection, "inputConnection must be non-null");
        w3b.requireNonNull(editorInfo, "editorInfo must be non-null");
        w3b.requireNonNull(dVar, "onCommitContentListener must be non-null");
        return new a(inputConnection, false, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$createOnCommitContentListenerUsingPerformReceiveContent$0(View view, uq7 uq7Var, int i2, Bundle bundle) {
        if ((i2 & 1) != 0) {
            try {
                uq7Var.requestPermission();
                Parcelable parcelable = (Parcelable) uq7Var.unwrap();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable(q, parcelable);
            } catch (Exception e2) {
                Log.w(a, "Can't insert content from IME; requestPermission() failed", e2);
                return false;
            }
        }
        return vfh.performReceiveContent(view, new rv2.b(new ClipData(uq7Var.getDescription(), new ClipData.Item(uq7Var.getContentUri())), 2).setLinkUri(uq7Var.getLinkUri()).setExtras(bundle).build()) == null;
    }

    @kya
    public static InputConnection createWrapper(@kya View view, @kya InputConnection inputConnection, @kya EditorInfo editorInfo) {
        return createWrapper(inputConnection, editorInfo, createOnCommitContentListenerUsingPerformReceiveContent(view));
    }
}
