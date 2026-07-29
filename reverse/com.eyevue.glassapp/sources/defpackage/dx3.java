package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class dx3 {
    @qz3(message = "This exists to bridge existing Font.ResourceLoader subclasses to be used as aFontFamily.ResourceLoader during upgrade.", replaceWith = @bkd(expression = "createFontFamilyResolver()", imports = {}))
    @dza
    public static final lc6.b createFontFamilyResolver(@dza fc6.b bVar, @dza Context context) {
        return new nc6(new bx3(bVar, context.getApplicationContext()), null, null, null, null, 30, null);
    }

    @qz3(message = "This exists to bridge existing Font.ResourceLoader APIs, and should be removed with them", replaceWith = @bkd(expression = "createFontFamilyResolver()", imports = {}))
    @dza
    public static final lc6.b createFontFamilyResolver(@dza fc6.b bVar) {
        return new nc6(new cx3(bVar), null, null, null, null, 30, null);
    }
}
