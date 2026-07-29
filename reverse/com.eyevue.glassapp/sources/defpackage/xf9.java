package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCollectionSerializers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 4 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,283:1\n1#2:284\n488#3,2:285\n490#3,2:289\n32#4,2:287\n*S KotlinDebug\n*F\n+ 1 CollectionSerializers.kt\nkotlinx/serialization/internal/MapLikeSerializer\n*L\n118#1:285,2\n118#1:289,2\n121#1:287,2\n*E\n"})
@uy7
public abstract class xf9<Key, Value, Collection, Builder extends Map<Key, Value>> extends t0<Map.Entry<? extends Key, ? extends Value>, Collection, Builder> {

    @dza
    public final tc8<Key> a;

    @dza
    public final tc8<Value> b;

    public /* synthetic */ xf9(tc8 tc8Var, tc8 tc8Var2, oo3 oo3Var) {
        this(tc8Var, tc8Var2);
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void readAll(@dza vm2 vm2Var, @dza Builder builder, int i, int i2) {
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(builder, "builder");
        if (i2 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        ju7 ju7VarStep = y6d.step(y6d.until(0, i2 * 2), 2);
        int first = ju7VarStep.getFirst();
        int last = ju7VarStep.getLast();
        int step = ju7VarStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            readElement(vm2Var, i + first, builder, false);
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void readElement(@dza vm2 vm2Var, int i, @dza Builder builder, boolean z) {
        int iDecodeElementIndex;
        t08.checkNotNullParameter(vm2Var, "decoder");
        t08.checkNotNullParameter(builder, "builder");
        Object objDecodeSerializableElement$default = vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), i, this.a, null, 8, null);
        if (z) {
            iDecodeElementIndex = vm2Var.decodeElementIndex(getDescriptor());
            if (iDecodeElementIndex != i + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + i + ", returned index for value: " + iDecodeElementIndex).toString());
            }
        } else {
            iDecodeElementIndex = i + 1;
        }
        int i2 = iDecodeElementIndex;
        builder.put(objDecodeSerializableElement$default, (!builder.containsKey(objDecodeSerializableElement$default) || (this.b.getDescriptor().getKind() instanceof ptc)) ? vm2.b.decodeSerializableElement$default(vm2Var, getDescriptor(), i2, this.b, null, 8, null) : vm2Var.decodeSerializableElement(getDescriptor(), i2, this.b, pg9.getValue(builder, objDecodeSerializableElement$default)));
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public abstract hhe getDescriptor();

    @dza
    public final tc8<Key> getKeySerializer() {
        return this.a;
    }

    @dza
    public final tc8<Value> getValueSerializer() {
        return this.b;
    }

    public abstract void insertKeyValuePair(@dza Builder builder, int i, Key key, Value value);

    @Override // defpackage.t0, defpackage.gie
    public void serialize(@dza et4 et4Var, Collection collection) {
        t08.checkNotNullParameter(et4Var, "encoder");
        int iCollectionSize = collectionSize(collection);
        hhe descriptor = getDescriptor();
        ym2 ym2VarBeginCollection = et4Var.beginCollection(descriptor, iCollectionSize);
        Iterator<Map.Entry<? extends Key, ? extends Value>> itCollectionIterator = collectionIterator(collection);
        int i = 0;
        while (itCollectionIterator.hasNext()) {
            Map.Entry<? extends Key, ? extends Value> next = itCollectionIterator.next();
            Key key = next.getKey();
            Value value = next.getValue();
            int i2 = i + 1;
            ym2VarBeginCollection.encodeSerializableElement(getDescriptor(), i, getKeySerializer(), key);
            i += 2;
            ym2VarBeginCollection.encodeSerializableElement(getDescriptor(), i2, getValueSerializer(), value);
        }
        ym2VarBeginCollection.endStructure(descriptor);
    }

    private xf9(tc8<Key> tc8Var, tc8<Value> tc8Var2) {
        super(null);
        this.a = tc8Var;
        this.b = tc8Var2;
    }
}
