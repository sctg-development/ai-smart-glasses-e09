package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/CollectionLikeSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n488#2,4:284\n1#3:288\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/CollectionLikeSerializer\n*L\n66#1:284,4\n*E\n"})
@o1d
public abstract class h82<Element, Collection, Builder> extends t0<Element, Collection, Builder> {

    @dza
    public final tc8<Element> a;

    public /* synthetic */ h82(tc8 tc8Var, oo3 oo3Var) {
        this(tc8Var);
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public abstract hhe getDescriptor();

    public abstract void insert(Builder builder, int i, Element element);

    @Override // defpackage.t0
    public final void readAll(@dza vm2 vm2Var, Builder builder, int i, int i2) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        if (i2 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        for (int i3 = 0; i3 < i2; i3++) {
            readElement(vm2Var, i + i3, builder, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t0
    public void readElement(@dza vm2 vm2Var, int i, Builder builder, boolean z) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        insert(builder, i, vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), i, this.a, null, 8, null));
    }

    @Override // defpackage.t0, defpackage.gie
    public void serialize(@dza et4 et4Var, Collection collection) {
        t08.checkNotNullParameter(et4Var, "encoder");
        int iCollectionSize = collectionSize(collection);
        hhe descriptor = getDescriptor();
        ym2 ym2VarBeginCollection = et4Var.beginCollection(descriptor, iCollectionSize);
        Iterator<Element> itCollectionIterator = collectionIterator(collection);
        for (int i = 0; i < iCollectionSize; i++) {
            ym2VarBeginCollection.encodeSerializableElement(getDescriptor(), i, this.a, itCollectionIterator.next());
        }
        ym2VarBeginCollection.endStructure(descriptor);
    }

    private h82(tc8<Element> tc8Var) {
        super(null);
        this.a = tc8Var;
    }
}
