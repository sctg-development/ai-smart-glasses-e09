package defpackage;

import android.text.Editable;

/* JADX INFO: loaded from: classes3.dex */
public final class sq4 extends Editable.Factory {
    public static final Object a = new Object();

    @k07("INSTANCE_LOCK")
    public static volatile Editable.Factory b;

    @l1b
    public static Class<?> c;

    @nrf({"PrivateApi"})
    private sq4() {
        try {
            c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, sq4.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable.Factory getInstance() {
        if (b == null) {
            synchronized (a) {
                try {
                    if (b == null) {
                        b = new sq4();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(@kya CharSequence charSequence) {
        Class<?> cls = c;
        return cls != null ? iaf.create(cls, charSequence) : super.newEditable(charSequence);
    }
}
