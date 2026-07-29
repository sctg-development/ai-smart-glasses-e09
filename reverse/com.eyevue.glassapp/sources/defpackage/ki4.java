package defpackage;

import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class ki4 extends Property<Drawable, Integer> {
    public static final Property<Drawable, Integer> b = new ki4();
    public final WeakHashMap<Drawable, Integer> a;

    private ki4() {
        super(Integer.class, "drawableAlphaCompat");
        this.a = new WeakHashMap<>();
    }

    @Override // android.util.Property
    @l1b
    public Integer get(@kya Drawable drawable) {
        return Integer.valueOf(drawable.getAlpha());
    }

    @Override // android.util.Property
    public void set(@kya Drawable drawable, @kya Integer num) {
        drawable.setAlpha(num.intValue());
    }
}
