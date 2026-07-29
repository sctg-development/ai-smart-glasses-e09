package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import defpackage.bd6;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.smd;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: androidx.emoji2.text.a$a, reason: collision with other inner class name */
    @fpd({fpd.a.LIBRARY})
    public static class C0125a {

        @kya
        public static final String b = "emoji2.text.DefaultEmojiConfig";

        @kya
        public static final String c = "androidx.content.action.LOAD_EMOJI_FONT";

        @kya
        public static final String d = "emojicompat-emoji-font";
        public final b a;

        @fpd({fpd.a.LIBRARY})
        public C0125a(@l1b b bVar) {
            this.a = bVar == null ? getHelperForApi() : bVar;
        }

        @l1b
        private androidx.emoji2.text.c.d configOrNull(@kya Context context, @l1b bd6 bd6Var) {
            if (bd6Var == null) {
                return null;
            }
            return new e(context, bd6Var);
        }

        @kya
        private List<List<byte[]>> convertToByteArray(@kya Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        @kya
        private bd6 generateFontRequestFrom(@kya ProviderInfo providerInfo, @kya PackageManager packageManager) throws PackageManager.NameNotFoundException {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new bd6(str, str2, d, convertToByteArray(this.a.getSigningSignatures(packageManager, str2)));
        }

        @kya
        private static b getHelperForApi() {
            return Build.VERSION.SDK_INT >= 28 ? new d() : new c();
        }

        private boolean hasFlagSystem(@l1b ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        @l1b
        private ProviderInfo queryDefaultInstalledContentProvider(@kya PackageManager packageManager) {
            Iterator<ResolveInfo> it = this.a.queryIntentContentProviders(packageManager, new Intent(c), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfo = this.a.getProviderInfo(it.next());
                if (hasFlagSystem(providerInfo)) {
                    return providerInfo;
                }
            }
            return null;
        }

        @fpd({fpd.a.LIBRARY})
        @l1b
        @mkh
        public bd6 a(@kya Context context) {
            PackageManager packageManager = context.getPackageManager();
            fqc.checkNotNull(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoQueryDefaultInstalledContentProvider = queryDefaultInstalledContentProvider(packageManager);
            if (providerInfoQueryDefaultInstalledContentProvider == null) {
                return null;
            }
            try {
                return generateFontRequestFrom(providerInfoQueryDefaultInstalledContentProvider, packageManager);
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf(b, e);
                return null;
            }
        }

        @fpd({fpd.a.LIBRARY})
        @l1b
        public androidx.emoji2.text.c.d create(@kya Context context) {
            return configOrNull(context, a(context));
        }
    }

    @fpd({fpd.a.LIBRARY})
    public static class b {
        @l1b
        public ProviderInfo getProviderInfo(@kya ResolveInfo resolveInfo) {
            throw new IllegalStateException("Unable to get provider info prior to API 19");
        }

        @kya
        public Signature[] getSigningSignatures(@kya PackageManager packageManager, @kya String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        @kya
        public List<ResolveInfo> queryIntentContentProviders(@kya PackageManager packageManager, @kya Intent intent, int i) {
            return Collections.emptyList();
        }
    }

    @smd(19)
    @fpd({fpd.a.LIBRARY})
    public static class c extends b {
        @Override // androidx.emoji2.text.a.b
        @l1b
        public ProviderInfo getProviderInfo(@kya ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.a.b
        @kya
        public List<ResolveInfo> queryIntentContentProviders(@kya PackageManager packageManager, @kya Intent intent, int i) {
            return packageManager.queryIntentContentProviders(intent, i);
        }
    }

    @smd(28)
    @fpd({fpd.a.LIBRARY})
    public static class d extends c {
        @Override // androidx.emoji2.text.a.b
        @kya
        public Signature[] getSigningSignatures(@kya PackageManager packageManager, @kya String str) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    private a() {
    }

    @l1b
    public static e create(@kya Context context) {
        return (e) new C0125a(null).create(context);
    }
}
