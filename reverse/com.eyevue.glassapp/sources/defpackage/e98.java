package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@j65
public interface e98 {

    @dza
    public static final a a = a.a;

    @p9f({"SMAP\nJsonNamingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonNamingStrategy.kt\nkotlinx/serialization/json/JsonNamingStrategy$Builtins\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1179#2:179\n1180#2:181\n1#3:180\n*S KotlinDebug\n*F\n+ 1 JsonNamingStrategy.kt\nkotlinx/serialization/json/JsonNamingStrategy$Builtins\n*L\n149#1:179\n149#1:181\n*E\n"})
    @j65
    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final e98 b = new b();

        @dza
        public static final e98 c = new C0336a();

        /* JADX INFO: renamed from: e98$a$a, reason: collision with other inner class name */
        public static final class C0336a implements e98 {
            @Override // defpackage.e98
            public String serialNameForJson(hhe hheVar, int i, String str) {
                t08.checkNotNullParameter(hheVar, "descriptor");
                t08.checkNotNullParameter(str, "serialName");
                return a.a.convertCamelCase(str, '-');
            }

            public String toString() {
                return "kotlinx.serialization.json.JsonNamingStrategy.KebabCase";
            }
        }

        public static final class b implements e98 {
            @Override // defpackage.e98
            public String serialNameForJson(hhe hheVar, int i, String str) {
                t08.checkNotNullParameter(hheVar, "descriptor");
                t08.checkNotNullParameter(str, "serialName");
                return a.a.convertCamelCase(str, '_');
            }

            public String toString() {
                return "kotlinx.serialization.json.JsonNamingStrategy.SnakeCase";
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String convertCamelCase(String str, char c2) {
            StringBuilder sb = new StringBuilder(str.length() * 2);
            Character chValueOf = null;
            int i = 0;
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    if (i == 0 && sb.length() > 0 && gmf.last(sb) != c2) {
                        sb.append(c2);
                    }
                    if (chValueOf != null) {
                        sb.append(chValueOf.charValue());
                    }
                    i++;
                    chValueOf = Character.valueOf(Character.toLowerCase(cCharAt));
                } else {
                    if (chValueOf != null) {
                        if (i > 1 && Character.isLetter(cCharAt)) {
                            sb.append(c2);
                        }
                        sb.append(chValueOf.charValue());
                        chValueOf = null;
                        i = 0;
                    }
                    sb.append(cCharAt);
                }
            }
            if (chValueOf != null) {
                sb.append(chValueOf.charValue());
            }
            String string = sb.toString();
            t08.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @j65
        public static /* synthetic */ void getKebabCase$annotations() {
        }

        @j65
        public static /* synthetic */ void getSnakeCase$annotations() {
        }

        @dza
        public final e98 getKebabCase() {
            return c;
        }

        @dza
        public final e98 getSnakeCase() {
            return b;
        }
    }

    @dza
    String serialNameForJson(@dza hhe hheVar, int i, @dza String str);
}
