package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nTagged.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedEncoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,342:1\n1#2:343\n*E\n"})
@uy7
public abstract class ywf<Tag> implements et4, ym2 {

    @dza
    public final ArrayList<Tag> a = new ArrayList<>();

    private final boolean encodeElement(hhe hheVar, int i) {
        f(getTag(hheVar, i));
        return true;
    }

    public void a(Tag tag) {
    }

    public void b(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
    }

    @Override // defpackage.et4
    @dza
    public ym2 beginCollection(@dza hhe hheVar, int i) {
        return et4.a.beginCollection(this, hheVar, i);
    }

    @Override // defpackage.et4
    @dza
    public ym2 beginStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this;
    }

    public final Tag c() {
        return (Tag) d92.last((List) this.a);
    }

    @k1b
    public final Tag d() {
        return (Tag) d92.lastOrNull((List) this.a);
    }

    public final Tag e() {
        if (this.a.isEmpty()) {
            throw new fie("No tag in stack for requested element");
        }
        ArrayList<Tag> arrayList = this.a;
        return arrayList.remove(t82.getLastIndex(arrayList));
    }

    @Override // defpackage.et4
    public final void encodeBoolean(boolean z) {
        encodeTaggedBoolean(e(), z);
    }

    @Override // defpackage.ym2
    public final void encodeBooleanElement(@dza hhe hheVar, int i, boolean z) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        encodeTaggedBoolean(getTag(hheVar, i), z);
    }

    @Override // defpackage.et4
    public final void encodeByte(byte b) {
        encodeTaggedByte(e(), b);
    }

    @Override // defpackage.ym2
    public final void encodeByteElement(@dza hhe hheVar, int i, byte b) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        encodeTaggedByte(getTag(hheVar, i), b);
    }

    @Override // defpackage.et4
    public final void encodeChar(char c) {
        encodeTaggedChar(e(), c);
    }

    @Override // defpackage.ym2
    public final void encodeCharElement(@dza hhe hheVar, int i, char c) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        encodeTaggedChar(getTag(hheVar, i), c);
    }

    @Override // defpackage.et4
    public final void encodeDouble(double d) {
        encodeTaggedDouble(e(), d);
    }

    @Override // defpackage.ym2
    public final void encodeDoubleElement(@dza hhe hheVar, int i, double d) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        encodeTaggedDouble(getTag(hheVar, i), d);
    }

    @Override // defpackage.et4
    public final void encodeEnum(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        encodeTaggedEnum(e(), hheVar, i);
    }

    @Override // defpackage.et4
    public final void encodeFloat(float f) {
        encodeTaggedFloat(e(), f);
    }

    @Override // defpackage.ym2
    public final void encodeFloatElement(@dza hhe hheVar, int i, float f) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        encodeTaggedFloat(getTag(hheVar, i), f);
    }

    @Override // defpackage.et4
    @dza
    public et4 encodeInline(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return encodeTaggedInline(e(), hheVar);
    }

    @Override // defpackage.ym2
    @dza
    public final et4 encodeInlineElement(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return encodeTaggedInline(getTag(hheVar, i), hheVar.getElementDescriptor(i));
    }

    @Override // defpackage.et4
    public final void encodeInt(int i) {
        encodeTaggedInt(e(), i);
    }

    @Override // defpackage.ym2
    public final void encodeIntElement(@dza hhe hheVar, int i, int i2) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        encodeTaggedInt(getTag(hheVar, i), i2);
    }

    @Override // defpackage.et4
    public final void encodeLong(long j) {
        encodeTaggedLong(e(), j);
    }

    @Override // defpackage.ym2
    public final void encodeLongElement(@dza hhe hheVar, int i, long j) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        encodeTaggedLong(getTag(hheVar, i), j);
    }

    @Override // defpackage.et4
    public void encodeNotNullMark() {
        a(c());
    }

    @Override // defpackage.et4
    public void encodeNull() {
        encodeTaggedNull(e());
    }

    @Override // defpackage.ym2
    public <T> void encodeNullableSerializableElement(@dza hhe hheVar, int i, @dza gie<? super T> gieVar, @k1b T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gieVar, "serializer");
        if (encodeElement(hheVar, i)) {
            encodeNullableSerializableValue(gieVar, t);
        }
    }

    @Override // defpackage.et4
    @j65
    public <T> void encodeNullableSerializableValue(@dza gie<? super T> gieVar, @k1b T t) {
        et4.a.encodeNullableSerializableValue(this, gieVar, t);
    }

    @Override // defpackage.ym2
    public <T> void encodeSerializableElement(@dza hhe hheVar, int i, @dza gie<? super T> gieVar, T t) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(gieVar, "serializer");
        if (encodeElement(hheVar, i)) {
            encodeSerializableValue(gieVar, t);
        }
    }

    @Override // defpackage.et4
    public <T> void encodeSerializableValue(@dza gie<? super T> gieVar, T t) {
        et4.a.encodeSerializableValue(this, gieVar, t);
    }

    @Override // defpackage.et4
    public final void encodeShort(short s) {
        encodeTaggedShort(e(), s);
    }

    @Override // defpackage.ym2
    public final void encodeShortElement(@dza hhe hheVar, int i, short s) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        encodeTaggedShort(getTag(hheVar, i), s);
    }

    @Override // defpackage.et4
    public final void encodeString(@dza String str) {
        t08.checkNotNullParameter(str, "value");
        encodeTaggedString(e(), str);
    }

    @Override // defpackage.ym2
    public final void encodeStringElement(@dza hhe hheVar, int i, @dza String str) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        t08.checkNotNullParameter(str, "value");
        encodeTaggedString(getTag(hheVar, i), str);
    }

    public void encodeTaggedBoolean(Tag tag, boolean z) {
        encodeTaggedValue(tag, Boolean.valueOf(z));
    }

    public void encodeTaggedByte(Tag tag, byte b) {
        encodeTaggedValue(tag, Byte.valueOf(b));
    }

    public void encodeTaggedChar(Tag tag, char c) {
        encodeTaggedValue(tag, Character.valueOf(c));
    }

    public void encodeTaggedDouble(Tag tag, double d) {
        encodeTaggedValue(tag, Double.valueOf(d));
    }

    public void encodeTaggedEnum(Tag tag, @dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "enumDescriptor");
        encodeTaggedValue(tag, Integer.valueOf(i));
    }

    public void encodeTaggedFloat(Tag tag, float f) {
        encodeTaggedValue(tag, Float.valueOf(f));
    }

    @dza
    public et4 encodeTaggedInline(Tag tag, @dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "inlineDescriptor");
        f(tag);
        return this;
    }

    public void encodeTaggedInt(Tag tag, int i) {
        encodeTaggedValue(tag, Integer.valueOf(i));
    }

    public void encodeTaggedLong(Tag tag, long j) {
        encodeTaggedValue(tag, Long.valueOf(j));
    }

    public void encodeTaggedNull(Tag tag) {
        throw new fie("null is not supported");
    }

    public void encodeTaggedShort(Tag tag, short s) {
        encodeTaggedValue(tag, Short.valueOf(s));
    }

    public void encodeTaggedString(Tag tag, @dza String str) {
        t08.checkNotNullParameter(str, "value");
        encodeTaggedValue(tag, str);
    }

    public void encodeTaggedValue(Tag tag, @dza Object obj) {
        t08.checkNotNullParameter(obj, "value");
        throw new fie("Non-serializable " + sdd.getOrCreateKotlinClass(obj.getClass()) + " is not supported by " + sdd.getOrCreateKotlinClass(getClass()) + " encoder");
    }

    @Override // defpackage.ym2
    public final void endStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        if (!this.a.isEmpty()) {
            e();
        }
        b(hheVar);
    }

    public final void f(Tag tag) {
        this.a.add(tag);
    }

    @Override // defpackage.et4, defpackage.ym2
    @dza
    public pje getSerializersModule() {
        return rje.EmptySerializersModule();
    }

    public abstract Tag getTag(@dza hhe hheVar, int i);

    @j65
    public boolean shouldEncodeElementDefault(@dza hhe hheVar, int i) {
        return ym2.a.shouldEncodeElementDefault(this, hheVar, i);
    }
}
