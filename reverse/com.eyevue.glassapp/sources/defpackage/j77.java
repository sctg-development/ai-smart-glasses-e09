package defpackage;

import com.iflytek.aikit.core.AiHelper;

/* JADX INFO: loaded from: classes7.dex */
@l65
@nxe(version = "1.9")
public final class j77 {

    @dza
    public static final c d = new c(null);

    @dza
    public static final j77 e;

    @dza
    public static final j77 f;
    public final boolean a;

    @dza
    public final b b;

    @dza
    public final d c;

    public static final class a {
        public boolean a = j77.d.getDefault().getUpperCase();

        @k1b
        public b.a b;

        @k1b
        public d.a c;

        @o1d
        public a() {
        }

        @bq7
        private final void bytes(gm6<? super b.a, u1h> gm6Var) {
            t08.checkNotNullParameter(gm6Var, "builderAction");
            gm6Var.invoke(getBytes());
        }

        @bq7
        private final void number(gm6<? super d.a, u1h> gm6Var) {
            t08.checkNotNullParameter(gm6Var, "builderAction");
            gm6Var.invoke(getNumber());
        }

        @dza
        @o1d
        public final j77 build() {
            b default$kotlin_stdlib;
            d default$kotlin_stdlib2;
            boolean z = this.a;
            b.a aVar = this.b;
            if (aVar == null || (default$kotlin_stdlib = aVar.build$kotlin_stdlib()) == null) {
                default$kotlin_stdlib = b.j.getDefault$kotlin_stdlib();
            }
            d.a aVar2 = this.c;
            if (aVar2 == null || (default$kotlin_stdlib2 = aVar2.build$kotlin_stdlib()) == null) {
                default$kotlin_stdlib2 = d.h.getDefault$kotlin_stdlib();
            }
            return new j77(z, default$kotlin_stdlib, default$kotlin_stdlib2);
        }

        @dza
        public final b.a getBytes() {
            if (this.b == null) {
                this.b = new b.a();
            }
            b.a aVar = this.b;
            t08.checkNotNull(aVar);
            return aVar;
        }

        @dza
        public final d.a getNumber() {
            if (this.c == null) {
                this.c = new d.a();
            }
            d.a aVar = this.c;
            t08.checkNotNull(aVar);
            return aVar;
        }

        public final boolean getUpperCase() {
            return this.a;
        }

        public final void setUpperCase(boolean z) {
            this.a = z;
        }
    }

    public static final class b {

        @dza
        public static final C0438b j = new C0438b(null);

        @dza
        public static final b k = new b(Integer.MAX_VALUE, Integer.MAX_VALUE, ou6.a.d, "", "", "");
        public final int a;
        public final int b;

        @dza
        public final String c;

        @dza
        public final String d;

        @dza
        public final String e;

        @dza
        public final String f;
        public final boolean g;
        public final boolean h;
        public final boolean i;

        public static final class a {
            public int a;
            public int b;

            @dza
            public String c;

            @dza
            public String d;

            @dza
            public String e;

            @dza
            public String f;

            public a() {
                C0438b c0438b = b.j;
                this.a = c0438b.getDefault$kotlin_stdlib().getBytesPerLine();
                this.b = c0438b.getDefault$kotlin_stdlib().getBytesPerGroup();
                this.c = c0438b.getDefault$kotlin_stdlib().getGroupSeparator();
                this.d = c0438b.getDefault$kotlin_stdlib().getByteSeparator();
                this.e = c0438b.getDefault$kotlin_stdlib().getBytePrefix();
                this.f = c0438b.getDefault$kotlin_stdlib().getByteSuffix();
            }

            @dza
            public final b build$kotlin_stdlib() {
                return new b(this.a, this.b, this.c, this.d, this.e, this.f);
            }

            @dza
            public final String getBytePrefix() {
                return this.e;
            }

            @dza
            public final String getByteSeparator() {
                return this.d;
            }

            @dza
            public final String getByteSuffix() {
                return this.f;
            }

            public final int getBytesPerGroup() {
                return this.b;
            }

            public final int getBytesPerLine() {
                return this.a;
            }

            @dza
            public final String getGroupSeparator() {
                return this.c;
            }

