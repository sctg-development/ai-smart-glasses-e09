package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class rz3 implements fc6.b {

    @dza
    public static final a b = new a(null);

    @dza
    public static Map<lc6.b, fc6.b> c = new LinkedHashMap();

    @dza
    public static final gtf d = atf.createSynchronizedObject();

    @dza
    public final lc6.b a;

    @p9f({"SMAP\nTextLayoutResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextLayoutResult.kt\nandroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader$Companion\n+ 2 Synchronization.jvm.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,610:1\n26#2:611\n1#3:612\n*S KotlinDebug\n*F\n+ 1 TextLayoutResult.kt\nandroidx/compose/ui/text/DeprecatedBridgeFontResourceLoader$Companion\n*L\n290#1:611\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final fc6.b from(@dza lc6.b bVar) {
            synchronized (getLock()) {
                a aVar = rz3.b;
                fc6.b bVar2 = aVar.getCache().get(bVar);
                if (bVar2 != null) {
                    return bVar2;
                }
                rz3 rz3Var = new rz3(bVar, null);
                aVar.getCache().put(bVar, rz3Var);
                return rz3Var;
            }
        }

        @dza
        public final Map<lc6.b, fc6.b> getCache() {
            return rz3.c;
        }

        @dza
        public final gtf getLock() {
            return rz3.d;
        }

        public final void setCache(@dza Map<lc6.b, fc6.b> map) {
            rz3.c = map;
        }

        private a() {
        }
    }

    public /* synthetic */ rz3(lc6.b bVar, oo3 oo3Var) {
        this(bVar);
    }

    @Override // fc6.b
    @qz3(message = "Replaced by FontFamily.Resolver, this method should not be called", replaceWith = @bkd(expression = "FontFamily.Resolver.resolve(font, )", imports = {}))
    @dza
    public Object load(@dza fc6 fc6Var) {
        return lc6.b.m3054resolveDPcqOEQ$default(this.a, sc6.toFontFamily(fc6Var), fc6Var.getWeight(), fc6Var.mo1790getStyle_LCdwA(), 0, 8, null).getValue();
    }

    private rz3(lc6.b bVar) {
        this.a = bVar;
    }
}
