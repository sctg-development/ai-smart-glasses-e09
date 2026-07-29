package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public String a;
    public a b;

    public static class a {
        public List<b> a;
        public boolean b;

        public List<b> getMessages() {
            return this.a;
        }

        public boolean isEnableSearch() {
            return this.b;
        }

        public void setEnableSearch(boolean z) {
            this.b = z;
        }

        public void setMessages(List<b> list) {
            this.a = list;
        }
    }

    public static class b {
        public String a;
        public String b;

        public String getContent() {
            return this.b;
        }

        public String getRole() {
            return this.a;
        }

        public void setContent(String str) {
            this.b = str;
        }

        public void setRole(String str) {
            this.a = str;
        }
    }

    public String getCommand() {
        return this.a;
    }

    public a getData() {
        return this.b;
    }

    public void setCommand(String str) {
        this.a = str;
    }

    public void setData(a aVar) {
        this.b = aVar;
    }
}
