package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface i04 {
    public static final i04 a = new a();

    public static final class a implements i04 {
        @Override // defpackage.i04
        public i04 appendDescriptionOf(hee heeVar) {
            return this;
        }

        @Override // defpackage.i04
        public i04 appendList(String str, String str2, String str3, Iterable<? extends hee> iterable) {
            return this;
        }

        @Override // defpackage.i04
        public i04 appendText(String str) {
            return this;
        }

        @Override // defpackage.i04
        public i04 appendValue(Object obj) {
            return this;
        }

        @Override // defpackage.i04
        public <T> i04 appendValueList(String str, String str2, String str3, T... tArr) {
            return this;
        }

        public String toString() {
            return "";
        }

        @Override // defpackage.i04
        public <T> i04 appendValueList(String str, String str2, String str3, Iterable<T> iterable) {
            return this;
        }
    }

    i04 appendDescriptionOf(hee heeVar);

    i04 appendList(String str, String str2, String str3, Iterable<? extends hee> iterable);

    i04 appendText(String str);

    i04 appendValue(Object obj);

    <T> i04 appendValueList(String str, String str2, String str3, Iterable<T> iterable);

    <T> i04 appendValueList(String str, String str2, String str3, T... tArr);
}
