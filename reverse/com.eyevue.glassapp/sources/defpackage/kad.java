package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class kad {
    public String a;
    public List<a> b;

    public static class a {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        public String getBoundary() {
            return this.e;
        }

        public String getLabel() {
            return this.c;
        }

        public String getPinyin() {
            return this.d;
        }

        public String getSc() {
            return this.a;
        }

        public String getW() {
            return this.b;
        }

        public void setBoundary(String str) {
            this.e = str;
        }

        public void setLabel(String str) {
            this.c = str;
        }

        public void setPinyin(String str) {
            this.d = str;
        }

        public void setSc(String str) {
            this.a = str;
        }

        public void setW(String str) {
            this.b = str;
        }
    }

    public String getSc() {
        return this.a;
    }

    public List<a> getWs() {
        return this.b;
    }

    public void setSc(String str) {
        this.a = str;
    }

    public void setWs(List<a> list) {
        this.b = list;
    }
}
