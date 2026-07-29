package defpackage;

import android.util.FloatProperty;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ht5<T> {
    public final String a;

    public static class a extends ht5<T> {
        public final /* synthetic */ FloatProperty b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, FloatProperty floatProperty) {
            super(str);
            this.b = floatProperty;
        }

        @Override // defpackage.ht5
        public float getValue(T t) {
            return ((Float) this.b.get(t)).floatValue();
        }

        @Override // defpackage.ht5
        public void setValue(T t, float f) {
            this.b.setValue(t, f);
        }
    }

    public ht5(String str) {
        this.a = str;
    }

    @smd(24)
    public static <T> ht5<T> createFloatPropertyCompat(FloatProperty<T> floatProperty) {
        return new a(floatProperty.getName(), floatProperty);
    }

    public abstract float getValue(T t);

    public abstract void setValue(T t, float f);
}
