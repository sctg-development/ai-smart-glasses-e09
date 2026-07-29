package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public class bh3 {
    public static final String f = "FIREBASE_CRASHLYTICS_REPORT";
    public final bld a;
    public final ung<t33, byte[]> b;
    public static final e43 c = new e43();
    public static final String d = mergeStrings("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    public static final String e = mergeStrings("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");
    public static final ung<t33, byte[]> g = new ung() { // from class: ah3
        @Override // defpackage.ung
        public final Object apply(Object obj) {
            return bh3.lambda$static$0((t33) obj);
        }
    };

    public bh3(bld bldVar, ung<t33, byte[]> ungVar) {
        this.a = bldVar;
        this.b = ungVar;
    }

    public static bh3 create(Context context, poe poeVar, plb plbVar) {
        xqg.initialize(context);
        nqg nqgVarNewFactory = xqg.getInstance().newFactory(new kj1(d, e));
        it4 it4VarOf = it4.of("json");
        ung<t33, byte[]> ungVar = g;
        return new bh3(new bld(nqgVarNewFactory.getTransport(f, t33.class, it4VarOf, ungVar), poeVar.getSettingsSync(), plbVar), ungVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$static$0(t33 t33Var) {
        return c.reportToJson(t33Var).getBytes(Charset.forName("UTF-8"));
    }

    private static String mergeStrings(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    @kya
    public Task<k43> enqueueReport(@kya k43 k43Var, boolean z) {
        return this.a.g(k43Var, z).getTask();
    }
}
