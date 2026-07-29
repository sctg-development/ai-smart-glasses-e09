package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public interface fc6 {

    @dza
    public static final a a = a.a;
    public static final long b = 15000;

    public static final class a {
        public static final /* synthetic */ a a = new a();
        public static final long b = 15000;

        private a() {
        }
    }

    @qz3(message = "Replaced with FontFamily.Resolver during the introduction of async fonts, all usages should be replaced. Custom subclasses can be converted into a FontFamily.Resolver by calling createFontFamilyResolver(myFontFamilyResolver, context)")
    public interface b {
        @qz3(message = "Replaced by FontFamily.Resolver, this method should not be called", replaceWith = @bkd(expression = "FontFamily.Resolver.resolve(font, )", imports = {}))
        @dza
        Object load(@dza fc6 fc6Var);
    }

    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ, reason: not valid java name */
    default int mo1789getLoadingStrategyPKNRLFQ() {
        return wc6.b.m5022getBlockingPKNRLFQ();
    }

    /* JADX INFO: renamed from: getStyle-_-LCdwA, reason: not valid java name */
    int mo1790getStyle_LCdwA();

    @dza
    rd6 getWeight();
}
