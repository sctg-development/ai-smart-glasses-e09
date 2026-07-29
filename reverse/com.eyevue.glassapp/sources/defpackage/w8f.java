package defpackage;

import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public interface w8f<T> extends Iterable<T> {
    Comparator<? super T> comparator();

    @Override // java.lang.Iterable, defpackage.w8f
    Iterator<T> iterator();
}
