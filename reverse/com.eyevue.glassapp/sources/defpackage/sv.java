package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidFontListTypeface.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidFontListTypeface.android.kt\nandroidx/compose/ui/text/platform/AndroidTypefaceCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n1#2:175\n*E\n"})
@qz3(message = "Duplicate cache")
public final class sv {

    @dza
    public static final sv a = new sv();

    @dza
    public static final gc9<String, Typeface> b = new gc9<>(16);
    public static final int c = 8;

    private sv() {
    }

    @k1b
    public final String getKey(@dza Context context, @dza fc6 fc6Var) {
        if (!(fc6Var instanceof ynd)) {
            if (fc6Var instanceof ou) {
                return ((ou) fc6Var).getCacheKey();
            }
            throw new IllegalArgumentException("Unknown font type: " + fc6Var);
        }
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(((ynd) fc6Var).getResId(), typedValue, true);
        StringBuilder sb = new StringBuilder();
        sb.append("res:");
        CharSequence charSequence = typedValue.string;
        String string = charSequence != null ? charSequence.toString() : null;
        t08.checkNotNull(string);
        sb.append(string);
        return sb.toString();
    }

    @dza
    public final Typeface getOrCreate(@dza Context context, @dza fc6 fc6Var) {
        Typeface typefaceLoadBlocking;
        Typeface typeface;
        String key = getKey(context, fc6Var);
        if (key != null && (typeface = b.get(key)) != null) {
            return typeface;
        }
        if (fc6Var instanceof ynd) {
            typefaceLoadBlocking = su.a.create(context, ((ynd) fc6Var).getResId());
        } else {
            if (!(fc6Var instanceof ms)) {
                throw new IllegalArgumentException("Unknown font type: " + fc6Var);
            }
            ms msVar = (ms) fc6Var;
            typefaceLoadBlocking = msVar.getTypefaceLoader().loadBlocking(context, msVar);
        }
        if (typefaceLoadBlocking != null) {
            if (key != null) {
                b.put(key, typefaceLoadBlocking);
            }
            return typefaceLoadBlocking;
        }
        throw new IllegalArgumentException("Unable to load font " + fc6Var);
    }
}
