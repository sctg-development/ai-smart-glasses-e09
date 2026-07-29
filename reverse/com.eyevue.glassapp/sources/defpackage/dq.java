package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class dq {

    @AutoValue.Builder
    public static abstract class a {
        @kya
        public abstract dq build();

        @kya
        public abstract a setApplicationBuild(@l1b String str);

        @kya
        public abstract a setCountry(@l1b String str);

        @kya
        public abstract a setDevice(@l1b String str);

        @kya
        public abstract a setFingerprint(@l1b String str);

        @kya
        public abstract a setHardware(@l1b String str);

        @kya
        public abstract a setLocale(@l1b String str);

        @kya
        public abstract a setManufacturer(@l1b String str);

        @kya
        public abstract a setMccMnc(@l1b String str);

        @kya
        public abstract a setModel(@l1b String str);

        @kya
        public abstract a setOsBuild(@l1b String str);

        @kya
        public abstract a setProduct(@l1b String str);

        @kya
        public abstract a setSdkVersion(@l1b Integer num);
    }

    @kya
    public static a builder() {
        return new rh0.b();
    }

    @l1b
    public abstract String getApplicationBuild();

    @l1b
    public abstract String getCountry();

    @l1b
    public abstract String getDevice();

    @l1b
    public abstract String getFingerprint();

    @l1b
    public abstract String getHardware();

    @l1b
    public abstract String getLocale();

    @l1b
    public abstract String getManufacturer();

    @l1b
    public abstract String getMccMnc();

    @l1b
    public abstract String getModel();

    @l1b
    public abstract String getOsBuild();

    @l1b
    public abstract String getProduct();

    @l1b
    public abstract Integer getSdkVersion();
}
