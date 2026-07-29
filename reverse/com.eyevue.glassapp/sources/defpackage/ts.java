package defpackage;

import android.content.Context;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@qz3(message = "Replaced with PlatformFontLoader during the introduction of async fonts, all usages should be replaced", replaceWith = @bkd(expression = "PlatformFontLoader", imports = {}))
public final class ts implements fc6.b {
    public static final int b = 8;

    @dza
    public final Context a;

    public ts(@dza Context context) {
        this.a = context;
    }

    @Override // fc6.b
    @qz3(message = "Replaced by FontFamily.Resolver, this method should not be called", replaceWith = @bkd(expression = "FontFamily.Resolver.resolve(font, )", imports = {}))
    @dza
    public Typeface load(@dza fc6 fc6Var) {
        if (fc6Var instanceof ynd) {
            return us.a.create(this.a, ((ynd) fc6Var).getResId());
        }
        throw new IllegalArgumentException("Unknown font type: " + fc6Var);
    }
}
