package defpackage;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.watchfun.voicenotes.CommonWebViewActivity;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nAuthenticationAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthenticationAction.kt\nandroidx/credentials/provider/AuthenticationAction\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
public final class lg0 {

    @dza
    public static final b c = new b(null);

    @dza
    public static final String d = "AuthenticationAction";
    public static final int e = 0;

    @dza
    public static final String f = "AuthenticationAction";

    @dza
    public static final String g = "androidx.credentials.provider.authenticationAction.SLICE_HINT_TITLE";

    @dza
    public static final String h = "androidx.credentials.provider.authenticationAction.SLICE_HINT_PENDING_INTENT";

    @dza
    public final CharSequence a;

    @dza
    public final PendingIntent b;

    public static final class a {

        @dza
        public final CharSequence a;

        @dza
        public final PendingIntent b;

        public a(@dza CharSequence charSequence, @dza PendingIntent pendingIntent) {
            t08.checkNotNullParameter(charSequence, CommonWebViewActivity.N);
            t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
            this.a = charSequence;
            this.b = pendingIntent;
        }

        @dza
        public final lg0 build() {
            return new lg0(this.a, this.b);
        }
    }

    @p9f({"SMAP\nAuthenticationAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AuthenticationAction.kt\nandroidx/credentials/provider/AuthenticationAction$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1855#2,2:162\n*S KotlinDebug\n*F\n+ 1 AuthenticationAction.kt\nandroidx/credentials/provider/AuthenticationAction$Companion\n*L\n145#1:162,2\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @smd(28)
        @fpd({fpd.a.LIBRARY})
        @k1b
        @lb8
        @nrf({"WrongConstant"})
        public final lg0 fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            List items = slice.getItems();
            t08.checkNotNullExpressionValue(items, "slice.items");
            Iterator it = items.iterator();
            CharSequence text = null;
            PendingIntent action = null;
            while (it.hasNext()) {
                SliceItem sliceItemA = a8.a(it.next());
                if (sliceItemA.hasHint(lg0.h)) {
                    action = sliceItemA.getAction();
                } else if (sliceItemA.hasHint(lg0.g)) {
                    text = sliceItemA.getText();
                }
            }
            try {
                t08.checkNotNull(text);
                t08.checkNotNull(action);
                return new lg0(text, action);
            } catch (Exception e) {
                Log.i("AuthenticationAction", "fromSlice failed with: " + e.getMessage());
                return null;
            }
        }

        @smd(28)
        @dza
        @fpd({fpd.a.LIBRARY})
        @lb8
        public final Slice toSlice(@dza lg0 lg0Var) {
            t08.checkNotNullParameter(lg0Var, "authenticationAction");
            CharSequence title = lg0Var.getTitle();
            PendingIntent pendingIntent = lg0Var.getPendingIntent();
            y7.a();
            Uri uri = Uri.EMPTY;
            z7.a();
            Slice.Builder builderA = w7.a(uri, i8.a("AuthenticationAction", 0));
            builderA.addAction(pendingIntent, x7.a(builderA).addHints(Collections.singletonList(lg0.h)).build(), null).addText(title, null, s82.listOf(lg0.g));
            Slice sliceBuild = builderA.build();
            t08.checkNotNullExpressionValue(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }

        private b() {
        }
    }

    public lg0(@dza CharSequence charSequence, @dza PendingIntent pendingIntent) {
        t08.checkNotNullParameter(charSequence, CommonWebViewActivity.N);
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        this.a = charSequence;
        this.b = pendingIntent;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("title must not be empty");
        }
    }

    @smd(28)
    @fpd({fpd.a.LIBRARY})
    @k1b
    @lb8
    @nrf({"WrongConstant"})
    public static final lg0 fromSlice(@dza Slice slice) {
        return c.fromSlice(slice);
    }

    @smd(28)
    @dza
    @fpd({fpd.a.LIBRARY})
    @lb8
    public static final Slice toSlice(@dza lg0 lg0Var) {
        return c.toSlice(lg0Var);
    }

    @dza
    public final PendingIntent getPendingIntent() {
        return this.b;
    }

    @dza
    public final CharSequence getTitle() {
        return this.a;
    }
}
