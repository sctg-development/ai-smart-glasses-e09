package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class p63 {

    @dza
    public static final a a = new a(null);

    @dza
    public static final String b = "CredProviderFactory";
    public static final int c = 33;

    @dza
    public static final String d = "androidx.credentials.CREDENTIAL_PROVIDER_KEY";

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final List<String> getAllowedProvidersFromManifest(Context context) throws PackageManager.NameNotFoundException {
            String string;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
            ArrayList arrayList = new ArrayList();
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            if (serviceInfoArr != null) {
                t08.checkNotNullExpressionValue(serviceInfoArr, "packageInfo.services");
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    Bundle bundle = serviceInfo.metaData;
                    if (bundle != null && (string = bundle.getString(p63.d)) != null) {
                        arrayList.add(string);
                    }
                }
            }
            return d92.toList(arrayList);
        }

        private final o63 instantiatePreUProvider(List<String> list, Context context) {
            Iterator<String> it = list.iterator();
            o63 o63Var = null;
            while (it.hasNext()) {
                try {
                    Object objNewInstance = Class.forName(it.next()).getConstructor(Context.class).newInstance(context);
                    t08.checkNotNull(objNewInstance, "null cannot be cast to non-null type androidx.credentials.CredentialProvider");
                    o63 o63Var2 = (o63) objNewInstance;
                    if (!o63Var2.isAvailableOnDevice()) {
                        continue;
                    } else {
                        if (o63Var != null) {
                            Log.i(p63.b, "Only one active OEM CredentialProvider allowed");
                            return null;
                        }
                        o63Var = o63Var2;
                    }
                } catch (Throwable unused) {
                }
            }
            return o63Var;
        }

        private final o63 tryCreatePreUOemProvider(Context context) throws PackageManager.NameNotFoundException {
            List<String> allowedProvidersFromManifest = getAllowedProvidersFromManifest(context);
            if (allowedProvidersFromManifest.isEmpty()) {
                return null;
            }
            return instantiatePreUProvider(allowedProvidersFromManifest, context);
        }

        @k1b
        public final o63 getBestAvailableProvider(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                return new w73(context);
            }
            if (i <= 33) {
                return tryCreatePreUOemProvider(context);
            }
            return null;
        }

        @smd(34)
        @dza
        public final o63 getUAndAboveProvider(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            return new w73(context);
        }

        private a() {
        }
    }
}
