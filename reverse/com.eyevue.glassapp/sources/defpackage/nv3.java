package defpackage;

import android.util.SparseArray;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class nv3 implements gtg.c {
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 4;
    public static final int f = 8;
    public static final int g = 16;
    public static final int h = 32;
    public static final int i = 64;
    public static final int j = 134;
    public final int a;
    public final List<androidx.media3.common.a> b;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public nv3() {
        this(0);
    }

    private dce buildSeiReader(gtg.b bVar) {
        return new dce(getClosedCaptionFormats(bVar), hfa.p);
    }

    private h7h buildUserDataReader(gtg.b bVar) {
        return new h7h(getClosedCaptionFormats(bVar), hfa.p);
    }

    private List<androidx.media3.common.a> getClosedCaptionFormats(gtg.b bVar) {
        String str;
        int i2;
        if (isSet(32)) {
            return this.b;
        }
        o0c o0cVar = new o0c(bVar.e);
        List<androidx.media3.common.a> arrayList = this.b;
        while (o0cVar.bytesLeft() > 0) {
            int unsignedByte = o0cVar.readUnsignedByte();
            int position = o0cVar.getPosition() + o0cVar.readUnsignedByte();
            if (unsignedByte == 134) {
                arrayList = new ArrayList<>();
                int unsignedByte2 = o0cVar.readUnsignedByte() & 31;
                for (int i3 = 0; i3 < unsignedByte2; i3++) {
                    String string = o0cVar.readString(3);
                    int unsignedByte3 = o0cVar.readUnsignedByte();
                    boolean z = (unsignedByte3 & 128) != 0;
                    if (z) {
                        i2 = unsignedByte3 & 63;
                        str = hfa.A0;
                    } else {
                        str = hfa.z0;
                        i2 = 1;
                    }
                    byte unsignedByte4 = (byte) o0cVar.readUnsignedByte();
                    o0cVar.skipBytes(1);
                    arrayList.add(new androidx.media3.common.a.b().setSampleMimeType(str).setLanguage(string).setAccessibilityChannel(i2).setInitializationData(z ? m42.buildCea708InitializationData((unsignedByte4 & 64) != 0) : null).build());
                }
            }
            o0cVar.setPosition(position);
        }
        return arrayList;
    }

    private boolean isSet(int i2) {
        return (i2 & this.a) != 0;
    }

    @Override // gtg.c
    public SparseArray<gtg> createInitialPayloadReaders() {
        return new SparseArray<>();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    @Override // gtg.c
    @l1b
    public gtg createPayloadReader(int i2, gtg.b bVar) {
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return new rbc(new yka(bVar.b, bVar.getRoleFlags(), hfa.p));
            }
            if (i2 == 21) {
                return new rbc(new ie7(hfa.p));
            }
            if (i2 == 27) {
                if (isSet(4)) {
                    return null;
                }
                return new rbc(new m17(buildSeiReader(bVar), isSet(1), isSet(8), hfa.p));
            }
            if (i2 == 36) {
                return new rbc(new n17(buildSeiReader(bVar), hfa.p));
            }
            if (i2 == 45) {
                return new rbc(new ala(hfa.p));
            }
            if (i2 == 89) {
                return new rbc(new sl4(bVar.d, hfa.p));
            }
            if (i2 == 172) {
                return new rbc(new a6(bVar.b, bVar.getRoleFlags(), hfa.p));
            }
            if (i2 == 257) {
                return new cbe(new o1c(hfa.R0, hfa.p));
            }
            if (i2 != 138) {
                if (i2 == 139) {
                    return new rbc(new rk4(bVar.b, bVar.getRoleFlags(), rk4.A, hfa.p));
                }
                switch (i2) {
                    case 15:
                        if (isSet(2)) {
                            return null;
                        }
                        return new rbc(new bi(false, bVar.b, bVar.getRoleFlags(), hfa.p));
                    case 16:
                        return new rbc(new l17(buildUserDataReader(bVar), hfa.p));
                    case 17:
                        if (isSet(2)) {
                            return null;
                        }
                        return new rbc(new uh8(bVar.b, bVar.getRoleFlags(), hfa.p));
                    default:
                        switch (i2) {
                            case 128:
                                break;
                            case 129:
                                return new rbc(new w5(bVar.b, bVar.getRoleFlags(), hfa.p));
                            case 130:
                                if (!isSet(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i2) {
                                    case 134:
                                        if (isSet(16)) {
                                            return null;
                                        }
                                        return new cbe(new o1c(hfa.J0, hfa.p));
                                    case 135:
                                        return new rbc(new w5(bVar.b, bVar.getRoleFlags(), hfa.p));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new rbc(new rk4(bVar.b, bVar.getRoleFlags(), 4096, hfa.p));
        }
        return new rbc(new k17(buildUserDataReader(bVar), hfa.p));
    }

    public nv3(int i2) {
        this(i2, qk7.of());
    }

    public nv3(int i2, List<androidx.media3.common.a> list) {
        this.a = i2;
        this.b = list;
    }
}
