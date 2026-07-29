package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class n2h {
    public static final int f = 8;
    public static final n2h g = new n2h(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;

    private n2h() {
        this(0, new int[8], new Object[8], true);
    }

    private void ensureCapacity(int minCapacity) {
        int[] iArr = this.b;
        if (minCapacity > iArr.length) {
            int i = this.a;
            int i2 = i + (i / 2);
            if (i2 >= minCapacity) {
                minCapacity = i2;
            }
            if (minCapacity < 8) {
                minCapacity = 8;
            }
            this.b = Arrays.copyOf(iArr, minCapacity);
            this.c = Arrays.copyOf(this.c, minCapacity);
        }
    }

    public static n2h f(n2h first, n2h second) {
        int i = first.a + second.a;
        int[] iArrCopyOf = Arrays.copyOf(first.b, i);
        System.arraycopy(second.b, 0, iArrCopyOf, first.a, second.a);
        Object[] objArrCopyOf = Arrays.copyOf(first.c, i);
        System.arraycopy(second.c, 0, objArrCopyOf, first.a, second.a);
        return new n2h(i, iArrCopyOf, objArrCopyOf, true);
    }

    public static n2h g() {
        return new n2h();
    }

    public static n2h getDefaultInstance() {
        return g;
    }

    private static int hashCode(int[] tags, int count) {
        int i = 17;
        for (int i2 = 0; i2 < count; i2++) {
            i = (i * 31) + tags[i2];
        }
        return i;
    }

    private n2h mergeFrom(final n42 input) throws IOException {
        int tag;
        do {
            tag = input.readTag();
            if (tag == 0) {
                break;
            }
        } while (b(tag, input));
        return this;
    }

    private static boolean objectsEquals(Object[] objects1, Object[] objects2, int count) {
        for (int i = 0; i < count; i++) {
            if (!objects1[i].equals(objects2[i])) {
                return false;
            }
        }
        return true;
    }

    private static boolean tagsEquals(int[] tags1, int[] tags2, int count) {
        for (int i = 0; i < count; i++) {
            if (tags1[i] != tags2[i]) {
                return false;
            }
        }
        return true;
    }

    private static void writeField(int tag, Object object, rzh writer) throws IOException {
        int tagFieldNumber = jwh.getTagFieldNumber(tag);
        int tagWireType = jwh.getTagWireType(tag);
        if (tagWireType == 0) {
            writer.writeInt64(tagFieldNumber, ((Long) object).longValue());
            return;
        }
        if (tagWireType == 1) {
            writer.writeFixed64(tagFieldNumber, ((Long) object).longValue());
            return;
        }
        if (tagWireType == 2) {
            writer.writeBytes(tagFieldNumber, (vi1) object);
            return;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw new RuntimeException(i18.e());
            }
            writer.writeFixed32(tagFieldNumber, ((Integer) object).intValue());
        } else if (writer.fieldOrder() == rzh.a.ASCENDING) {
            writer.writeStartGroup(tagFieldNumber);
            ((n2h) object).writeTo(writer);
            writer.writeEndGroup(tagFieldNumber);
        } else {
            writer.writeEndGroup(tagFieldNumber);
            ((n2h) object).writeTo(writer);
            writer.writeStartGroup(tagFieldNumber);
        }
    }

    public void a() {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public boolean b(final int tag, final n42 input) throws IOException {
        a();
        int tagFieldNumber = jwh.getTagFieldNumber(tag);
        int tagWireType = jwh.getTagWireType(tag);
        if (tagWireType == 0) {
            i(tag, Long.valueOf(input.readInt64()));
            return true;
        }
        if (tagWireType == 1) {
            i(tag, Long.valueOf(input.readFixed64()));
            return true;
        }
        if (tagWireType == 2) {
            i(tag, input.readBytes());
            return true;
        }
        if (tagWireType == 3) {
            n2h n2hVar = new n2h();
            n2hVar.mergeFrom(input);
            input.checkLastTagWas(jwh.a(tagFieldNumber, 4));
            i(tag, n2hVar);
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw i18.e();
        }
        i(tag, Integer.valueOf(input.readFixed32()));
        return true;
    }

    @xn1
    public n2h c(n2h other) {
        if (other.equals(getDefaultInstance())) {
            return this;
        }
        a();
        int i = this.a + other.a;
        ensureCapacity(i);
        System.arraycopy(other.b, 0, this.b, this.a, other.a);
        System.arraycopy(other.c, 0, this.c, this.a, other.a);
        this.a = i;
        return this;
    }

    public n2h d(final int fieldNumber, final vi1 value) {
        a();
        if (fieldNumber == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        i(jwh.a(fieldNumber, 2), value);
        return this;
    }

    public n2h e(int fieldNumber, int value) {
        a();
        if (fieldNumber == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        i(jwh.a(fieldNumber, 0), Long.valueOf(value));
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n2h)) {
            return false;
        }
        n2h n2hVar = (n2h) obj;
        int i = this.a;
        return i == n2hVar.a && tagsEquals(this.b, n2hVar.b, i) && objectsEquals(this.c, n2hVar.c, this.a);
    }

    public int getSerializedSize() {
        int iComputeUInt64Size;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            int i4 = this.b[i3];
            int tagFieldNumber = jwh.getTagFieldNumber(i4);
            int tagWireType = jwh.getTagWireType(i4);
            if (tagWireType == 0) {
                iComputeUInt64Size = r42.computeUInt64Size(tagFieldNumber, ((Long) this.c[i3]).longValue());
            } else if (tagWireType == 1) {
                iComputeUInt64Size = r42.computeFixed64Size(tagFieldNumber, ((Long) this.c[i3]).longValue());
            } else if (tagWireType == 2) {
                iComputeUInt64Size = r42.computeBytesSize(tagFieldNumber, (vi1) this.c[i3]);
            } else if (tagWireType == 3) {
                iComputeUInt64Size = (r42.computeTagSize(tagFieldNumber) * 2) + ((n2h) this.c[i3]).getSerializedSize();
            } else {
                if (tagWireType != 5) {
                    throw new IllegalStateException(i18.e());
                }
                iComputeUInt64Size = r42.computeFixed32Size(tagFieldNumber, ((Integer) this.c[i3]).intValue());
            }
            i2 += iComputeUInt64Size;
        }
        this.d = i2;
        return i2;
    }

    public int getSerializedSizeAsMessageSet() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iComputeRawMessageSetExtensionSize = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            iComputeRawMessageSetExtensionSize += r42.computeRawMessageSetExtensionSize(jwh.getTagFieldNumber(this.b[i2]), (vi1) this.c[i2]);
        }
        this.d = iComputeRawMessageSetExtensionSize;
        return iComputeRawMessageSetExtensionSize;
    }

    public final void h(StringBuilder buffer, int indent) {
        for (int i = 0; i < this.a; i++) {
            qca.a(buffer, indent, String.valueOf(jwh.getTagFieldNumber(this.b[i])), this.c[i]);
        }
    }

    public void i(int tag, Object value) {
        a();
        ensureCapacity(this.a + 1);
        int[] iArr = this.b;
        int i = this.a;
        iArr[i] = tag;
        this.c[i] = value;
        this.a = i + 1;
    }

    public void j(rzh writer) throws IOException {
        if (writer.fieldOrder() == rzh.a.DESCENDING) {
            for (int i = this.a - 1; i >= 0; i--) {
                writer.writeMessageSetItem(jwh.getTagFieldNumber(this.b[i]), this.c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.a; i2++) {
            writer.writeMessageSetItem(jwh.getTagFieldNumber(this.b[i2]), this.c[i2]);
        }
    }

    public void makeImmutable() {
        if (this.e) {
            this.e = false;
        }
    }

    public void writeAsMessageSetTo(r42 output) throws IOException {
        for (int i = 0; i < this.a; i++) {
            output.writeRawMessageSetExtension(jwh.getTagFieldNumber(this.b[i]), (vi1) this.c[i]);
        }
    }

    public void writeTo(r42 output) throws IOException {
        for (int i = 0; i < this.a; i++) {
            int i2 = this.b[i];
            int tagFieldNumber = jwh.getTagFieldNumber(i2);
            int tagWireType = jwh.getTagWireType(i2);
            if (tagWireType == 0) {
                output.writeUInt64(tagFieldNumber, ((Long) this.c[i]).longValue());
            } else if (tagWireType == 1) {
                output.writeFixed64(tagFieldNumber, ((Long) this.c[i]).longValue());
            } else if (tagWireType == 2) {
                output.writeBytes(tagFieldNumber, (vi1) this.c[i]);
            } else if (tagWireType == 3) {
                output.writeTag(tagFieldNumber, 3);
                ((n2h) this.c[i]).writeTo(output);
                output.writeTag(tagFieldNumber, 4);
            } else {
                if (tagWireType != 5) {
                    throw i18.e();
                }
                output.writeFixed32(tagFieldNumber, ((Integer) this.c[i]).intValue());
            }
        }
    }

    private n2h(int count, int[] tags, Object[] objects, boolean isMutable) {
        this.d = -1;
        this.a = count;
        this.b = tags;
        this.c = objects;
        this.e = isMutable;
    }

    private static int hashCode(Object[] objects, int count) {
        int iHashCode = 17;
        for (int i = 0; i < count; i++) {
            iHashCode = (iHashCode * 31) + objects[i].hashCode();
        }
        return iHashCode;
    }

    public int hashCode() {
        int i = this.a;
        return ((((527 + i) * 31) + hashCode(this.b, i)) * 31) + hashCode(this.c, this.a);
    }

    public void writeTo(rzh writer) throws IOException {
        if (this.a == 0) {
            return;
        }
        if (writer.fieldOrder() == rzh.a.ASCENDING) {
            for (int i = 0; i < this.a; i++) {
                writeField(this.b[i], this.c[i], writer);
            }
            return;
        }
        for (int i2 = this.a - 1; i2 >= 0; i2--) {
            writeField(this.b[i2], this.c[i2], writer);
        }
    }
}
