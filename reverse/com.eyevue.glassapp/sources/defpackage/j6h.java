package defpackage;

import android.content.UriMatcher;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class j6h {
    private j6h() {
    }

    @kya
    public static uqc<Uri> asPredicate(@kya final UriMatcher uriMatcher) {
        return new uqc() { // from class: i6h
            @Override // defpackage.uqc
            public final boolean test(Object obj) {
                return j6h.lambda$asPredicate$0(uriMatcher, (Uri) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$asPredicate$0(UriMatcher uriMatcher, Uri uri) {
        return uriMatcher.match(uri) != -1;
    }
}