            public final void setBytePrefix(@dza String str) {
                t08.checkNotNullParameter(str, "value");
                if (!zlf.contains$default((CharSequence) str, '\n', false, 2, (Object) null) && !zlf.contains$default((CharSequence) str, '\r', false, 2, (Object) null)) {
                    this.e = str;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in bytePrefix, but was " + str);
            }

            public final void setByteSeparator(@dza String str) {
                t08.checkNotNullParameter(str, "value");
                if (!zlf.contains$default((CharSequence) str, '\n', false, 2, (Object) null) && !zlf.contains$default((CharSequence) str, '\r', false, 2, (Object) null)) {
                    this.d = str;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in byteSeparator, but was " + str);
            }

            public final void setByteSuffix(@dza String str) {
                t08.checkNotNullParameter(str, "value");
                if (!zlf.contains$default((CharSequence) str, '\n', false, 2, (Object) null) && !zlf.contains$default((CharSequence) str, '\r', false, 2, (Object) null)) {
                    this.f = str;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in byteSuffix, but was " + str);
            }

            public final void setBytesPerGroup(int i) {
                if (i > 0) {
                    this.b = i;
                    return;
                }
                throw new IllegalArgumentException("Non-positive values are prohibited for bytesPerGroup, but was " + i);
            }

            public final void setBytesPerLine(int i) {
                if (i > 0) {
                    this.a = i;
                    return;
                }
                throw new IllegalArgumentException("Non-positive values are prohibited for bytesPerLine, but was " + i);
            }

            public final void setGroupSeparator(@dza String str) {
                t08.checkNotNullParameter(str, "<set-?>");
                this.c = str;
            }
        }

        /* JADX INFO: renamed from: j77$b$b, reason: collision with other inner class name */
        public static final class C0438b {
            public /* synthetic */ C0438b(oo3 oo3Var) {
                this();
            }

            @dza
            public final b getDefault$kotlin_stdlib() {
                return b.k;
            }

            private C0438b() {
            }
        }

        public b(int i, int i2, @dza String str, @dza String str2, @dza String str3, @dza String str4) {
            t08.checkNotNullParameter(str, "groupSeparator");
            t08.checkNotNullParameter(str2, "byteSeparator");
            t08.checkNotNullParameter(str3, "bytePrefix");
            t08.checkNotNullParameter(str4, "byteSuffix");
            this.a = i;
            this.b = i2;
            this.c = str;
            this.d = str2;
            this.e = str3;
            this.f = str4;
            this.g = i == Integer.MAX_VALUE && i2 == Integer.MAX_VALUE;
            this.h = str3.length() == 0 && str4.length() == 0 && str2.length() <= 1;
            this.i = k77.isCaseSensitive(str) || k77.isCaseSensitive(str2) || k77.isCaseSensitive(str3) || k77.isCaseSensitive(str4);
        }

        @dza
        public final StringBuilder appendOptionsTo$kotlin_stdlib(@dza StringBuilder sb, @dza String str) {
            t08.checkNotNullParameter(sb, "sb");
            t08.checkNotNullParameter(str, "indent");
            sb.append(str);
            sb.append("bytesPerLine = ");
            sb.append(this.a);
            sb.append(",");
            sb.append('\n');
            sb.append(str);
            sb.append("bytesPerGroup = ");
            sb.append(this.b);
            sb.append(",");
            sb.append('\n');
            sb.append(str);
            sb.append("groupSeparator = \"");
            sb.append(this.c);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("byteSeparator = \"");
            sb.append(this.d);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("bytePrefix = \"");
            sb.append(this.e);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("byteSuffix = \"");
            sb.append(this.f);
            sb.append("\"");
            return sb;
        }

        @dza
        public final String getBytePrefix() {
            return this.e;
        }

        @dza
        public final String getByteSeparator() {
            return this.d;
        }

        @dza
        public final String getByteSuffix() {
            return this.f;
        }

        public final int getBytesPerGroup() {
            return this.b;
        }

        public final int getBytesPerLine() {
            return this.a;
        }

        @dza
        public final String getGroupSeparator() {
            return this.c;
        }

        public final boolean getIgnoreCase$kotlin_stdlib() {
            return this.i;
        }

        public final boolean getNoLineAndGroupSeparator$kotlin_stdlib() {
            return this.g;
        }

        public final boolean getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() {
            return this.h;
        }

        @dza
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("BytesHexFormat(");
            sb.append('\n');
            appendOptionsTo$kotlin_stdlib(sb, x88.a).append('\n');
            sb.append(wja.d);
            return sb.toString();
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final j77 getDefault() {
            return j77.e;
        }

        @dza
        public final j77 getUpperCase() {
            return j77.f;
        }

        private c() {
        }
    }

    public static final class d {

        @dza
        public static final b h = new b(null);

        @dza
        public static final d i = new d("", "", false, 1);

        @dza
        public final String a;

        @dza
        public final String b;
        public final boolean c;
        public final int d;
        public final boolean e;
        public final boolean f;
        public final boolean g;

        @p9f({"SMAP\nHexFormat.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HexFormat.kt\nkotlin/text/HexFormat$NumberHexFormat$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,844:1\n1#2:845\n*E\n"})
        public static final class a {

            @dza
            public String a;

            @dza
            public String b;
            public boolean c;
            public int d;

            public a() {
                b bVar = d.h;
                this.a = bVar.getDefault$kotlin_stdlib().getPrefix();
                this.b = bVar.getDefault$kotlin_stdlib().getSuffix();
                this.c = bVar.getDefault$kotlin_stdlib().getRemoveLeadingZeros();
                this.d = bVar.getDefault$kotlin_stdlib().getMinLength();
            }

            @nxe(version = AiHelper.i)
            public static /* synthetic */ void getMinLength$annotations() {
            }

            @dza
            public final d build$kotlin_stdlib() {
                return new d(this.a, this.b, this.c, this.d);
            }

            public final int getMinLength() {
                return this.d;
            }

            @dza
            public final String getPrefix() {
                return this.a;
            }

            public final boolean getRemoveLeadingZeros() {
                return this.c;
            }

            @dza
            public final String getSuffix() {
                return this.b;
            }

            public final void setMinLength(int i) {
                if (i > 0) {
                    this.d = i;
                    return;
                }
                throw new IllegalArgumentException(("Non-positive values are prohibited for minLength, but was " + i).toString());
            }

            public final void setPrefix(@dza String str) {
                t08.checkNotNullParameter(str, "value");
                if (!zlf.contains$default((CharSequence) str, '\n', false, 2, (Object) null) && !zlf.contains$default((CharSequence) str, '\r', false, 2, (Object) null)) {
                    this.a = str;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in prefix, but was " + str);
            }

            public final void setRemoveLeadingZeros(boolean z) {
                this.c = z;
            }

            public final void setSuffix(@dza String str) {
                t08.checkNotNullParameter(str, "value");
                if (!zlf.contains$default((CharSequence) str, '\n', false, 2, (Object) null) && !zlf.contains$default((CharSequence) str, '\r', false, 2, (Object) null)) {
                    this.b = str;
                    return;
                }
                throw new IllegalArgumentException("LF and CR characters are prohibited in suffix, but was " + str);
            }
        }

        public static final class b {
            public /* synthetic */ b(oo3 oo3Var) {
                this();
            }

            @dza
            public final d getDefault$kotlin_stdlib() {
                return d.i;
            }

            private b() {
            }
        }

        public d(@dza String str, @dza String str2, boolean z, int i2) {
            t08.checkNotNullParameter(str, "prefix");
            t08.checkNotNullParameter(str2, "suffix");
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = i2;
            boolean z2 = str.length() == 0 && str2.length() == 0;
            this.e = z2;
            this.f = z2 && i2 == 1;
            this.g = k77.isCaseSensitive(str) || k77.isCaseSensitive(str2);
        }

        @nxe(version = AiHelper.i)
        public static /* synthetic */ void getMinLength$annotations() {
        }

        @dza
        public final StringBuilder appendOptionsTo$kotlin_stdlib(@dza StringBuilder sb, @dza String str) {
            t08.checkNotNullParameter(sb, "sb");
            t08.checkNotNullParameter(str, "indent");
            sb.append(str);
            sb.append("prefix = \"");
            sb.append(this.a);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("suffix = \"");
            sb.append(this.b);
            sb.append("\",");
            sb.append('\n');
            sb.append(str);
            sb.append("removeLeadingZeros = ");
            sb.append(this.c);
            sb.append(g2.g);
            sb.append('\n');
            sb.append(str);
            sb.append("minLength = ");
            sb.append(this.d);
            return sb;
        }

        public final boolean getIgnoreCase$kotlin_stdlib() {
            return this.g;
        }

        public final int getMinLength() {
            return this.d;
        }

        @dza
        public final String getPrefix() {
            return this.a;
        }

        public final boolean getRemoveLeadingZeros() {
            return this.c;
        }

        @dza
        public final String getSuffix() {
            return this.b;
        }

        public final boolean isDigitsOnly$kotlin_stdlib() {
            return this.e;
        }

        public final boolean isDigitsOnlyAndNoPadding$kotlin_stdlib() {
            return this.f;
        }

        @dza
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("NumberHexFormat(");
            sb.append('\n');
            appendOptionsTo$kotlin_stdlib(sb, x88.a).append('\n');
            sb.append(wja.d);
            return sb.toString();
        }
    }

    static {
        b.C0438b c0438b = b.j;
        b default$kotlin_stdlib = c0438b.getDefault$kotlin_stdlib();
        d.b bVar = d.h;
        e = new j77(false, default$kotlin_stdlib, bVar.getDefault$kotlin_stdlib());
        f = new j77(true, c0438b.getDefault$kotlin_stdlib(), bVar.getDefault$kotlin_stdlib());
    }

    public j77(boolean z, @dza b bVar, @dza d dVar) {
        t08.checkNotNullParameter(bVar, "bytes");
        t08.checkNotNullParameter(dVar, "number");
        this.a = z;
        this.b = bVar;
        this.c = dVar;
    }

    @dza
    public final b getBytes() {
        return this.b;
    }

    @dza
    public final d getNumber() {
        return this.c;
    }

    public final boolean getUpperCase() {
        return this.a;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(");
        sb.append('\n');
        sb.append("    upperCase = ");
        sb.append(this.a);
        sb.append(",");
        sb.append('\n');
        sb.append("    bytes = BytesHexFormat(");
        sb.append('\n');
        this.b.appendOptionsTo$kotlin_stdlib(sb, "        ").append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.c.appendOptionsTo$kotlin_stdlib(sb, "        ").append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(wja.d);
        return sb.toString();
    }
}
