package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public final class v75 extends u75<mq6.g> {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[jwh.b.values().length];
            a = iArr;
            try {
                iArr[jwh.b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[jwh.b.d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[jwh.b.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[jwh.b.f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[jwh.b.m.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[jwh.b.C.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[jwh.b.F.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[jwh.b.H.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[jwh.b.X.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[jwh.b.Z.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[jwh.b.g1.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[jwh.b.h1.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[jwh.b.i1.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[jwh.b.Y.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[jwh.b.Q.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[jwh.b.L.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[jwh.b.M.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[jwh.b.N.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // defpackage.u75
    public int a(Map.Entry<?, ?> extension) {
        return ((mq6.g) extension.getKey()).getNumber();
    }

    @Override // defpackage.u75
    public Object b(q75 extensionRegistry, lca defaultInstance, int number) {
        return extensionRegistry.findLiteExtensionByNumber(defaultInstance, number);
    }

    @Override // defpackage.u75
    public bh5<mq6.g> c(Object message) {
        return ((mq6.e) message).extensions;
    }

    @Override // defpackage.u75
    public bh5<mq6.g> d(Object message) {
        return ((mq6.e) message).i0();
    }

    @Override // defpackage.u75
    public boolean e(lca prototype) {
        return prototype instanceof mq6.e;
    }

    @Override // defpackage.u75
    public void f(Object message) {
        c(message).makeImmutable();
    }

    @Override // defpackage.u75
    public <UT, UB> UB g(Object obj, c9d c9dVar, Object obj2, q75 q75Var, bh5<mq6.g> bh5Var, UB ub, l2h<UT, UB> l2hVar) throws IOException {
        Object objValueOf;
        Object field;
        ArrayList arrayList;
        mq6.h hVar = (mq6.h) obj2;
        int number = hVar.getNumber();
        if (hVar.d.isRepeated() && hVar.d.isPacked()) {
            switch (a.a[hVar.getLiteType().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    c9dVar.readDoubleList(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    c9dVar.readFloatList(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    c9dVar.readInt64List(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    c9dVar.readUInt64List(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    c9dVar.readInt32List(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    c9dVar.readFixed64List(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    c9dVar.readFixed32List(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    c9dVar.readBoolList(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    c9dVar.readUInt32List(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    c9dVar.readSFixed32List(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    c9dVar.readSFixed64List(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    c9dVar.readSInt32List(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    c9dVar.readSInt64List(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    c9dVar.readEnumList(arrayList);
                    ub = (UB) q7e.B(obj, number, arrayList, hVar.d.getEnumType(), ub, l2hVar);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + hVar.d.getLiteType());
            }
            bh5Var.setField(hVar.d, arrayList);
        } else {
            if (hVar.getLiteType() != jwh.b.Y) {
                switch (a.a[hVar.getLiteType().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(c9dVar.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(c9dVar.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(c9dVar.readInt64());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(c9dVar.readUInt64());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(c9dVar.readInt32());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(c9dVar.readFixed64());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(c9dVar.readFixed32());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(c9dVar.readBool());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(c9dVar.readUInt32());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(c9dVar.readSFixed32());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(c9dVar.readSFixed64());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(c9dVar.readSInt32());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(c9dVar.readSInt64());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = c9dVar.readBytes();
                        break;
                    case 16:
                        objValueOf = c9dVar.readString();
                        break;
                    case 17:
                        if (!hVar.isRepeated()) {
                            Object field2 = bh5Var.getField(hVar.d);
                            if (field2 instanceof mq6) {
                                c7e c7eVarSchemaFor = ezc.getInstance().schemaFor(field2);
                                if (!((mq6) field2).D()) {
                                    Object objNewInstance = c7eVarSchemaFor.newInstance();
                                    c7eVarSchemaFor.mergeFrom(objNewInstance, field2);
                                    bh5Var.setField(hVar.d, objNewInstance);
                                    field2 = objNewInstance;
                                }
                                c9dVar.mergeGroupField(field2, c7eVarSchemaFor, q75Var);
                                return ub;
                            }
                        }
                        objValueOf = c9dVar.readGroup(hVar.getMessageDefaultInstance().getClass(), q75Var);
                        break;
                    case 18:
                        if (!hVar.isRepeated()) {
                            Object field3 = bh5Var.getField(hVar.d);
                            if (field3 instanceof mq6) {
                                c7e c7eVarSchemaFor2 = ezc.getInstance().schemaFor(field3);
                                if (!((mq6) field3).D()) {
                                    Object objNewInstance2 = c7eVarSchemaFor2.newInstance();
                                    c7eVarSchemaFor2.mergeFrom(objNewInstance2, field3);
                                    bh5Var.setField(hVar.d, objNewInstance2);
                                    field3 = objNewInstance2;
                                }
                                c9dVar.mergeMessageField(field3, c7eVarSchemaFor2, q75Var);
                                return ub;
                            }
                        }
                        objValueOf = c9dVar.readMessage(hVar.getMessageDefaultInstance().getClass(), q75Var);
                        break;
                    default:
                        objValueOf = null;
                        break;
                }
            } else {
                int int32 = c9dVar.readInt32();
                if (hVar.d.getEnumType().findValueByNumber(int32) == null) {
                    return (UB) q7e.I(obj, number, int32, ub, l2hVar);
                }
                objValueOf = Integer.valueOf(int32);
            }
            if (hVar.isRepeated()) {
                bh5Var.addRepeatedField(hVar.d, objValueOf);
            } else {
                int i = a.a[hVar.getLiteType().ordinal()];
                if ((i == 17 || i == 18) && (field = bh5Var.getField(hVar.d)) != null) {
                    objValueOf = bx7.d(field, objValueOf);
                }
                bh5Var.setField(hVar.d, objValueOf);
            }
        }
        return ub;
    }

    @Override // defpackage.u75
    public void h(c9d reader, Object extensionObject, q75 extensionRegistry, bh5<mq6.g> extensions) throws IOException {
        mq6.h hVar = (mq6.h) extensionObject;
        extensions.setField(hVar.d, reader.readMessage(hVar.getMessageDefaultInstance().getClass(), extensionRegistry));
    }

    @Override // defpackage.u75
    public void i(vi1 data, Object extensionObject, q75 extensionRegistry, bh5<mq6.g> extensions) throws IOException {
        mq6.h hVar = (mq6.h) extensionObject;
        lca.a aVarNewBuilderForType = hVar.getMessageDefaultInstance().newBuilderForType();
        n42 n42VarNewCodedInput = data.newCodedInput();
        aVarNewBuilderForType.mergeFrom(n42VarNewCodedInput, extensionRegistry);
        extensions.setField(hVar.d, aVarNewBuilderForType.buildPartial());
        n42VarNewCodedInput.checkLastTagWas(0);
    }

    @Override // defpackage.u75
    public void j(rzh writer, Map.Entry<?, ?> extension) throws IOException {
        mq6.g gVar = (mq6.g) extension.getKey();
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
                    writer.writeBytes(gVar.getNumber(), (vi1) extension.getValue());
                    break;
                case 16:
                    writer.writeString(gVar.getNumber(), (String) extension.getValue());
                    break;
                case 17:
                    writer.writeGroup(gVar.getNumber(), extension.getValue(), ezc.getInstance().schemaFor((Class) extension.getValue().getClass()));
                    break;
                case 18:
                    writer.writeMessage(gVar.getNumber(), extension.getValue(), ezc.getInstance().schemaFor((Class) extension.getValue().getClass()));
                    break;
            }
        }
        switch (a.a[gVar.getLiteType().ordinal()]) {
            case 1:
                q7e.writeDoubleList(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 2:
                q7e.writeFloatList(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 3:
                q7e.writeInt64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 4:
                q7e.writeUInt64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 5:
                q7e.writeInt32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 6:
                q7e.writeFixed64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 7:
                q7e.writeFixed32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 8:
                q7e.writeBoolList(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 9:
                q7e.writeUInt32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 10:
                q7e.writeSFixed32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 11:
                q7e.writeSFixed64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 12:
                q7e.writeSInt32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 13:
                q7e.writeSInt64List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 14:
                q7e.writeInt32List(gVar.getNumber(), (List) extension.getValue(), writer, gVar.isPacked());
                break;
            case 15:
                q7e.writeBytesList(gVar.getNumber(), (List) extension.getValue(), writer);
                break;
            case 16:
                q7e.writeStringList(gVar.getNumber(), (List) extension.getValue(), writer);
                break;
            case 17:
                List list = (List) extension.getValue();
                if (list != null && !list.isEmpty()) {
                    q7e.writeGroupList(gVar.getNumber(), (List) extension.getValue(), writer, ezc.getInstance().schemaFor((Class) list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) extension.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    q7e.writeMessageList(gVar.getNumber(), (List) extension.getValue(), writer, ezc.getInstance().schemaFor((Class) list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.u75
    public void k(Object message, bh5<mq6.g> extensions) {
        ((mq6.e) message).extensions = extensions;
    }
}
