package defpackage;

import android.util.SparseArray;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class gj2 {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract gj2 build();

        @kya
        public abstract a setPrivacyContext(@l1b e85 e85Var);

        @kya
        public abstract a setProductIdOrigin(@l1b b bVar);
    }

    public enum b {
        NOT_SET(0),
        EVENT_OVERRIDE(5);

        public static final SparseArray<b> d;
        public final int a;

        static {
            b bVar = NOT_SET;
            b bVar2 = EVENT_OVERRIDE;
            SparseArray<b> sparseArray = new SparseArray<>();
            d = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(5, bVar2);
        }

        b(int i) {
            this.a = i;
        }

        @l1b
        public static b forNumber(int i) {
            return d.get(i);
        }

        public int getValue() {
            return this.a;
        }
    }

    @kya
    public static a builder() {
        return new wh0.b();
    }

    @l1b
    public abstract e85 getPrivacyContext();

    @l1b
    public abstract b getProductIdOrigin();
}
