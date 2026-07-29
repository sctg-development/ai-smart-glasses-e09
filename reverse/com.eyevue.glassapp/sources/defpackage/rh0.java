package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class rh0 extends dq {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;

    public static final class b extends dq.a {
        public Integer a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;

        @Override // dq.a
        public dq build() {
            return new rh0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }

        @Override // dq.a
        public dq.a setApplicationBuild(@l1b String str) {
            this.l = str;
            return this;
        }

        @Override // dq.a
        public dq.a setCountry(@l1b String str) {
            this.j = str;
            return this;
        }

        @Override // dq.a
        public dq.a setDevice(@l1b String str) {
            this.d = str;
            return this;
        }

        @Override // dq.a
        public dq.a setFingerprint(@l1b String str) {
            this.h = str;
            return this;
        }

        @Override // dq.a
        public dq.a setHardware(@l1b String str) {
            this.c = str;
            return this;
        }

        @Override // dq.a
        public dq.a setLocale(@l1b String str) {
            this.i = str;
            return this;
        }

        @Override // dq.a
        public dq.a setManufacturer(@l1b String str) {
            this.g = str;
            return this;
        }

        @Override // dq.a
        public dq.a setMccMnc(@l1b String str) {
            this.k = str;
            return this;
        }

        @Override // dq.a
        public dq.a setModel(@l1b String str) {
            this.b = str;
            return this;
        }

        @Override // dq.a
        public dq.a setOsBuild(@l1b String str) {
            this.f = str;
            return this;
        }

        @Override // dq.a
        public dq.a setProduct(@l1b String str) {
            this.e = str;
            return this;
        }

        @Override // dq.a
        public dq.a setSdkVersion(@l1b Integer num) {
            this.a = num;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dq)) {
            return false;
        }
        dq dqVar = (dq) obj;
        Integer num = this.a;
        if (num != null ? num.equals(dqVar.getSdkVersion()) : dqVar.getSdkVersion() == null) {
            String str = this.b;
            if (str != null ? str.equals(dqVar.getModel()) : dqVar.getModel() == null) {
                String str2 = this.c;
                if (str2 != null ? str2.equals(dqVar.getHardware()) : dqVar.getHardware() == null) {
                    String str3 = this.d;
                    if (str3 != null ? str3.equals(dqVar.getDevice()) : dqVar.getDevice() == null) {
                        String str4 = this.e;
                        if (str4 != null ? str4.equals(dqVar.getProduct()) : dqVar.getProduct() == null) {
                            String str5 = this.f;
                            if (str5 != null ? str5.equals(dqVar.getOsBuild()) : dqVar.getOsBuild() == null) {
                                String str6 = this.g;
                                if (str6 != null ? str6.equals(dqVar.getManufacturer()) : dqVar.getManufacturer() == null) {
                                    String str7 = this.h;
                                    if (str7 != null ? str7.equals(dqVar.getFingerprint()) : dqVar.getFingerprint() == null) {
                                        String str8 = this.i;
                                        if (str8 != null ? str8.equals(dqVar.getLocale()) : dqVar.getLocale() == null) {
                                            String str9 = this.j;
                                            if (str9 != null ? str9.equals(dqVar.getCountry()) : dqVar.getCountry() == null) {
                                                String str10 = this.k;
                                                if (str10 != null ? str10.equals(dqVar.getMccMnc()) : dqVar.getMccMnc() == null) {
                                                    String str11 = this.l;
                                                    if (str11 == null) {
                                                        if (dqVar.getApplicationBuild() == null) {
                                                            return true;
                                                        }
                                                    } else if (str11.equals(dqVar.getApplicationBuild())) {
                                                        return true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.dq
    @l1b
    public String getApplicationBuild() {
        return this.l;
    }

    @Override // defpackage.dq
    @l1b
    public String getCountry() {
        return this.j;
    }

    @Override // defpackage.dq
    @l1b
    public String getDevice() {
        return this.d;
    }

    @Override // defpackage.dq
    @l1b
    public String getFingerprint() {
        return this.h;
    }

    @Override // defpackage.dq
    @l1b
    public String getHardware() {
        return this.c;
    }

    @Override // defpackage.dq
    @l1b
    public String getLocale() {
        return this.i;
    }

    @Override // defpackage.dq
    @l1b
    public String getManufacturer() {
        return this.g;
    }

    @Override // defpackage.dq
    @l1b
    public String getMccMnc() {
        return this.k;
    }

    @Override // defpackage.dq
    @l1b
    public String getModel() {
        return this.b;
    }

    @Override // defpackage.dq
    @l1b
    public String getOsBuild() {
        return this.f;
    }

    @Override // defpackage.dq
    @l1b
    public String getProduct() {
        return this.e;
    }

    @Override // defpackage.dq
    @l1b
    public Integer getSdkVersion() {
        return this.a;
    }

    public int hashCode() {
        Integer num = this.a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str11 = this.l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.a + ", model=" + this.b + ", hardware=" + this.c + ", device=" + this.d + ", product=" + this.e + ", osBuild=" + this.f + ", manufacturer=" + this.g + ", fingerprint=" + this.h + ", locale=" + this.i + ", country=" + this.j + ", mccMnc=" + this.k + ", applicationBuild=" + this.l + qqh.e;
    }

    private rh0(@l1b Integer num, @l1b String str, @l1b String str2, @l1b String str3, @l1b String str4, @l1b String str5, @l1b String str6, @l1b String str7, @l1b String str8, @l1b String str9, @l1b String str10, @l1b String str11) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
    }
}
