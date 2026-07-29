package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPackageWhitelistValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PackageWhitelistValidator.kt\nwatchfun/image/PackageWhitelistValidator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,135:1\n1#2:136\n1855#3,2:137\n1747#3,3:139\n1855#3,2:142\n*S KotlinDebug\n*F\n+ 1 PackageWhitelistValidator.kt\nwatchfun/image/PackageWhitelistValidator\n*L\n47#1:137,2\n85#1:139,3\n94#1:142,2\n*E\n"})
public final class ytb {

    @dza
    public static final a d = new a(null);

    @dza
    public static final String e = "PackageWhitelistValidator";

    @dza
    public static final String f = "package_whitelist.txt";

    @dza
    public final Context a;

    @dza
    public final List<String> b;
    public boolean c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public ytb(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new ArrayList();
        loadWhitelist();
    }

    private final void loadWhitelist() {
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(f);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            processLine(line);
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            g32.closeFinally(bufferedReader, th);
                            throw th2;
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        g32.closeFinally(inputStreamOpen, th);
                        throw th3;
                    }
                }
                u1h u1hVar = u1h.a;
                g32.closeFinally(bufferedReader, null);
                g32.closeFinally(inputStreamOpen, null);
                this.c = true;
                StringBuilder sb = new StringBuilder();
                sb.append("✅ 白名单加载成功: ");
                sb.append(this.b.size());
                sb.append(" 个授权模式");
                for (String str : this.b) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("   - ");
                    sb2.append(str);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        } catch (Exception e2) {
            Log.e(e, "❌ 加载白名单失败: " + e2.getMessage());
            this.c = false;
        }
    }

    private final boolean matchesPattern(String str, String str2) {
        return zlf.contains$default((CharSequence) str2, (CharSequence) "*", false, 2, (Object) null) ? new med(ulf.replace$default(ulf.replace$default(str2, ".", "\\.", false, 4, (Object) null), "*", ".*", false, 4, (Object) null)).matches(str) : t08.areEqual(str, str2);
    }

    private final void processLine(String str) {
        String string = zlf.trim((CharSequence) str).toString();
        if (string.length() == 0 || ulf.startsWith$default(string, "#", false, 2, null)) {
            return;
        }
        this.b.add(string);
    }

    @dza
    public final String getCurrentPackageName() {
        String packageName = this.a.getPackageName();
        t08.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }

    public final boolean isAuthorized() {
        try {
            validate();
            return true;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public final void validate() {
        String packageName = this.a.getPackageName();
        if (!this.c) {
            Log.e(e, "❌ SDK安全验证失败: 无法加载授权列表。请联系SDK提供商。");
            throw new SecurityException("SDK安全验证失败: 无法加载授权列表。请联系SDK提供商。");
        }
        List<String> list = this.b;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (String str : list) {
                t08.checkNotNull(packageName);
                if (matchesPattern(packageName, str)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("✅ 包名验证通过: ");
                    sb.append(packageName);
                    return;
                }
            }
        }
        String str2 = "未授权的SDK访问: 应用包名 '" + packageName + "' 不在授权列表中。此SDK仅限授权应用使用。如需授权，请联系SDK提供商。";
        Log.e(e, "❌ " + str2);
        Log.e(e, "授权模式列表:");
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            Log.e(e, "   - " + ((String) it.next()));
        }
        throw new SecurityException(str2);
    }
}
