package defpackage;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes7.dex */
public class k48 extends j48 {

    @p9f({"SMAP\nJDK8PlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JDK8PlatformImplementations.kt\nkotlin/internal/jdk8/JDK8PlatformImplementations$ReflectSdkVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
    public static final class a {

        @dza
        public static final a a = new a();

        @cb8
        @k1b
        public static final Integer b;

        static {
            Integer num;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            b = num2;
        }

        private a() {
        }
    }

    private final boolean sdkIsNullOrAtLeast(int i) {
        Integer num = a.b;
        return num == null || num.intValue() >= i;
    }

    @Override // defpackage.agc
    @dza
    public j6d defaultPlatformRandom() {
        return sdkIsNullOrAtLeast(34) ? new ygc() : super.defaultPlatformRandom();
    }

    @Override // defpackage.agc
    @k1b
    public ji9 getMatchResultNamedGroup(@dza MatchResult matchResult, @dza String str) {
        t08.checkNotNullParameter(matchResult, "matchResult");
        t08.checkNotNullParameter(str, "name");
        Matcher matcher = matchResult instanceof Matcher ? (Matcher) matchResult : null;
        if (matcher == null) {
            throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
        }
        lu7 lu7Var = new lu7(matcher.start(str), matcher.end(str) - 1);
        if (lu7Var.getStart().intValue() < 0) {
            return null;
        }
        String strGroup = matcher.group(str);
        t08.checkNotNullExpressionValue(strGroup, "group(...)");
        return new ji9(strGroup, lu7Var);
    }
}
