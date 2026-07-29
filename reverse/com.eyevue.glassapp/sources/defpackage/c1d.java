package defpackage;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.app.slice.SliceSpec;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.credentials.R;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.time.Instant;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nPublicKeyCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublicKeyCredentialEntry.kt\nandroidx/credentials/provider/PublicKeyCredentialEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,440:1\n1#2:441\n*E\n"})
@smd(26)
public final class c1d extends i63 {
    public static final int A = 1;

    @dza
    public static final c m = new c(null);

    @dza
    public static final String n = "PublicKeyCredEntry";

    @dza
    public static final String o = "androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME";

    @dza
    public static final String p = "androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME";

    @dza
    public static final String q = "androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME";

    @dza
    public static final String r = "androidx.credentials.provider.credentialEntry.SLICE_HINT_LAST_USED_TIME_MILLIS";

    @dza
    public static final String s = "androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON";

    @dza
    public static final String t = "androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT";

    @dza
    public static final String u = "androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED";

    @dza
    public static final String v = "androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID";

    @dza
    public static final String w = "androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION";

    @dza
    public static final String x = "androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID";

    @dza
    public static final String y = "true";

    @dza
    public static final String z = "false";

    @dza
    public final CharSequence d;

    @k1b
    public final CharSequence e;

    @dza
    public final CharSequence f;

    @dza
    public final PendingIntent g;

    @dza
    public final Icon h;

    @k1b
    public final Instant i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    @p9f({"SMAP\nPublicKeyCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublicKeyCredentialEntry.kt\nandroidx/credentials/provider/PublicKeyCredentialEntry$Api28Impl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,440:1\n1855#2,2:441\n*S KotlinDebug\n*F\n+ 1 PublicKeyCredentialEntry.kt\nandroidx/credentials/provider/PublicKeyCredentialEntry$Api28Impl\n*L\n250#1:441,2\n*E\n"})
    @smd(28)
    public static final class a {

        @dza
        public static final a a = new a();

        private a() {
        }

