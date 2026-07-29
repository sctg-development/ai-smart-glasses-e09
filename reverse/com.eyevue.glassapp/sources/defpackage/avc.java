package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
@de3
@g8e("javax.inject.Singleton")
@l2d
public final class avc implements jd5<zuc> {
    public final b0d<Context> a;
    public final b0d<q9h> b;

    public avc(b0d<Context> b0dVar, b0d<q9h> b0dVar2) {
        this.a = b0dVar;
        this.b = b0dVar2;
    }

    public static avc create(b0d<Context> b0dVar, b0d<q9h> b0dVar2) {
        return new avc(b0dVar, b0dVar2);
    }

    public static zuc newInstance(Context context, q9h q9hVar) {
        return new zuc(context, q9hVar);
    }

    @Override // defpackage.b0d
    public zuc get() {
        return newInstance(this.a.get(), this.b.get());
    }
}
