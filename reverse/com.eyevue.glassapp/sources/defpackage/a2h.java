package defpackage;

import android.content.Context;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class a2h<T> implements lng<T> {
    public static final lng<?> c = new a2h();

    private a2h() {
    }

    @kya
    public static <T> a2h<T> get() {
        return (a2h) c;
    }

    @Override // defpackage.lng
    @kya
    public jnd<T> transform(@kya Context context, @kya jnd<T> jndVar, int i, int i2) {
        return jndVar;
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
    }
}
