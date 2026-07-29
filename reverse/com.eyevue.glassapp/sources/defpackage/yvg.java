package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
@smd(26)
public final class yvg {

    @dza
    public static final yvg a = new yvg();

    @dza
    public static ThreadLocal<Paint> b = new ThreadLocal<>();

    public static final class a extends ah8 implements gm6<qd6.a, CharSequence> {
        public final /* synthetic */ cz3 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(cz3 cz3Var) {
            super(1);
            this.a = cz3Var;
        }

        @Override // defpackage.gm6
        @dza
        public final CharSequence invoke(@dza qd6.a aVar) {
            return '\'' + aVar.getAxisName() + "' " + aVar.toVariationValue(this.a);
        }
    }

    private yvg() {
    }

    @n65
    private final String toAndroidString(qd6.e eVar, Context context) {
        return ww8.fastJoinToString$default(eVar.getSettings(), null, null, null, 0, null, new a(yr.Density(context)), 31, null);
    }

    @k1b
    @n65
    public final Typeface setFontVariationSettings(@k1b Typeface typeface, @dza qd6.e eVar, @dza Context context) {
        if (typeface == null) {
            return null;
        }
        if (eVar.getSettings().isEmpty()) {
            return typeface;
        }
        Paint paint = b.get();
        if (paint == null) {
            paint = new Paint();
            b.set(paint);
        }
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(toAndroidString(eVar, context));
        return paint.getTypeface();
    }
}
