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
import com.watchfun.voicenotes.CommonWebViewActivity;
import java.time.Instant;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCustomCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomCredentialEntry.kt\nandroidx/credentials/provider/CustomCredentialEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n1#2:459\n*E\n"})
@smd(26)
public final class ec3 extends i63 {

    @dza
    public static final String A = "false";
    public static final int B = 1;

    @dza
    public static final c n = new c(null);

    @dza
    public static final String o = "CredentialEntry";

    @dza
    public static final String p = "androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME";

    @dza
    public static final String q = "androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME";

    @dza
    public static final String r = "androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME";

    @dza
    public static final String s = "androidx.credentials.provider.credentialEntry.SLICE_HINT_LAST_USED_TIME_MILLIS";

    @dza
    public static final String t = "androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON";

    @dza
    public static final String u = "androidx.credentials.provider.credentialEntry.SLICE_HINT_PENDING_INTENT";

    @dza
    public static final String v = "androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED";

    @dza
    public static final String w = "androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID";

    @dza
    public static final String x = "androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_SELECT_FROM_OPTION";

    @dza
    public static final String y = "androidx.credentials.provider.credentialEntry.SLICE_HINT_DEFAULT_ICON_RES_ID";

    @dza
    public static final String z = "true";

    @dza
    public final String d;

    @dza
    public final CharSequence e;

    @dza
    public final PendingIntent f;
    public final boolean g;

    @k1b
    public final CharSequence h;

    @k1b
    public final CharSequence i;

    @dza
    public final Icon j;

    @k1b
    public final Instant k;
    public final boolean l;
    public final boolean m;

