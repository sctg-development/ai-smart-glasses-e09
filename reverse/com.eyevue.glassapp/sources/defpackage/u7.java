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
@p9f({"SMAP\nAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Action.kt\nandroidx/credentials/provider/Action\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class u7 {

    @dza
    public static final b d = new b(null);

    @dza
    public static final String e = "Action";
    public static final int f = 0;

    @dza
    public static final String g = "Action";

    @dza
    public static final String h = "androidx.credentials.provider.action.HINT_ACTION_TITLE";

    @dza
    public static final String i = "androidx.credentials.provider.action.HINT_ACTION_SUBTEXT";

    @dza
    public static final String j = "androidx.credentials.provider.action.SLICE_HINT_PENDING_INTENT";

    @dza
    public final CharSequence a;

    @dza
    public final PendingIntent b;

    @k1b
    public final CharSequence c;

    public static final class a {

        @dza
        public final CharSequence a;

        @dza
        public final PendingIntent b;

        @k1b
        public CharSequence c;

        public a(@dza CharSequence charSequence, @dza PendingIntent pendingIntent) {
            t08.checkNotNullParameter(charSequence, CommonWebViewActivity.N);
            t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
            this.a = charSequence;
            this.b = pendingIntent;
        }

        @dza
        public final u7 build() {
            return new u7(this.a, this.b, this.c);
        }

        @dza
        public final a setSubtitle(@k1b CharSequence charSequence) {
            this.c = charSequence;
            return this;
        }
    }

    @p9f({"SMAP\nAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Action.kt\nandroidx/credentials/provider/Action$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,196:1\n1855#2,2:197\n*S KotlinDebug\n*F\n+ 1 Action.kt\nandroidx/credentials/provider/Action$Companion\n*L\n177#1:197,2\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @smd(28)
        @fpd({fpd.a.LIBRARY})
        @k1b
        @lb8
        @nrf({"WrongConstant"})
        public final u7 fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            List items = slice.getItems();
            t08.checkNotNullExpressionValue(items, "slice.items");
            Iterator it = items.iterator();
            CharSequence text = "";
            PendingIntent action = null;
            CharSequence text2 = null;
            while (it.hasNext()) {
                SliceItem sliceItemA = a8.a(it.next());
                if (sliceItemA.hasHint(u7.h)) {
                    text = sliceItemA.getText();
                    t08.checkNotNullExpressionValue(text, "it.text");
                } else if (sliceItemA.hasHint(u7.i)) {
                    text2 = sliceItemA.getText();
                } else if (sliceItemA.hasHint(u7.j)) {
                    action = sliceItemA.getAction();
                }
            }
            try {
                t08.checkNotNull(action);
                return new u7(text, action, text2);
            } catch (Exception e) {
                Log.i("Action", "fromSlice failed with: " + e.getMessage());
                return null;
            }
        }

        @smd(28)
        @dza
        @fpd({fpd.a.LIBRARY})
        @lb8
        public final Slice toSlice(@dza u7 u7Var) {
            t08.checkNotNullParameter(u7Var, "action");
            CharSequence title = u7Var.getTitle();
            CharSequence subtitle = u7Var.getSubtitle();
            PendingIntent pendingIntent = u7Var.getPendingIntent();
            y7.a();
            Uri uri = Uri.EMPTY;
            z7.a();
            Slice.Builder builderAddText = w7.a(uri, i8.a("Action", 0)).addText(title, null, s82.listOf(u7.h)).addText(subtitle, null, s82.listOf(u7.i));
            builderAddText.addAction(pendingIntent, x7.a(builderAddText).addHints(Collections.singletonList(u7.j)).build(), null);
            Slice sliceBuild = builderAddText.build();
            t08.checkNotNullExpressionValue(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }

        private b() {
        }
    }

    public u7(@dza CharSequence charSequence, @dza PendingIntent pendingIntent, @k1b CharSequence charSequence2) {
        t08.checkNotNullParameter(charSequence, CommonWebViewActivity.N);
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        this.a = charSequence;
        this.b = pendingIntent;
        this.c = charSequence2;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("title must not be empty");
        }
    }

    @smd(28)
    @fpd({fpd.a.LIBRARY})
    @k1b
    @lb8
    @nrf({"WrongConstant"})
    public static final u7 fromSlice(@dza Slice slice) {
        return d.fromSlice(slice);
    }

    @smd(28)
    @dza
    @fpd({fpd.a.LIBRARY})
    @lb8
    public static final Slice toSlice(@dza u7 u7Var) {
        return d.toSlice(u7Var);
    }

    @dza
    public final PendingIntent getPendingIntent() {
        return this.b;
    }

    @k1b
    public final CharSequence getSubtitle() {
        return this.c;
    }

    @dza
    public final CharSequence getTitle() {
        return this.a;
    }

    public /* synthetic */ u7(CharSequence charSequence, PendingIntent pendingIntent, CharSequence charSequence2, int i2, oo3 oo3Var) {
        this(charSequence, pendingIntent, (i2 & 4) != 0 ? null : charSequence2);
    }
}
