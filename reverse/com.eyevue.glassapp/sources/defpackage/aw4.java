package defpackage;

import androidx.lifecycle.x;
import java.lang.Enum;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nEnums.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumSerializer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,148:1\n13409#2,2:149\n*S KotlinDebug\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumSerializer\n*L\n120#1:149,2\n*E\n"})
@o1d
public final class aw4<T extends Enum<T>> implements tc8<T> {

    @dza
    public final T[] a;

    @k1b
    public hhe b;

    @dza
    public final kk8 c;

    public aw4(@dza final String str, @dza T[] tArr) {
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(tArr, x.g);
        this.a = tArr;
        this.c = mm8.lazy(new dm6() { // from class: zv4
            @Override // defpackage.dm6
            public final Object invoke() {
                return aw4.descriptor_delegate$lambda$0(this.a, str);
            }
        });
    }

    private final hhe createUnmarkedDescriptor(String str) {
        ov4 ov4Var = new ov4(str, this.a.length);
        for (T t : this.a) {
            ojc.addElement$default(ov4Var, t.name(), false, 2, null);
        }
        return ov4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final hhe descriptor_delegate$lambda$0(aw4 aw4Var, String str) {
        hhe hheVar = aw4Var.b;
        return hheVar == null ? aw4Var.createUnmarkedDescriptor(str) : hheVar;
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return (hhe) this.c.getValue();
    }

    @dza
    public String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().getSerialName() + '>';
    }

    @Override // defpackage.t04
    @dza
    public T deserialize(@dza vj3 vj3Var) {
        t08.checkNotNullParameter(vj3Var, "decoder");
        int iDecodeEnum = vj3Var.decodeEnum(getDescriptor());
        if (iDecodeEnum >= 0) {
            T[] tArr = this.a;
            if (iDecodeEnum < tArr.length) {
                return tArr[iDecodeEnum];
            }
        }
        throw new fie(iDecodeEnum + " is not among valid " + getDescriptor().getSerialName() + " enum values, values size is " + this.a.length);
    }

    @Override // defpackage.gie
    public void serialize(@dza et4 et4Var, @dza T t) {
        t08.checkNotNullParameter(et4Var, "encoder");
        t08.checkNotNullParameter(t, "value");
        int iIndexOf = a80.indexOf(this.a, t);
        if (iIndexOf != -1) {
            et4Var.encodeEnum(getDescriptor(), iIndexOf);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(t);
        sb.append(" is not a valid enum ");
        sb.append(getDescriptor().getSerialName());
        sb.append(", must be one of ");
        String string = Arrays.toString(this.a);
        t08.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        throw new fie(sb.toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public aw4(@dza String str, @dza T[] tArr, @dza hhe hheVar) {
        this(str, tArr);
        t08.checkNotNullParameter(str, "serialName");
        t08.checkNotNullParameter(tArr, x.g);
        t08.checkNotNullParameter(hheVar, "descriptor");
        this.b = hheVar;
    }
}
