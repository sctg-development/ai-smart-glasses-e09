package defpackage;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jgd {

    @dza
    public static final b b = new b(null);

    @dza
    public static final String c = "RemoteEntry";

    @dza
    public static final String d = "androidx.credentials.provider.remoteEntry.SLICE_HINT_PENDING_INTENT";

    @dza
    public static final String e = "RemoteEntry";
    public static final int f = 1;

    @dza
    public final PendingIntent a;

    public static final class a {

        @dza
        public final PendingIntent a;

        public a(@dza PendingIntent pendingIntent) {
            t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
            this.a = pendingIntent;
        }

        @dza
        public final jgd build() {
            return new jgd(this.a);
        }
    }

    @p9f({"SMAP\nRemoteEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteEntry.kt\nandroidx/credentials/provider/RemoteEntry$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,134:1\n1855#2,2:135\n*S KotlinDebug\n*F\n+ 1 RemoteEntry.kt\nandroidx/credentials/provider/RemoteEntry$Companion\n*L\n120#1:135,2\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @smd(28)
        @fpd({fpd.a.LIBRARY})
        @k1b
        @lb8
        @nrf({"WrongConstant"})
        public final jgd fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            List items = slice.getItems();
            t08.checkNotNullExpressionValue(items, "slice.items");
            Iterator it = items.iterator();
            PendingIntent action = null;
            while (it.hasNext()) {
                SliceItem sliceItemA = a8.a(it.next());
                if (sliceItemA.hasHint(jgd.d)) {
                    action = sliceItemA.getAction();
                }
            }
            try {
                t08.checkNotNull(action);
                return new jgd(action);
            } catch (Exception e) {
                Log.i("RemoteEntry", "fromSlice failed with: " + e.getMessage());
                return null;
            }
        }

        @smd(28)
        @dza
        @fpd({fpd.a.LIBRARY})
        @lb8
        public final Slice toSlice(@dza jgd jgdVar) {
            t08.checkNotNullParameter(jgdVar, "remoteEntry");
            PendingIntent pendingIntent = jgdVar.getPendingIntent();
            y7.a();
            Slice.Builder builderA = w7.a(Uri.EMPTY, i8.a("RemoteEntry", 1));
            builderA.addAction(pendingIntent, x7.a(builderA).addHints(Collections.singletonList(jgd.d)).build(), null);
            Slice sliceBuild = builderA.build();
            t08.checkNotNullExpressionValue(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }

        private b() {
        }
    }

    public jgd(@dza PendingIntent pendingIntent) {
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        this.a = pendingIntent;
    }

    @smd(28)
    @fpd({fpd.a.LIBRARY})
    @k1b
    @lb8
    @nrf({"WrongConstant"})
    public static final jgd fromSlice(@dza Slice slice) {
        return b.fromSlice(slice);
    }

    @smd(28)
    @dza
    @fpd({fpd.a.LIBRARY})
    @lb8
    public static final Slice toSlice(@dza jgd jgdVar) {
        return b.toSlice(jgdVar);
    }

    @dza
    public final PendingIntent getPendingIntent() {
        return this.a;
    }
}
