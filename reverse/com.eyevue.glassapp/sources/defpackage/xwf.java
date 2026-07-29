package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTagged.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,342:1\n1#2:343\n270#3,2:344\n*S KotlinDebug\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedDecoder\n*L\n287#1:344,2\n*E\n"})
@uy7
public abstract class xwf<Tag> implements vj3, vm2 {

    @dza
    public final ArrayList<Tag> d = new ArrayList<>();
    public boolean e;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object decodeNullableSerializableElement$lambda$3(xwf xwfVar, t04 t04Var, Object obj) {
        return (t04Var.getDescriptor().isNullable() || xwfVar.decodeNotNullMark()) ? xwfVar.d(t04Var, obj) : xwfVar.decodeNull();
    }

    private final <E> E tagBlock(Tag tag, dm6<? extends E> dm6Var) {
        i(tag);
        E eInvoke = dm6Var.invoke();
        if (!this.e) {
            h();
        }
        this.e = false;
        return eInvoke;
    }

    @Override // defpackage.vj3
    @dza
    public vm2 beginStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this;
    }

    public final void c(@dza xwf<Tag> xwfVar) {
        t08.checkNotNullParameter(xwfVar, "other");
        xwfVar.d.addAll(this.d);
    }

    public <T> T d(@dza t04<? extends T> t04Var, @k1b T t) {
        t08.checkNotNullParameter(t04Var, "deserializer");
        return (T) decodeSerializableValue(t04Var);
    }

    @Override // defpackage.vj3
    public final boolean decodeBoolean() {
        return decodeTaggedBoolean(h());
    }

    @Override // defpackage.vm2
    public final boolean decodeBooleanElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedBoolean(getTag(hheVar, i));
    }

    @Override // defpackage.vj3
    public final byte decodeByte() {
        return decodeTaggedByte(h());
    }

    @Override // defpackage.vm2
    public final byte decodeByteElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedByte(getTag(hheVar, i));
    }

    @Override // defpackage.vj3
    public final char decodeChar() {
        return decodeTaggedChar(h());
    }

    @Override // defpackage.vm2
    public final char decodeCharElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedChar(getTag(hheVar, i));
    }

    @Override // defpackage.vm2
    public int decodeCollectionSize(@dza hhe hheVar) {
        return vm2.b.decodeCollectionSize(this, hheVar);
    }

    @Override // defpackage.vj3
    public final double decodeDouble() {
        return decodeTaggedDouble(h());
    }

    @Override // defpackage.vm2
    public final double decodeDoubleElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedDouble(getTag(hheVar, i));
    }

    @Override // defpackage.vj3
    public final int decodeEnum(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        return decodeTaggedEnum(h(), hheVar);
    }

    @Override // defpackage.vj3
    public final float decodeFloat() {
        return decodeTaggedFloat(h());
    }

    @Override // defpackage.vm2
    public final float decodeFloatElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedFloat(getTag(hheVar, i));
    }

    @Override // defpackage.vj3
    @dza
    public vj3 decodeInline(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedInline(h(), hheVar);
    }

    @Override // defpackage.vm2
    @dza
    public final vj3 decodeInlineElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedInline(getTag(hheVar, i), hheVar.getElementDescriptor(i));
    }

    @Override // defpackage.vj3
    public final int decodeInt() {
        return decodeTaggedInt(h());
    }

    @Override // defpackage.vm2
    public final int decodeIntElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedInt(getTag(hheVar, i));
    }

    @Override // defpackage.vj3
    public final long decodeLong() {
        return decodeTaggedLong(h());
    }

    @Override // defpackage.vm2
    public final long decodeLongElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedLong(getTag(hheVar, i));
    }

    @Override // defpackage.vj3
    public boolean decodeNotNullMark() {
        Tag tagG = g();
        if (tagG == null) {
            return false;
        }
        return decodeTaggedNotNullMark(tagG);
    }

    @Override // defpackage.vj3
    @k1b
    public final Void decodeNull() {
        return null;
    }

    @Override // defpackage.vm2
    @k1b
    public final <T> T decodeNullableSerializableElement(@dza hhe hheVar, int i, @dza final t04<? extends T> t04Var, @k1b final T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(t04Var, "deserializer");
        return (T) tagBlock(getTag(hheVar, i), new dm6() { // from class: wwf
            @Override // defpackage.dm6
            public final Object invoke() {
                return xwf.decodeNullableSerializableElement$lambda$3(this.a, t04Var, t);
            }
        });
    }

    @Override // defpackage.vj3
    @j65
    @k1b
    public <T> T decodeNullableSerializableValue(@dza t04<? extends T> t04Var) {
        return (T) vj3.a.decodeNullableSerializableValue(this, t04Var);
    }

    @Override // defpackage.vm2
    @j65
    public boolean decodeSequentially() {
        return vm2.b.decodeSequentially(this);
    }

    @Override // defpackage.vm2
    public final <T> T decodeSerializableElement(@dza hhe hheVar, int i, @dza final t04<? extends T> t04Var, @k1b final T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(t04Var, "deserializer");
        return (T) tagBlock(getTag(hheVar, i), new dm6() { // from class: vwf
            @Override // defpackage.dm6
            public final Object invoke() {
                return this.a.d(t04Var, t);
            }
        });
    }

    @Override // defpackage.vj3
    public <T> T decodeSerializableValue(@dza t04<? extends T> t04Var) {
        return (T) vj3.a.decodeSerializableValue(this, t04Var);
    }

    @Override // defpackage.vj3
    public final short decodeShort() {
        return decodeTaggedShort(h());
    }

    @Override // defpackage.vm2
    public final short decodeShortElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedShort(getTag(hheVar, i));
    }

    @Override // defpackage.vj3
    @dza
    public final String decodeString() {
        return decodeTaggedString(h());
    }

    @Override // defpackage.vm2
    @dza
    public final String decodeStringElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return decodeTaggedString(getTag(hheVar, i));
    }

    public boolean decodeTaggedBoolean(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objE).booleanValue();
    }

    public byte decodeTaggedByte(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) objE).byteValue();
    }

    public char decodeTaggedChar(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objE).charValue();
    }

    public double decodeTaggedDouble(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objE).doubleValue();
    }

    public int decodeTaggedEnum(Tag tag, @dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objE).intValue();
    }

    public float decodeTaggedFloat(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objE).floatValue();
    }

    @dza
    public vj3 decodeTaggedInline(Tag tag, @dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "inlineDescriptor");
        i(tag);
        return this;
    }

    public int decodeTaggedInt(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objE).intValue();
    }

    public long decodeTaggedLong(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objE).longValue();
    }

    public boolean decodeTaggedNotNullMark(Tag tag) {
        return true;
    }

    @k1b
    public Void decodeTaggedNull(Tag tag) {
        return null;
    }

    public short decodeTaggedShort(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) objE).shortValue();
    }

    @dza
    public String decodeTaggedString(Tag tag) {
        Object objE = e(tag);
        t08.checkNotNull(objE, "null cannot be cast to non-null type kotlin.String");
        return (String) objE;
    }

    @dza
    public Object e(Tag tag) {
        throw new fie(sdd.getOrCreateKotlinClass(getClass()) + " can't retrieve untyped values");
    }

    public void endStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
    }

    public final Tag f() {
        return (Tag) d92.last((List) this.d);
    }

    @k1b
    public final Tag g() {
        return (Tag) d92.lastOrNull((List) this.d);
    }

    @Override // defpackage.vj3, defpackage.vm2
    @dza
    public pje getSerializersModule() {
        return rje.EmptySerializersModule();
    }

    public abstract Tag getTag(@dza hhe hheVar, int i);

    @dza
    public final ArrayList<Tag> getTagStack$kotlinx_serialization_core() {
        return this.d;
    }

    public final Tag h() {
        ArrayList<Tag> arrayList = this.d;
        Tag tagRemove = arrayList.remove(t82.getLastIndex(arrayList));
        this.e = true;
        return tagRemove;
    }

    public final void i(Tag tag) {
        this.d.add(tag);
    }
}
