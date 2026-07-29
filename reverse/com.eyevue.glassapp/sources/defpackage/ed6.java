package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class ed6 {
    public static final gc9<String, Typeface> a = new gc9<>(16);
    public static final ExecutorService b = sld.a("fonts-androidx", 10, 10000);
    public static final Object c = new Object();

    @k07("LOCK")
    public static final rte<String, ArrayList<uu2<e>>> d = new rte<>();

    public class a implements Callable<e> {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ bd6 c;
        public final /* synthetic */ int d;

        public a(String str, Context context, bd6 bd6Var, int i) {
            this.a = str;
            this.b = context;
            this.c = bd6Var;
            this.d = i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public e call() {
            return ed6.a(this.a, this.b, this.c, this.d);
        }
    }

    public class b implements uu2<e> {
        public final /* synthetic */ vm1 a;

        public b(vm1 vm1Var) {
            this.a = vm1Var;
        }

        @Override // defpackage.uu2
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.a.a(eVar);
        }
    }

    public class c implements Callable<e> {
        public final /* synthetic */ String a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ bd6 c;
        public final /* synthetic */ int d;

        public c(String str, Context context, bd6 bd6Var, int i) {
            this.a = str;
            this.b = context;
            this.c = bd6Var;
            this.d = i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public e call() {
            try {
                return ed6.a(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    public class d implements uu2<e> {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // defpackage.uu2
        public void accept(e eVar) {
            synchronized (ed6.c) {
                try {
                    rte<String, ArrayList<uu2<e>>> rteVar = ed6.d;
                    ArrayList<uu2<e>> arrayList = rteVar.get(this.a);
                    if (arrayList == null) {
                        return;
                    }
                    rteVar.remove(this.a);
                    for (int i = 0; i < arrayList.size(); i++) {
                        arrayList.get(i).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private ed6() {
    }

    @kya
    public static e a(@kya String str, @kya Context context, @kya bd6 bd6Var, int i) {
        gc9<String, Typeface> gc9Var = a;
        Typeface typeface = gc9Var.get(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            vd6.b bVarB = ad6.b(context, bd6Var, null);
            int fontFamilyResultStatus = getFontFamilyResultStatus(bVarB);
            if (fontFamilyResultStatus != 0) {
                return new e(fontFamilyResultStatus);
            }
            Typeface typefaceCreateFromFontInfo = vvg.createFromFontInfo(context, null, bVarB.getFonts(), i);
            if (typefaceCreateFromFontInfo == null) {
                return new e(-3);
            }
            gc9Var.put(str, typefaceCreateFromFontInfo);
            return new e(typefaceCreateFromFontInfo);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    public static Typeface b(@kya Context context, @kya bd6 bd6Var, int i, @l1b Executor executor, @kya vm1 vm1Var) {
        String strCreateCacheId = createCacheId(bd6Var, i);
        Typeface typeface = a.get(strCreateCacheId);
        if (typeface != null) {
            vm1Var.a(new e(typeface));
            return typeface;
        }
        b bVar = new b(vm1Var);
        synchronized (c) {
            try {
                rte<String, ArrayList<uu2<e>>> rteVar = d;
                ArrayList<uu2<e>> arrayList = rteVar.get(strCreateCacheId);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList<uu2<e>> arrayList2 = new ArrayList<>();
                arrayList2.add(bVar);
                rteVar.put(strCreateCacheId, arrayList2);
                c cVar = new c(strCreateCacheId, context, bd6Var, i);
                if (executor == null) {
                    executor = b;
                }
                sld.c(executor, cVar, new d(strCreateCacheId));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface c(@kya Context context, @kya bd6 bd6Var, @kya vm1 vm1Var, int i, int i2) {
        String strCreateCacheId = createCacheId(bd6Var, i);
        Typeface typeface = a.get(strCreateCacheId);
        if (typeface != null) {
            vm1Var.a(new e(typeface));
            return typeface;
        }
        if (i2 == -1) {
            e eVarA = a(strCreateCacheId, context, bd6Var, i);
            vm1Var.a(eVarA);
            return eVarA.a;
        }
        try {
            e eVar = (e) sld.d(b, new a(strCreateCacheId, context, bd6Var, i), i2);
            vm1Var.a(eVar);
            return eVar.a;
        } catch (InterruptedException unused) {
            vm1Var.a(new e(-3));
            return null;
        }
    }

    private static String createCacheId(@kya bd6 bd6Var, int i) {
        return bd6Var.a() + "-" + i;
    }

    public static void d() {
        a.evictAll();
    }

    @nrf({"WrongConstant"})
    private static int getFontFamilyResultStatus(@kya vd6.b bVar) {
        int i = 1;
        if (bVar.getStatusCode() != 0) {
            return bVar.getStatusCode() != 1 ? -3 : -2;
        }
        vd6.c[] fonts = bVar.getFonts();
        if (fonts != null && fonts.length != 0) {
            i = 0;
            for (vd6.c cVar : fonts) {
                int resultCode = cVar.getResultCode();
                if (resultCode != 0) {
                    if (resultCode < 0) {
                        return -3;
                    }
                    return resultCode;
                }
            }
        }
        return i;
    }

    public static final class e {
        public final Typeface a;
        public final int b;

        public e(int i) {
            this.a = null;
            this.b = i;
        }

        @nrf({"WrongConstant"})
        public boolean a() {
            return this.b == 0;
        }

        @nrf({"WrongConstant"})
        public e(@kya Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }
}
