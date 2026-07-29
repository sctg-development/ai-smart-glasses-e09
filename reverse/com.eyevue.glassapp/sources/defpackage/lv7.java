package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class lv7 {

    @nrf({"ActionValue"})
    public static final String a = "android.intent.action.CREATE_REMINDER";
    public static final String b = "android.intent.extra.HTML_TEXT";
    public static final String c = "android.intent.extra.START_PLAYBACK";

    @nrf({"ActionValue"})
    public static final String d = "android.intent.extra.TIME";
    public static final String e = "android.intent.category.LEANBACK_LAUNCHER";

    @smd(33)
    public static class a {
        private a() {
        }

        @la4
        public static <T> T[] a(@kya Intent intent, @l1b String str, @kya Class<T> cls) {
            return (T[]) intent.getParcelableArrayExtra(str, cls);
        }

        @la4
        public static <T> ArrayList<T> b(@kya Intent intent, @l1b String str, @kya Class<? extends T> cls) {
            return intent.getParcelableArrayListExtra(str, cls);
        }

        @la4
        public static <T> T c(@kya Intent intent, @l1b String str, @kya Class<T> cls) {
            return (T) intent.getParcelableExtra(str, cls);
        }

        @la4
        public static <T extends Serializable> T d(@kya Intent intent, @l1b String str, @kya Class<T> cls) {
            return (T) intent.getSerializableExtra(str, cls);
        }
    }

    private lv7() {
    }

    @kya
    public static Intent createManageUnusedAppRestrictionsIntent(@kya Context context, @kya String str) {
        if (!vtb.areUnusedAppRestrictionsAvailable(context.getPackageManager())) {
            throw new UnsupportedOperationException("Unused App Restriction features are not available on this device");
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.fromParts(ot.l, str, null));
        }
        Intent data = new Intent(vtb.b).setData(Uri.fromParts(ot.l, str, null));
        return i >= 30 ? data : data.setPackage((String) fqc.checkNotNull(vtb.getPermissionRevocationVerifierApp(context.getPackageManager())));
    }

    @l1b
    @nrf({"ArrayReturn", "NullableCollection"})
    public static Parcelable[] getParcelableArrayExtra(@kya Intent intent, @l1b String str, @kya Class<? extends Parcelable> cls) {
        return Build.VERSION.SDK_INT >= 34 ? (Parcelable[]) a.a(intent, str, cls) : intent.getParcelableArrayExtra(str);
    }

    @l1b
    @nrf({"ConcreteCollection", "NullableCollection"})
    public static <T> ArrayList<T> getParcelableArrayListExtra(@kya Intent intent, @l1b String str, @kya Class<? extends T> cls) {
        return Build.VERSION.SDK_INT >= 34 ? a.b(intent, str, cls) : intent.getParcelableArrayListExtra(str);
    }

    @l1b
    public static <T> T getParcelableExtra(@kya Intent intent, @l1b String str, @kya Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) a.c(intent, str, cls);
        }
        T t = (T) intent.getParcelableExtra(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    @l1b
    public static <T extends Serializable> T getSerializableExtra(@kya Intent intent, @l1b String str, @kya Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) a.d(intent, str, cls);
        }
        T t = (T) intent.getSerializableExtra(str);
        if (cls.isInstance(t)) {
            return t;
        }
        return null;
    }

    @kya
    public static Intent makeMainSelectorActivity(@kya String str, @kya String str2) {
        return Intent.makeMainSelectorActivity(str, str2);
    }
}
