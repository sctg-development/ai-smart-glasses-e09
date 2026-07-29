package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class c59 {

    @l1b
    public final Integer a;

    @l1b
    public final Integer b;

    @l1b
    public final Integer c;

    @l1b
    public final Boolean d;

    @l1b
    public final Boolean e;

    @l1b
    public final b f;

    public static class a {

        @l1b
        public Integer a;

        @l1b
        public Integer b;

        @l1b
        public Integer c;

        @l1b
        public Boolean d;

        @l1b
        public Boolean e;

        @l1b
        public b f;

        public c59 build() {
            return new c59(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        public a setLogLevel(@l1b Integer num) {
            this.a = num;
            return this;
        }

        public a setLogger(@l1b b bVar) {
            this.f = bVar;
            return this;
        }

        public a setMacAddressLogSetting(@l1b Integer num) {
            this.b = num;
            return this;
        }

        public a setShouldLogAttributeValues(@l1b Boolean bool) {
            this.d = bool;
            return this;
        }

        public a setShouldLogScannedPeripherals(@l1b Boolean bool) {
            this.e = bool;
            return this;
        }

        public a setUuidsLogSetting(@l1b Integer num) {
            this.c = num;
            return this;
        }
    }

    public interface b {
        void log(int i, String str, String str2);
    }

    public c59(@l1b Integer num, @l1b Integer num2, @l1b Integer num3, @l1b Boolean bool, @l1b Boolean bool2, @l1b b bVar) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.d = bool;
        this.e = bool2;
        this.f = bVar;
    }

    @l1b
    public Integer getLogLevel() {
        return this.a;
    }

    @l1b
    public b getLogger() {
        return this.f;
    }

    @l1b
    public Integer getMacAddressLogSetting() {
        return this.b;
    }

    @l1b
    public Boolean getShouldLogAttributeValues() {
        return this.d;
    }

    @l1b
    public Boolean getShouldLogScannedPeripherals() {
        return this.e;
    }

    @l1b
    public Integer getUuidLogSetting() {
        return this.c;
    }

    public String toString() {
        return "LogOptions{logLevel=" + this.a + ", macAddressLogSetting=" + this.b + ", uuidLogSetting=" + this.c + ", shouldLogAttributeValues=" + this.d + ", shouldLogScannedPeripherals=" + this.e + ", logger=" + this.f + '}';
    }
}
