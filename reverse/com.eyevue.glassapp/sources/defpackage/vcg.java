package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface vcg {
    vcg copyOf();

    default long getLastTimestampUs() {
        return ij1.b;
    }

    boolean hasNext();

    long next();
}
