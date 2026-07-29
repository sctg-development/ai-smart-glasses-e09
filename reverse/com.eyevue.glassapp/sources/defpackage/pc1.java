package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.browseractions.BrowserServiceFileProvider;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class pc1 {
    public static final String b = "BrowserActions";
    public static final String c = "https://www.example.com";
    public static final String d = "androidx.browser.browseractions.APP_ID";
    public static final String e = "androidx.browser.browseractions.browser_action_open";
    public static final String f = "androidx.browser.browseractions.ICON_ID";
    public static final String g = "androidx.browser.browseractions.ICON_URI";
    public static final String h = "androidx.browser.browseractions.TITLE";
    public static final String i = "androidx.browser.browseractions.ACTION";
    public static final String j = "androidx.browser.browseractions.extra.TYPE";
    public static final String k = "androidx.browser.browseractions.extra.MENU_ITEMS";
    public static final String l = "androidx.browser.browseractions.extra.SELECTED_ACTION_PENDING_INTENT";

    @nrf({"MinMaxConstant"})
    public static final int m = 5;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 3;
    public static final int r = 4;
    public static final int s = 5;
    public static final int t = -1;
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 3;
    public static final int y = 4;

    @l1b
    public static a z;

    @kya
    public final Intent a;

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @mkh
    public interface a {
        void onDialogShown();
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    public pc1(@kya Intent intent) {
        this.a = intent;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @mkh
    public static void a(Context context, Intent intent, List<ResolveInfo> list) {
        if (list == null || list.size() == 0) {
            openFallbackBrowserActionsMenu(context, intent);
            return;
        }
        if (list.size() == 1) {
            intent.setPackage(list.get(0).activityInfo.packageName);
        } else {
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(c)), 65536);
            if (resolveInfoResolveActivity != null) {
                String str = resolveInfoResolveActivity.activityInfo.packageName;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (str.equals(list.get(i2).activityInfo.packageName)) {
                        intent.setPackage(str);
                        break;
                    }
                }
            }
        }
        gx2.startActivity(context, intent, null);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @mkh
    public static void b(a aVar) {
        z = aVar;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public static List<ResolveInfo> getBrowserActionsIntentHandlers(@kya Context context) {
        return context.getPackageManager().queryIntentActivities(new Intent(e, Uri.parse(c)), 131072);
    }

    @l1b
    @Deprecated
    public static String getCreatorPackageName(@kya Intent intent) {
        return getUntrustedCreatorPackageName(intent);
    }

    @l1b
    public static String getUntrustedCreatorPackageName(@kya Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra(d);
        if (pendingIntent != null) {
            return pendingIntent.getCreatorPackage();
        }
        return null;
    }

    public static void launchIntent(@kya Context context, @kya Intent intent) {
        a(context, intent, getBrowserActionsIntentHandlers(context));
    }

    public static void openBrowserAction(@kya Context context, @kya Uri uri) {
        launchIntent(context, new d(context, uri).build().getIntent());
    }

    private static void openFallbackBrowserActionsMenu(Context context, Intent intent) {
        Uri data = intent.getData();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(k);
        openFallbackBrowserActionsMenu(context, data, parcelableArrayListExtra != null ? parseBrowserActionItems(parcelableArrayListExtra) : null);
    }

    @kya
    public static List<lc1> parseBrowserActionItems(@kya ArrayList<Bundle> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Bundle bundle = arrayList.get(i2);
            String string = bundle.getString(h);
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(i);
            int i3 = bundle.getInt(f);
            Uri uri = (Uri) bundle.getParcelable(g);
            if (TextUtils.isEmpty(string) || pendingIntent == null) {
                throw new IllegalArgumentException("Custom item should contain a non-empty title and non-null intent.");
            }
            arrayList2.add(i3 != 0 ? new lc1(string, pendingIntent, i3) : new lc1(string, pendingIntent, uri));
        }
        return arrayList2;
    }

    @kya
    public Intent getIntent() {
        return this.a;
    }

    public static void openBrowserAction(@kya Context context, @kya Uri uri, int i2, @kya ArrayList<lc1> arrayList, @kya PendingIntent pendingIntent) {
        launchIntent(context, new d(context, uri).setUrlType(i2).setCustomItems(arrayList).setOnItemSelectedAction(pendingIntent).build().getIntent());
    }

    private static void openFallbackBrowserActionsMenu(Context context, Uri uri, List<lc1> list) {
        new oc1(context, uri, list).displayMenu();
        a aVar = z;
        if (aVar != null) {
            aVar.onDialogShown();
        }
    }

    public static final class d {
        public Context b;
        public Uri c;
        public final Intent a = new Intent(pc1.e);
        public int d = 0;
        public ArrayList<Bundle> e = new ArrayList<>();

        @l1b
        public PendingIntent f = null;
        public List<Uri> g = new ArrayList();

        public d(@kya Context context, @kya Uri uri) {
            this.b = context;
            this.c = uri;
        }

        @kya
        private Bundle getBundleFromItem(@kya lc1 lc1Var) {
            Bundle bundle = new Bundle();
            bundle.putString(pc1.h, lc1Var.getTitle());
            bundle.putParcelable(pc1.i, lc1Var.getAction());
            if (lc1Var.getIconId() != 0) {
                bundle.putInt(pc1.f, lc1Var.getIconId());
            }
            if (lc1Var.getIconUri() != null) {
                bundle.putParcelable(pc1.g, lc1Var.getIconUri());
            }
            return bundle;
        }

        @kya
        public pc1 build() {
            this.a.setData(this.c);
            this.a.putExtra(pc1.j, this.d);
            this.a.putParcelableArrayListExtra(pc1.k, this.e);
            this.a.putExtra(pc1.d, PendingIntent.getActivity(this.b, 0, new Intent(), 67108864));
            PendingIntent pendingIntent = this.f;
            if (pendingIntent != null) {
                this.a.putExtra(pc1.l, pendingIntent);
            }
            BrowserServiceFileProvider.grantReadPermission(this.a, this.g, this.b);
            return new pc1(this.a);
        }

        @kya
        public d setCustomItems(@kya ArrayList<lc1> arrayList) {
            if (arrayList.size() > 5) {
                throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
            }
            for (int i = 0; i < arrayList.size(); i++) {
                if (TextUtils.isEmpty(arrayList.get(i).getTitle()) || arrayList.get(i).getAction() == null) {
                    throw new IllegalArgumentException("Custom item should contain a non-empty title and non-null intent.");
                }
                this.e.add(getBundleFromItem(arrayList.get(i)));
                if (arrayList.get(i).getIconUri() != null) {
                    this.g.add(arrayList.get(i).getIconUri());
                }
            }
            return this;
        }

        @kya
        public d setOnItemSelectedAction(@kya PendingIntent pendingIntent) {
            this.f = pendingIntent;
            return this;
        }

        @kya
        public d setUrlType(int i) {
            this.d = i;
            return this;
        }

        @kya
        public d setCustomItems(@kya lc1... lc1VarArr) {
            return setCustomItems(new ArrayList<>(Arrays.asList(lc1VarArr)));
        }
    }
}
