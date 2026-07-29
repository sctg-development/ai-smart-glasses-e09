package defpackage;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.app.slice.SliceSpec;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.internal.BaseGmsClient;
import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCreateEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateEntry.kt\nandroidx/credentials/provider/CreateEntry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n1#2:488\n*E\n"})
@smd(26)
public final class r53 {

    @dza
    public static final c h = new c(null);

    @dza
    public static final String i = "CreateEntry";
    public static final int j = 300;

    @dza
    public static final String k = "TOTAL_CREDENTIAL_COUNT_TYPE";

    @dza
    public static final String l = "androidx.credentials.provider.createEntry.SLICE_HINT_USER_PROVIDER_ACCOUNT_NAME";

    @dza
    public static final String m = "androidx.credentials.provider.createEntry.SLICE_HINT_NOTE";

    @dza
    public static final String n = "androidx.credentials.provider.createEntry.SLICE_HINT_PROFILE_ICON";

    @dza
    public static final String o = "androidx.credentials.provider.createEntry.SLICE_HINT_CREDENTIAL_COUNT_INFORMATION";

    @dza
    public static final String p = "androidx.credentials.provider.createEntry.SLICE_HINT_LAST_USED_TIME_MILLIS";

    @dza
    public static final String q = "androidx.credentials.provider.createEntry.SLICE_HINT_PENDING_INTENT";

    @dza
    public static final String r = "androidx.credentials.provider.createEntry.SLICE_HINT_AUTO_SELECT_ALLOWED";

    @dza
    public static final String s = "true";

    @dza
    public static final String t = "false";

    @dza
    public static final String u = "CreateEntry";
    public static final int v = 1;

    @dza
    public final CharSequence a;

    @dza
    public final PendingIntent b;

    @k1b
    public final Icon c;

    @k1b
    public final CharSequence d;

    @k1b
    public final Instant e;

    @dza
    public final Map<String, Integer> f;
    public final boolean g;

    @p9f({"SMAP\nCreateEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreateEntry.kt\nandroidx/credentials/provider/CreateEntry$Api28Impl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,487:1\n1855#2,2:488\n1855#2,2:490\n215#3,2:492\n*S KotlinDebug\n*F\n+ 1 CreateEntry.kt\nandroidx/credentials/provider/CreateEntry$Api28Impl\n*L\n347#1:488,2\n388#1:490,2\n404#1:492,2\n*E\n"})
    @smd(28)
    public static final class a {

        @dza
        public static final a a = new a();

        private a() {
        }

        @lb8
        @dza
        public static final Map<String, Integer> convertBundleToCredentialCountInfo$credentials_release(@k1b Bundle bundle) {
            HashMap map = new HashMap();
            if (bundle == null) {
                return map;
            }
            Set<String> setKeySet = bundle.keySet();
            t08.checkNotNullExpressionValue(setKeySet, "bundle.keySet()");
            for (String str : setKeySet) {
                try {
                    t08.checkNotNullExpressionValue(str, "it");
                    map.put(str, Integer.valueOf(bundle.getInt(str)));
                } catch (Exception e) {
                    Log.i("CreateEntry", "Issue unpacking credential count info bundle: " + e.getMessage());
                }
            }
            return map;
        }

