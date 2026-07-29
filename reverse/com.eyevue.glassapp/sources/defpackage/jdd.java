package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class jdd<ElementKlass, Element extends ElementKlass> extends h82<Element, Element[], ArrayList<Element>> {

    @dza
    public final wb8<ElementKlass> b;

    @dza
    public final hhe c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jdd(@dza wb8<ElementKlass> wb8Var, @dza tc8<Element> tc8Var) {
        super(tc8Var, null);
        t08.checkNotNullParameter(wb8Var, "kClass");
        t08.checkNotNullParameter(tc8Var, "eSerializer");
        this.b = wb8Var;
        this.c = new p50(tc8Var.getDescriptor());
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> builder() {
        return new ArrayList<>();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int builderSize(@dza ArrayList<Element> arrayList) {
        t08.checkNotNullParameter(arrayList, "<this>");
        return arrayList.size();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void checkCapacity(@dza ArrayList<Element> arrayList, int i) {
        t08.checkNotNullParameter(arrayList, "<this>");
        arrayList.ensureCapacity(i);
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Iterator<Element> collectionIterator(@dza Element[] elementArr) {
        t08.checkNotNullParameter(elementArr, "<this>");
        return h60.iterator(elementArr);
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza Element[] elementArr) {
        t08.checkNotNullParameter(elementArr, "<this>");
        return elementArr.length;
    }

    @Override // defpackage.h82
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void insert(@dza ArrayList<Element> arrayList, int i, Element element) {
        t08.checkNotNullParameter(arrayList, "<this>");
        arrayList.add(i, element);
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> toBuilder(@dza Element[] elementArr) {
        t08.checkNotNullParameter(elementArr, "<this>");
        return new ArrayList<>(q70.asList(elementArr));
    }

    @Override // defpackage.h82, defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.c;
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Element[] toResult(@dza ArrayList<Element> arrayList) {
        t08.checkNotNullParameter(arrayList, "<this>");
        return (Element[]) cgc.toNativeArrayImpl(arrayList, this.b);
    }
}