        @fpd({fpd.a.LIBRARY})
        @k1b
        @lb8
        @nrf({"WrongConstant"})
        public static final c1d fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            List<SliceItem> items = slice.getItems();
            t08.checkNotNullExpressionValue(items, "slice.items");
            CharSequence text = null;
            CharSequence text2 = null;
            CharSequence text3 = null;
            PendingIntent action = null;
            Icon icon = null;
            Instant instantOfEpochMilli = null;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            CharSequence text4 = null;
            for (SliceItem sliceItem : items) {
                if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")) {
                    text3 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")) {
                    text = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")) {
                    text2 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON")) {
                    icon = sliceItem.getIcon();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT")) {
                    action = sliceItem.getAction();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")) {
                    text4 = sliceItem.getText();
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_LAST_USED_TIME_MILLIS")) {
                    instantOfEpochMilli = Instant.ofEpochMilli(sliceItem.getLong());
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED")) {
                    if (t08.areEqual(sliceItem.getText(), "true")) {
                        z = true;
                    }
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION")) {
                    z2 = true;
                } else if (sliceItem.hasHint("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID")) {
                    z3 = true;
                }
            }
            try {
                t08.checkNotNull(text);
                t08.checkNotNull(text3);
                t08.checkNotNull(action);
                t08.checkNotNull(icon);
                gy0.a aVar = gy0.g;
                Bundle bundle = new Bundle();
                t08.checkNotNull(text4);
                return new c1d(text, text2, text3, action, icon, instantOfEpochMilli, z, aVar.createFromEntrySlice$credentials_release(bundle, text4.toString()), z2, z3);
            } catch (Exception e) {
                Log.i(c1d.n, "fromSlice failed with: " + e.getMessage());
                return null;
            }
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY})
        public static final Slice toSlice(@dza c1d c1dVar) {
            t08.checkNotNullParameter(c1dVar, "entry");
            String type = c1dVar.getType();
            CharSequence username = c1dVar.getUsername();
            CharSequence displayName = c1dVar.getDisplayName();
            PendingIntent pendingIntent = c1dVar.getPendingIntent();
            CharSequence typeDisplayName = c1dVar.getTypeDisplayName();
            Instant lastUsedTime = c1dVar.getLastUsedTime();
            Icon icon = c1dVar.getIcon();
            boolean zIsAutoSelectAllowed = c1dVar.isAutoSelectAllowed();
            mw0 beginGetCredentialOption = c1dVar.getBeginGetCredentialOption();
            Slice.Builder builderAddIcon = new Slice.Builder(Uri.EMPTY, new SliceSpec(type, 1)).addText(typeDisplayName, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")).addText(username, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")).addText(displayName, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")).addText(zIsAutoSelectAllowed ? "true" : "false", null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED")).addText(beginGetCredentialOption.getId(), null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")).addIcon(icon, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON"));
            try {
                if (icon.getResId() == R.drawable.ic_passkey) {
                    builderAddIcon.addInt(1, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID"));
                }
            } catch (IllegalStateException unused) {
            }
            if (n63.g.extractAutoSelectValue$credentials_release(beginGetCredentialOption.getCandidateQueryData())) {
                builderAddIcon.addInt(1, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION"));
            }
            if (lastUsedTime != null) {
                builderAddIcon.addLong(lastUsedTime.toEpochMilli(), null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_LAST_USED_TIME_MILLIS"));
            }
            builderAddIcon.addAction(pendingIntent, new Slice.Builder(builderAddIcon).addHints(Collections.singletonList("androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT")).build(), null);
            Slice sliceBuild = builderAddIcon.build();
            t08.checkNotNullExpressionValue(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }
    }

    public static final class b {

        @dza
        public final Context a;

        @dza
        public final CharSequence b;

        @dza
        public final PendingIntent c;

        @dza
        public final gy0 d;

        @k1b
        public CharSequence e;

        @k1b
        public Instant f;

        @k1b
        public Icon g;
        public boolean h;

        public b(@dza Context context, @dza CharSequence charSequence, @dza PendingIntent pendingIntent, @dza gy0 gy0Var) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(charSequence, o77.c);
            t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
            t08.checkNotNullParameter(gy0Var, "beginGetPublicKeyCredentialOption");
            this.a = context;
            this.b = charSequence;
            this.c = pendingIntent;
            this.d = gy0Var;
        }

        @dza
        public final c1d build() {
            if (this.g == null) {
                this.g = Icon.createWithResource(this.a, R.drawable.ic_passkey);
            }
            String string = this.a.getString(R.string.androidx_credentials_TYPE_PUBLIC_KEY_CREDENTIAL);
            t08.checkNotNullExpressionValue(string, "context.getString(\n     …_CREDENTIAL\n            )");
            CharSequence charSequence = this.b;
            CharSequence charSequence2 = this.e;
            PendingIntent pendingIntent = this.c;
            Icon icon = this.g;
            t08.checkNotNull(icon);
            return new c1d(charSequence, charSequence2, string, pendingIntent, icon, this.f, this.h, this.d, false, false, 768, null);
        }

        @dza
        public final b setAutoSelectAllowed(boolean z) {
            this.h = z;
            return this;
        }

        @dza
        public final b setDisplayName(@k1b CharSequence charSequence) {
            this.e = charSequence;
            return this;
        }

        @dza
        public final b setIcon(@dza Icon icon) {
            t08.checkNotNullParameter(icon, "icon");
            this.g = icon;
            return this;
        }

        @dza
        public final b setLastUsedTime(@k1b Instant instant) {
            this.f = instant;
            return this;
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @fpd({fpd.a.LIBRARY})
        @k1b
        @lb8
        @nrf({"WrongConstant"})
        public final c1d fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.fromSlice(slice);
            }
            return null;
        }

        @lb8
        @fpd({fpd.a.LIBRARY})
        @k1b
        public final Slice toSlice(@dza c1d c1dVar) {
            t08.checkNotNullParameter(c1dVar, "entry");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.toSlice(c1dVar);
            }
            return null;
        }

        private c() {
        }
    }

    public /* synthetic */ c1d(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, PendingIntent pendingIntent, Icon icon, Instant instant, boolean z2, gy0 gy0Var, boolean z3, boolean z4, int i, oo3 oo3Var) {
        this(charSequence, charSequence2, charSequence3, pendingIntent, icon, instant, z2, gy0Var, (i & 256) != 0 ? false : z3, (i & 512) != 0 ? false : z4);
    }

    @fpd({fpd.a.LIBRARY})
    @k1b
    @lb8
    @nrf({"WrongConstant"})
    public static final c1d fromSlice(@dza Slice slice) {
        return m.fromSlice(slice);
    }

    @lb8
    @fpd({fpd.a.LIBRARY})
    @k1b
    public static final Slice toSlice(@dza c1d c1dVar) {
        return m.toSlice(c1dVar);
    }

    @k1b
    public final CharSequence getDisplayName() {
        return this.e;
    }

    @dza
    public final Icon getIcon() {
        return this.h;
    }

    @k1b
    public final Instant getLastUsedTime() {
        return this.i;
    }

    @dza
    public final PendingIntent getPendingIntent() {
        return this.g;
    }

    @dza
    public final CharSequence getTypeDisplayName() {
        return this.f;
    }

    @dza
    public final CharSequence getUsername() {
        return this.d;
    }

    public final boolean isAutoSelectAllowed() {
        return this.j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1d(@dza CharSequence charSequence, @k1b CharSequence charSequence2, @dza CharSequence charSequence3, @dza PendingIntent pendingIntent, @dza Icon icon, @k1b Instant instant, boolean z2, @dza gy0 gy0Var, boolean z3, boolean z4) {
        super(z0d.f, gy0Var);
        t08.checkNotNullParameter(charSequence, o77.c);
        t08.checkNotNullParameter(charSequence3, "typeDisplayName");
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        t08.checkNotNullParameter(icon, "icon");
        t08.checkNotNullParameter(gy0Var, "beginGetPublicKeyCredentialOption");
        this.d = charSequence;
        this.e = charSequence2;
        this.f = charSequence3;
        this.g = pendingIntent;
        this.h = icon;
        this.i = instant;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("username must not be empty");
        }
        if (charSequence3.length() <= 0) {
            throw new IllegalArgumentException("typeDisplayName must not be empty");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c1d(Context context, CharSequence charSequence, PendingIntent pendingIntent, gy0 gy0Var, CharSequence charSequence2, Instant instant, Icon icon, boolean z2, int i, oo3 oo3Var) {
        Icon icon2;
        CharSequence charSequence3 = (i & 16) != 0 ? null : charSequence2;
        Instant instant2 = (i & 32) != 0 ? null : instant;
        if ((i & 64) != 0) {
            Icon iconCreateWithResource = Icon.createWithResource(context, R.drawable.ic_passkey);
            t08.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(context, R.drawable.ic_passkey)");
            icon2 = iconCreateWithResource;
        } else {
            icon2 = icon;
        }
        this(context, charSequence, pendingIntent, gy0Var, charSequence3, instant2, icon2, (i & 128) != 0 ? false : z2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c1d(@dza Context context, @dza CharSequence charSequence, @dza PendingIntent pendingIntent, @dza gy0 gy0Var, @k1b CharSequence charSequence2, @k1b Instant instant, @dza Icon icon, boolean z2) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(charSequence, o77.c);
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        t08.checkNotNullParameter(gy0Var, "beginGetPublicKeyCredentialOption");
        t08.checkNotNullParameter(icon, "icon");
        String string = context.getString(R.string.androidx_credentials_TYPE_PUBLIC_KEY_CREDENTIAL);
        t08.checkNotNullExpressionValue(string, "context.getString(\n     …_KEY_CREDENTIAL\n        )");
        this(charSequence, charSequence2, string, pendingIntent, icon, instant, z2, gy0Var, false, false, 768, null);
    }
}