        @lb8
        @k1b
        public static final Bundle convertCredentialCountInfoToBundle$credentials_release(@dza Map<String, Integer> map) {
            t08.checkNotNullParameter(map, "credentialCountInformationMap");
            Bundle bundle = new Bundle();
            boolean z = false;
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    String key = entry.getKey();
                    Integer value = entry.getValue();
                    t08.checkNotNull(value);
                    bundle.putInt(key, value.intValue());
                    z = true;
                }
            }
            if (z) {
                return bundle;
            }
            return null;
        }

        @fpd({fpd.a.LIBRARY})
        @k1b
        @lb8
        @nrf({"WrongConstant"})
        public static final r53 fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<SliceItem> items = slice.getItems();
            t08.checkNotNullExpressionValue(items, "slice.items");
            Map mapAsMutableMap = linkedHashMap;
            CharSequence text = null;
            PendingIntent action = null;
            Icon icon = null;
            CharSequence text2 = null;
            Instant instantOfEpochMilli = null;
            boolean z = false;
            for (SliceItem sliceItem : items) {
                if (sliceItem.hasHint(r53.l)) {
                    text = sliceItem.getText();
                } else if (sliceItem.hasHint(r53.n)) {
                    icon = sliceItem.getIcon();
                } else if (sliceItem.hasHint(r53.q)) {
                    action = sliceItem.getAction();
                } else if (sliceItem.hasHint(r53.o)) {
                    Map<String, Integer> mapConvertBundleToCredentialCountInfo$credentials_release = convertBundleToCredentialCountInfo$credentials_release(sliceItem.getBundle());
                    t08.checkNotNull(mapConvertBundleToCredentialCountInfo$credentials_release, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Int?>");
                    mapAsMutableMap = kug.asMutableMap(mapConvertBundleToCredentialCountInfo$credentials_release);
                } else if (sliceItem.hasHint(r53.p)) {
                    instantOfEpochMilli = Instant.ofEpochMilli(sliceItem.getLong());
                } else if (sliceItem.hasHint(r53.m)) {
                    text2 = sliceItem.getText();
                } else if (sliceItem.hasHint(r53.p)) {
                    instantOfEpochMilli = Instant.ofEpochMilli(sliceItem.getLong());
                } else if (sliceItem.hasHint(r53.r) && t08.areEqual(sliceItem.getText(), "true")) {
                    z = true;
                }
            }
            try {
                t08.checkNotNull(text);
                t08.checkNotNull(action);
                return new r53(text, action, icon, text2, instantOfEpochMilli, mapAsMutableMap, z);
            } catch (Exception e) {
                Log.i("CreateEntry", "fromSlice failed with: " + e.getMessage());
                return null;
            }
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY})
        public static final Slice toSlice(@dza r53 r53Var) {
            t08.checkNotNullParameter(r53Var, "createEntry");
            CharSequence accountName = r53Var.getAccountName();
            Icon icon = r53Var.getIcon();
            CharSequence description = r53Var.getDescription();
            Instant lastUsedTime = r53Var.getLastUsedTime();
            Map map = r53Var.f;
            PendingIntent pendingIntent = r53Var.getPendingIntent();
            Slice.Builder builder = new Slice.Builder(Uri.EMPTY, new SliceSpec("CreateEntry", 1));
            String str = r53Var.isAutoSelectAllowed() ? "true" : "false";
            builder.addText(accountName, null, s82.listOf(r53.l));
            if (lastUsedTime != null) {
                builder.addLong(lastUsedTime.toEpochMilli(), null, s82.listOf(r53.p));
            }
            if (description != null) {
                builder.addText(description, null, s82.listOf(r53.m));
            }
            if (icon != null) {
                builder.addIcon(icon, null, s82.listOf(r53.n));
            }
            if (convertCredentialCountInfoToBundle$credentials_release(map) != null) {
                builder.addBundle(convertCredentialCountInfoToBundle$credentials_release(map), null, s82.listOf(r53.o));
            }
            builder.addAction(pendingIntent, new Slice.Builder(builder).addHints(Collections.singletonList(r53.q)).build(), null).addText(str, null, s82.listOf(r53.r));
            Slice sliceBuild = builder.build();
            t08.checkNotNullExpressionValue(sliceBuild, "sliceBuilder.build()");
            return sliceBuild;
        }
    }

    public static final class b {

        @dza
        public final CharSequence a;

        @dza
        public final PendingIntent b;

        @dza
        public Map<String, Integer> c;

        @k1b
        public Icon d;

        @k1b
        public CharSequence e;

        @k1b
        public Instant f;

        @k1b
        public Integer g;

        @k1b
        public Integer h;

        @k1b
        public Integer i;
        public boolean j;

        public b(@dza CharSequence charSequence, @dza PendingIntent pendingIntent) {
            t08.checkNotNullParameter(charSequence, "accountName");
            t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
            this.a = charSequence;
            this.b = pendingIntent;
            this.c = new LinkedHashMap();
        }

        @dza
        public final r53 build() {
            return new r53(this.a, this.b, this.d, this.e, this.f, this.c, this.j);
        }

        @dza
        public final b setAutoSelectAllowed(boolean z) {
            this.j = z;
            return this;
        }

        @dza
        public final b setDescription(@k1b CharSequence charSequence) {
            if ((charSequence != null ? Integer.valueOf(charSequence.length()) : null) != null && charSequence.length() > 300) {
                throw new IllegalArgumentException("Description must follow a limit of 300 characters.");
            }
            this.e = charSequence;
            return this;
        }

        @dza
        public final b setIcon(@k1b Icon icon) {
            this.d = icon;
            return this;
        }

        @dza
        public final b setLastUsedTime(@k1b Instant instant) {
            this.f = instant;
            return this;
        }

        @dza
        public final b setPasswordCredentialCount(int i) {
            this.g = Integer.valueOf(i);
            this.c.put(p1c.g, Integer.valueOf(i));
            return this;
        }

        @dza
        public final b setPublicKeyCredentialCount(int i) {
            this.h = Integer.valueOf(i);
            this.c.put(z0d.f, Integer.valueOf(i));
            return this;
        }

        @dza
        public final b setTotalCredentialCount(int i) {
            this.i = Integer.valueOf(i);
            this.c.put(r53.k, Integer.valueOf(i));
            return this;
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @lb8
        @fpd({fpd.a.LIBRARY})
        @k1b
        public final r53 fromSlice(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.fromSlice(slice);
            }
            return null;
        }

        @lb8
        @fpd({fpd.a.LIBRARY})
        @k1b
        public final Slice toSlice(@dza r53 r53Var) {
            t08.checkNotNullParameter(r53Var, "createEntry");
            if (Build.VERSION.SDK_INT >= 28) {
                return a.toSlice(r53Var);
            }
            return null;
        }

        private c() {
        }
    }

    public r53(@dza CharSequence charSequence, @dza PendingIntent pendingIntent, @k1b Icon icon, @k1b CharSequence charSequence2, @k1b Instant instant, @dza Map<String, Integer> map, boolean z) {
        t08.checkNotNullParameter(charSequence, "accountName");
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
        t08.checkNotNullParameter(map, "credentialCountInformationMap");
        this.a = charSequence;
        this.b = pendingIntent;
        this.c = icon;
        this.d = charSequence2;
        this.e = instant;
        this.f = map;
        this.g = z;
        if (charSequence.length() <= 0) {
            throw new IllegalArgumentException("accountName must not be empty");
        }
        if (charSequence2 != null && charSequence2.length() > 300) {
            throw new IllegalArgumentException("Description must follow a limit of 300 characters.");
        }
    }

    @lb8
    @fpd({fpd.a.LIBRARY})
    @k1b
    public static final r53 fromSlice(@dza Slice slice) {
        return h.fromSlice(slice);
    }

    @lb8
    @fpd({fpd.a.LIBRARY})
    @k1b
    public static final Slice toSlice(@dza r53 r53Var) {
        return h.toSlice(r53Var);
    }

    @dza
    public final CharSequence getAccountName() {
        return this.a;
    }

    @k1b
    public final CharSequence getDescription() {
        return this.d;
    }

    @k1b
    public final Icon getIcon() {
        return this.c;
    }

    @k1b
    public final Instant getLastUsedTime() {
        return this.e;
    }

    @k1b
    public final Integer getPasswordCredentialCount() {
        return this.f.get(p1c.g);
    }

    @dza
    public final PendingIntent getPendingIntent() {
        return this.b;
    }

    @k1b
    public final Integer getPublicKeyCredentialCount() {
        return this.f.get(z0d.f);
    }

    @k1b
    public final Integer getTotalCredentialCount() {
        return this.f.get(k);
    }

    public final boolean isAutoSelectAllowed() {
        return this.g;
    }

    public /* synthetic */ r53(CharSequence charSequence, PendingIntent pendingIntent, CharSequence charSequence2, Instant instant, Icon icon, Integer num, Integer num2, Integer num3, boolean z, int i2, oo3 oo3Var) {
        this(charSequence, pendingIntent, (i2 & 4) != 0 ? null : charSequence2, (i2 & 8) != 0 ? null : instant, (i2 & 16) != 0 ? null : icon, (i2 & 32) != 0 ? null : num, (i2 & 64) != 0 ? null : num2, (i2 & 128) != 0 ? null : num3, (i2 & 256) != 0 ? false : z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r53(@dza CharSequence charSequence, @dza PendingIntent pendingIntent, @k1b CharSequence charSequence2, @k1b Instant instant, @k1b Icon icon, @k1b Integer num, @k1b Integer num2, @k1b Integer num3, boolean z) {
        this(charSequence, pendingIntent, icon, charSequence2, instant, pg9.mutableMapOf(rtg.to(p1c.g, num), rtg.to(z0d.f, num2), rtg.to(k, num3)), z);
        t08.checkNotNullParameter(charSequence, "accountName");
        t08.checkNotNullParameter(pendingIntent, BaseGmsClient.KEY_PENDING_INTENT);
    }
}
