package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class ms implements fc6 {
    public static final int f = 0;
    public final int c;

    @dza
    public final a d;

    @dza
    public final qd6.e e;

    public interface a {
        @k1b
        Object awaitLoad(@dza Context context, @dza ms msVar, @dza uy2<? super Typeface> uy2Var);

        @k1b
        Typeface loadBlocking(@dza Context context, @dza ms msVar);
    }

    @qz3(message = "Replaced with fontVariation constructor", replaceWith = @bkd(expression = "AndroidFont(loadingStrategy, typefaceLoader, FontVariation.Settings())", imports = {}))
    public /* synthetic */ ms(int i, a aVar, oo3 oo3Var) {
        this(i, aVar);
    }

    @Override // defpackage.fc6
    /* JADX INFO: renamed from: getLoadingStrategy-PKNRLFQ */
    public final int mo1789getLoadingStrategyPKNRLFQ() {
        return this.c;
    }

    @dza
    public final a getTypefaceLoader() {
        return this.d;
    }

    @dza
    public final qd6.e getVariationSettings() {
        return this.e;
    }

    public /* synthetic */ ms(int i, a aVar, qd6.e eVar, oo3 oo3Var) {
        this(i, aVar, eVar);
    }

    private ms(int i, a aVar, qd6.e eVar) {
        this.c = i;
        this.d = aVar;
        this.e = eVar;
    }

    private ms(int i, a aVar) {
        this(i, aVar, new qd6.e(new qd6.a[0]), null);
    }
}
