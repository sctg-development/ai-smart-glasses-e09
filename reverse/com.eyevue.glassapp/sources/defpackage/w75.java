package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public final class w75 extends t75<nq6.g> {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[kwh.b.values().length];
            a = iArr;
            try {
                iArr[kwh.b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[kwh.b.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[kwh.b.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[kwh.b.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[kwh.b.m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[kwh.b.C.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[kwh.b.F.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[kwh.b.H.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[kwh.b.X.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[kwh.b.Z.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[kwh.b.g1.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[kwh.b.h1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[kwh.b.i1.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[kwh.b.Y.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[kwh.b.Q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[kwh.b.L.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[kwh.b.M.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[kwh.b.N.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // defpackage.t75
    public int a(Map.Entry<?, ?> extension) {
        return ((nq6.g) extension.getKey()).getNumber();
    }

    @Override // defpackage.t75
    public Object b(r75 extensionRegistry, mca defaultInstance, int number) {
        return extensionRegistry.findLiteExtensionByNumber(defaultInstance, number);
    }

    @Override // defpackage.t75
    public ch5<nq6.g> c(Object message) {
        return ((nq6.e) message).extensions;
    }

    @Override // defpackage.t75
    public ch5<nq6.g> d(Object message) {
        return ((nq6.e) message).j0();
    }

    @Override // defpackage.t75
    public boolean e(mca prototype) {
        return prototype instanceof nq6.e;
    }

    @Override // defpackage.t75
    public void f(Object message) {
        c(message).makeImmutable();
    }

    @Override // defpackage.t75
    public <UT, UB> UB g(Object obj, b9d b9dVar, Object obj2, r75 r75Var, ch5<nq6.g> ch5Var, UB ub, k2h<UT, UB> k2hVar) throws IOException {
        Object objValueOf;
        Object field;
        ArrayList arrayList;
        nq6.h hVar = (nq6.h) obj2;
        int number = hVar.getNumber();
        if (hVar.d.isRepeated() && hVar.d.isPacked()) {
            switch (a.a[hVar.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    b9dVar.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    b9dVar.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    b9dVar.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    b9dVar.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    b9dVar.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    b9dVar.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    b9dVar.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    b9dVar.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    b9dVar.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    b9dVar.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    b9dVar.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    b9dVar.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    b9dVar.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    b9dVar.readEnumList(arrayList);
                    ub = (UB) p7e.B(obj, number, arrayList, hVar.d.getEnumType(), ub, k2hVar);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + hVar.d.getLiteType());
            }
            ch5Var.setField(hVar.d, arrayList);
        } else {
            if (hVar.getLiteType() != kwh.b.Y) {
                switch (a.a[hVar.getLiteType().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(b9dVar.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(b9dVar.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(b9dVar.readInt64());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(b9dVar.readUInt64());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(b9dVar.readInt32());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(b9dVar.readFixed64());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(b9dVar.readFixed32());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(b9dVar.readBool());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(b9dVar.readUInt32());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(b9dVar.readSFixed32());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(b9dVar.readSFixed64());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(b9dVar.readSInt32());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(b9dVar.readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = b9dVar.readBytes();
                        break;
                    case 16:
                        objValueOf = b9dVar.readString();
                        break;
                    case 17:
                        if (!hVar.isRepeated()) {
                            Object field2 = ch5Var.getField(hVar.d);
                            if (field2 instanceof nq6) {
                                b7e b7eVarSchemaFor = dzc.getInstance().schemaFor(field2);
                                if (!((nq6) field2).E()) {
                                    Object objNewInstance = b7eVarSchemaFor.newInstance();
                                    b7eVarSchemaFor.mergeFrom(objNewInstance, field2);
                                    ch5Var.setField(hVar.d, objNewInstance);
                                    field2 = objNewInstance;
                                }
                                b9dVar.mergeGroupField(field2, b7eVarSchemaFor, r75Var);
                                return ub;
                            }
                        }
                        objValueOf = b9dVar.readGroup(hVar.getMessageDefaultInstance().getClass(), r75Var);
                        break;
                    case 18:
                        if (!hVar.isRepeated()) {
                            Object field3 = ch5Var.getField(hVar.d);
                            if (field3 instanceof nq6) {
                                b7e b7eVarSchemaFor2 = dzc.getInstance().schemaFor(field3);
                                if (!((nq6) field3).E()) {
                                    Object objNewInstance2 = b7eVarSchemaFor2.newInstance();
                                    b7eVarSchemaFor2.mergeFrom(objNewInstance2, field3);
                                    ch5Var.setField(hVar.d, objNewInstance2);
                                    field3 = objNewInstance2;
                                }
                                b9dVar.mergeMessageField(field3, b7eVarSchemaFor2, r75Var);
                                return ub;
                            }
                        }
                        objValueOf = b9dVar.readMessage(hVar.getMessageDefaultInstance().getClass(), r75Var);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int int32 = b9dVar.readInt32();
                if (hVar.d.getEnumType().findValueByNumber(int32) == null) {
                    return (UB) p7e.I(obj, number, int32, ub, k2hVar);
                }
                objValueOf = Integer.valueOf(int32);
            }
            if (hVar.isRepeated()) {
                ch5Var.addRepeatedField(hVar.d, objValueOf);
            } else {
                int i = a.a[hVar.getLiteType().ordinal()];
                if ((i == 17 || i == 18) && (field = ch5Var.getField(hVar.d)) != null) {
                    objValueOf = cx7.d(field, objValueOf);
                }
                ch5Var.setField(hVar.d, objValueOf);
            }
        }
        return ub;
    }

    @Override // defpackage.t75
    public void h(b9d reader, Object extensionObject, r75 extensionRegistry, ch5<nq6.g> extensions) throws IOException {
        nq6.h hVar = (nq6.h) extensionObject;
        extensions.setField(hVar.d, reader.readMessage(hVar.getMessageDefaultInstance().getClass(), extensionRegistry));
    }

    @Override // defpackage.t75
    public void i(ui1 data, Object extensionObject, r75 extensionRegistry, ch5<nq6.g> extensions) throws IOException {
        nq6.h hVar = (nq6.h) extensionObject;
        mca.a aVarNewBuilderForType = hVar.getMessageDefaultInstance().newBuilderForType();
        o42 o42VarNewCodedInput = data.newCodedInput();
        aVarNewBuilderForType.mergeFrom(o42VarNewCodedInput, extensionRegistry);
        extensions.setField(hVar.d, aVarNewBuilderForType.buildPartial());
        o42VarNewCodedInput.checkLastTagWas(0);
    }

    @Override // defpackage.t75
    public void j(szh writer, Map.Entry<?, ?> extension) throws IOException {
        nq6.g gVar = (nq6.g) extension.getKey();
        if (!gVar.isRepeated()) {
            switch (a.a[gVar.getLiteType().ordinal()]) {
                case 1:
                    writer.writeDouble(gVar.getNumber(), ((Double) extension.getValue()).doubleValue());
                    break;
                case 2:
                    writer.writeFloat(gVar.getNumber(), ((Float) extension.getValue()).floatValue());
                    break;
                case 3:
                    writer.writeInt64(gVar.getNumber(), ((Long) extension.getValue()).longValue());
                    break;
                case 4:
                    writer.writeUInt64(gVar.getNumber(), ((Long) extension.getValue()).longValue());
                    break;
                case 5:
                    writer.writeInt32(gVar.getNumber(), ((Integer) extension.getValue()).intValue());
                    break;
                case 6:
                    writer.writeFixed64(gVar.getNumber(), ((Long) extension.getValue()).longValue());
                    break;
                case 7:
                    writer.writeFixed32(gVar.getNumber(), ((Integer) extension.getValue()).intValue());
                    break;
                case 8:
                    writer.writeBool(gVar.getNumber(), ((Boolean) extension.getValue()).booleanValue());
                    break;
                case 9:
                    writer.writeUInt32(gVar.getNumber(), ((Integer) extension.getValue()).intValue());
                    break;
                case 10:
                    writer.writeSFixed32(gVar.getNumber(), ((Integer) extension.getValue()).intValue());
                    break;
                case 11:
                    writer.writeSFixed64(gVar.getNumber(), ((Long) extension.getValue()).longValue());
                    break;
                case 12:
                    writer.writeSInt32(gVar.getNumber(), ((Integer) extension.getValue()).intValue());
                    break;
                case 13:
                    writer.writeSInt64(gVar.getNumber(), ((Long) extension.getValue()).longValue());
                    break;
                case 14:
                    writer.writeInt32(gVar.getNumber(), ((Integer) extension.getValue()).intValue());
                    break;
                case 15:
                    writer.writeBytes(gVar.getNumber(), (ui1) extension.getValue());
                    break;
                case 16:
                    writer.writeString(gVar.getNumber(), (String) extension.getValue());
                    break;
                case 17:
                    writer.writeGroup(gVar.getNumber(), extension.getValue(), dzc.getInstance().schemaFor((Class) extension.getValue().getClass()));
                    break;
                case 18:
                    writer.writeMessage(gVar.getNumber(), extension.getValue(), dzc.getInstance().schemaFor((Class) extension.getValue().getClass()));
                    break;
            }
        }
        switch (a.a[gVar.getLiteType().ordinal()]) {
            case 1:
                p7e.writeDoubleList(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 2:
                p7e.writeFloatList(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 3:
                p7e.writeInt64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 4:
                p7e.writeUInt64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 5:
                p7e.writeInt32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 6:
                p7e.writeFixed64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 7:
                p7e.writeFixed32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 8:
                p7e.writeBoolList(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 9:
                p7e.writeUInt32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 10:
                p7e.writeSFixed32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 11:
                p7e.writeSFixed64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 12:
                p7e.writeSInt32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 13:
                p7e.writeSInt64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 14:
                p7e.writeInt32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 15:
                p7e.writeBytesList(gVar.getNumber(), (List) extension.getValue(), writer);
                break;
            case 16:
                p7e.writeStringList(gVar.getNumber(), (List) extension.getValue(), writer);
                break;
            case 17:
                List list = (List) extension.getValue();
                if (list != null && !list.isEmpty()) {
                    p7e.writeGroupList(gVar.getNumber(), (List) extension.getValue(), writer, dzc.getInstance().schemaFor((Class) list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) extension.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    p7e.writeMessageList(gVar.getNumber(), (List) extension.getValue(), writer, dzc.getInstance().schemaFor((Class) list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.t75
    public void k(Object message, ch5<nq6.g> extensions) {
        ((nq6.e) message).extensions = extensions;
    }
}
