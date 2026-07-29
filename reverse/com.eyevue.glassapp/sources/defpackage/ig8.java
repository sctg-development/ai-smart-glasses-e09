package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class ig8 {
    public static boolean a = false;
    public static final String b = "LOTTIE";
    public static final int c = 20;
    public static boolean d = false;
    public static String[] e;
    public static long[] f;
    public static int g;
    public static int h;
    public static ib9 i;
    public static hb9 j;
    public static volatile qua k;
    public static volatile lua l;

    public class a implements hb9 {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.hb9
        @kya
        public File getCacheDir() {
            return new File(this.a.getCacheDir(), "lottie_network_cache");
        }
    }

    private ig8() {
    }

    public static void beginSection(String str) {
        if (d) {
            int i2 = g;
            if (i2 == 20) {
                h++;
                return;
            }
            e[i2] = str;
            f[i2] = System.nanoTime();
            dgg.beginSection(str);
            g++;
        }
    }

    public static float endSection(String str) {
        int i2 = h;
        if (i2 > 0) {
            h = i2 - 1;
            return 0.0f;
        }
        if (!d) {
            return 0.0f;
        }
        int i3 = g - 1;
        g = i3;
        if (i3 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(e[i3])) {
            dgg.endSection();
            return (System.nanoTime() - f[g]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + e[g] + ".");
    }

    @kya
    public static lua networkCache(@kya Context context) {
        Context applicationContext = context.getApplicationContext();
        lua luaVar = l;
        if (luaVar == null) {
            synchronized (lua.class) {
                try {
                    luaVar = l;
                    if (luaVar == null) {
                        hb9 aVar = j;
                        if (aVar == null) {
                            aVar = new a(applicationContext);
                        }
                        luaVar = new lua(aVar);
                        l = luaVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return luaVar;
    }

    @kya
    public static qua networkFetcher(@kya Context context) {
        qua quaVar = k;
        if (quaVar == null) {
            synchronized (qua.class) {
                try {
                    quaVar = k;
                    if (quaVar == null) {
                        lua luaVarNetworkCache = networkCache(context);
                        ib9 yq3Var = i;
                        if (yq3Var == null) {
                            yq3Var = new yq3();
                        }
                        quaVar = new qua(luaVarNetworkCache, yq3Var);
                        k = quaVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return quaVar;
    }

    public static void setCacheProvider(hb9 hb9Var) {
        j = hb9Var;
    }

    public static void setFetcher(ib9 ib9Var) {
        i = ib9Var;
    }

    public static void setTraceEnabled(boolean z) {
        if (d == z) {
            return;
        }
        d = z;
        if (z) {
            e = new String[20];
            f = new long[20];
        }
    }
}