    @p9f({"SMAP\nCustomCredentialEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomCredentialEntry.kt\nandroidx/credentials/provider/CustomCredentialEntry$Api28Impl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,458:1\n1855#2,2:459\n*S KotlinDebug\n*F\n+ 1 CustomCredentialEntry.kt\nandroidx/credentials/provider/CustomCredentialEntry$Api28Impl\n*L\n243#1:459,2\n*E\n"})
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
        public static final ec3 fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            SliceSpec spec = slice.getSpec();
            t08.checkNotNull(spec);
            String type = spec.getType();
            t08.checkNotNullExpressionValue(type, "slice.spec!!.type");
            List<SliceItem> items = slice.getItems();
            t08.checkNotNullExpressionValue(items, "slice.items");
            CharSequence text = null;
            PendingIntent action = null;
            CharSequence text2 = null;
            CharSequence text3 = null;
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
                t08.checkNotNull(action);
                t08.checkNotNull(icon);
                t08.checkNotNull(text4);
                return new ec3(type, text, action, z, text2, text3, icon, instantOfEpochMilli, new ey0(text4.toString(), type, new Bundle()), z2, z3);
            } catch (Exception e) {
                Log.i(ec3.o, "fromSlice failed with: " + e.getMessage());
                return null;
            }
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY})
        public static final Slice toSlice(@dza ec3 ec3Var) {
            t08.checkNotNullParameter(ec3Var, "entry");
            String type = ec3Var.getType();
            CharSequence title = ec3Var.getTitle();
            CharSequence subtitle = ec3Var.getSubtitle();
            PendingIntent pendingIntent = ec3Var.getPendingIntent();
            CharSequence typeDisplayName = ec3Var.getTypeDisplayName();
            Instant lastUsedTime = ec3Var.getLastUsedTime();
            Icon icon = ec3Var.getIcon();
            boolean zIsAutoSelectAllowed = ec3Var.isAutoSelectAllowed();
            mw0 beginGetCredentialOption = ec3Var.getBeginGetCredentialOption();
            Slice.Builder builderAddIcon = new Slice.Builder(Uri.EMPTY, new SliceSpec(type, 1)).addText(typeDisplayName, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_TYPE_DISPLAY_NAME")).addText(title, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_USER_NAME")).addText(subtitle, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_CREDENTIAL_TYPE_DISPLAY_NAME")).addText(zIsAutoSelectAllowed ? "true" : "false", null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_AUTO_ALLOWED")).addText(beginGetCredentialOption.getId(), null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_OPTION_ID")).addIcon(icon, null, s82.listOf("androidx.credentials.provider.credentialEntry.SLICE_HINT_PROFILE_ICON"));
            try {
                if (icon.getResId() == R.drawable.ic_other_sign_in) {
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
        public final String b;

        @dza
        public final CharSequence c;

        @dza
        public final PendingIntent d;

        @dza
        public final mw0 e;

        @k1b
        public CharSequence f;

        @k1b
        public Instant g;

        @k1b
        public CharSequence h;

        @k1b
        public Icon i;
        public boolean j;

        public b(@dza Context context, @dza String str, @dza CharSequence charSequence, @dza PendingIntent pendingIntent, @dza mw0 mw0Var) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(str, "type");
            t08.checkNotNullParameter(charSequence, CommonWebViewActivity.N);
            t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
            t08.checkNotNullParameter(mw0Var, "beginGetCredentialOption");
            this.a = context;
            this.b = str;
            this.c = charSequence;
            this.d = pendingIntent;
            this.e = mw0Var;
        }

        @dza
        public final ec3 build() {
            if (this.i == null) {
                this.i = Icon.createWithResource(this.a, R.drawable.ic_other_sign_in);
            }
            String str = this.b;
            CharSequence charSequence = this.c;
            PendingIntent pendingIntent = this.d;
            boolean z = this.j;
            CharSequence charSequence2 = this.f;
            CharSequence charSequence3 = this.h;
            Icon icon = this.i;
            t08.checkNotNull(icon);
            return new ec3(str, charSequence, pendingIntent, z, charSequence2, charSequence3, icon, this.g, this.e, false, false, x5.g, null);
        }

        @dza
        public final b setAutoSelectAllowed(boolean z) {
            this.j = z;
            return this;
        }

        @dza
        public final b setIcon(@dza Icon icon) {
            t08.checkNotNullParameter(icon, "icon");
            this.i = icon;
            return this;
        }

        @dza
        public final b setLastUsedTime(@k1b Instant instant) {
            this.g = instant;
            return this;
        }

        @dza
        public final b setSubtitle(@k1b CharSequence charSequence) {
            this.f = charSequence;
            return this;
        }

        @dza
        public final b setTypeDisplayName(@k1b CharSequence charSequence) {
            this.h = charSequence;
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
        public final ec3 fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.fromSlice(slice);
            }
            return null;
        }

        @lb8
        @fpd({fpd.a.LIBRARY})
        @k1b
        public final Slice toSlice(@dza ec3 ec3Var) {
            t08.checkNotNullParameter(ec3Var, "entry");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.toSlice(ec3Var);
            }
            return null;
        }

        private c() {
        }
    }

    public /* synthetic */ ec3(String str, CharSequence charSequence, PendingIntent pendingIntent, boolean z2, CharSequence charSequence2, CharSequence charSequence3, Icon icon, Instant instant, mw0 mw0Var, boolean z3, boolean z4, int i, oo3 oo3Var) {
        this(str, charSequence, pendingIntent, z2, charSequence2, charSequence3, icon, instant, mw0Var, (i & 512) != 0 ? false : z3, (i & 1024) != 0 ? false : z4);
    }

    @fpd({fpd.a.LIBRARY})
    @k1b
    @lb8
    @nrf({"WrongConstant"})
    public static final ec3 fromSlice(@dza Slice slice) {
        return n.fromSlice(slice);
    }

    @lb8
    @fpd({fpd.a.LIBRARY})
    @k1b
    public static final Slice toSlice(@dza ec3 ec3Var) {
        return n.toSlice(ec3Var);
    }

    @dza
    public final Icon getIcon() {
        return this.j;
    }

    @k1b
    public final Instant getLastUsedTime() {
        return this.k;
    }

    @dza
    public final PendingIntent getPendingIntent() {
        return this.f;
    }

    @k1b
    public final CharSequence getSubtitle() {
        return this.h;
    }

    @dza
    public final CharSequence getTitle() {
        return this.e;
    }

    @Override // defpackage.i63
    @dza
    public String getType() {
        return this.d;
    }

    @k1b
    public final CharSequence getTypeDisplayName() {
        return this.i;
    }

    public final boolean isAutoSelectAllowed() {
        return this.g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec3(@dza String str, @dza CharSequence charSequence, @dza PendingIntent pendingIntent, boolean z2, @k1b CharSequence charSequence2, @k1b CharSequence charSequence3, @dza Icon icon, @k1b Instant instant, @dza mw0 mw0Var, boolean z3, boolean z4) {
        super(str, mw0Var);
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(charSequence, CommonWebViewActivity.N);
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        t08.checkNotNullParameter(icon, "icon");
        t08.checkNotNullParameter(mw0Var, "beginGetCredentialOption");
        this.d = str;
        this.e = charSequence;
        this.f = pendingIntent;
        this.g = z2;
        this.h = charSequence2;
        this.i = charSequence3;
        this.j = icon;
        this.k = instant;
        this.l = z3;
        this.m = z4;
        if (getType().length() <= 0) {
            throw new IllegalArgumentException("type must not be empty");
        }
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("title must not be empty");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ec3(Context context, CharSequence charSequence, PendingIntent pendingIntent, mw0 mw0Var, CharSequence charSequence2, CharSequence charSequence3, Instant instant, Icon icon, boolean z2, int i, oo3 oo3Var) {
        Icon icon2;
        CharSequence charSequence4 = (i & 16) != 0 ? null : charSequence2;
        CharSequence charSequence5 = (i & 32) != 0 ? null : charSequence3;
        Instant instant2 = (i & 64) != 0 ? null : instant;
        if ((i & 128) != 0) {
            Icon iconCreateWithResource = Icon.createWithResource(context, R.drawable.ic_other_sign_in);
            t08.checkNotNullExpressionValue(iconCreateWithResource, "createWithResource(conte…rawable.ic_other_sign_in)");
            icon2 = iconCreateWithResource;
        } else {
            icon2 = icon;
        }
        this(context, charSequence, pendingIntent, mw0Var, charSequence4, charSequence5, instant2, icon2, (i & 256) != 0 ? false : z2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ec3(@dza Context context, @dza CharSequence charSequence, @dza PendingIntent pendingIntent, @dza mw0 mw0Var, @k1b CharSequence charSequence2, @k1b CharSequence charSequence3, @k1b Instant instant, @dza Icon icon, boolean z2) {
        this(mw0Var.getType(), charSequence, pendingIntent, z2, charSequence2, charSequence3, icon, instant, mw0Var, false, false, x5.g, null);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(charSequence, CommonWebViewActivity.N);
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        t08.checkNotNullParameter(mw0Var, "beginGetCredentialOption");
        t08.checkNotNullParameter(icon, "icon");
    }
}
