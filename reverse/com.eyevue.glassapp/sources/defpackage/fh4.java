package defpackage;

/* JADX INFO: loaded from: classes.dex */
@u55
public interface fh4<T> {
    @k1b
    T closestAnchor(float f);

    @k1b
    T closestAnchor(float f, boolean z);

    void forEach(@dza wm6<? super T, ? super Float, u1h> wm6Var);

    int getSize();

    boolean hasAnchorFor(T t);

    float maxAnchor();

    float minAnchor();

    float positionOf(T t);
}
