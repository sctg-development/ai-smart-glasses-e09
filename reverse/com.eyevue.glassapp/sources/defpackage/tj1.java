package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class tj1 {
    public static boolean d = false;
    public String a;
    public boolean b = false;
    public int c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.KEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum b {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public tj1(String str) {
        this.a = str;
    }

    private pj1 createElement(pj1 pj1Var, int i, b bVar, boolean z, char[] cArr) {
        pj1 pj1VarAllocate;
        if (d) {
            System.out.println("CREATE " + bVar + " at " + cArr[i]);
        }
        switch (a.a[bVar.ordinal()]) {
            case 1:
                pj1VarAllocate = sj1.allocate(cArr);
                i++;
                break;
            case 2:
                pj1VarAllocate = nj1.allocate(cArr);
                i++;
                break;
            case 3:
                pj1VarAllocate = wj1.allocate(cArr);
                break;
            case 4:
                pj1VarAllocate = rj1.allocate(cArr);
                break;
            case 5:
                pj1VarAllocate = qj1.allocate(cArr);
                break;
            case 6:
                pj1VarAllocate = xj1.allocate(cArr);
                break;
            default:
                pj1VarAllocate = null;
                break;
        }
        if (pj1VarAllocate == null) {
            return null;
        }
        pj1VarAllocate.setLine(this.c);
        if (z) {
            pj1VarAllocate.setStart(i);
        }
        if (pj1Var instanceof oj1) {
            pj1VarAllocate.setContainer((oj1) pj1Var);
        }
        return pj1VarAllocate;
    }

    private pj1 getNextJsonElement(int i, char c, pj1 pj1Var, char[] cArr) throws uj1 {
        if (c == '\t' || c == '\n' || c == '\r' || c == ' ') {
            return pj1Var;
        }
        if (c == '\"' || c == '\'') {
            return pj1Var instanceof sj1 ? createElement(pj1Var, i, b.KEY, true, cArr) : createElement(pj1Var, i, b.STRING, true, cArr);
        }
        if (c == '[') {
            return createElement(pj1Var, i, b.ARRAY, true, cArr);
        }
        if (c != ']') {
            if (c == '{') {
                return createElement(pj1Var, i, b.OBJECT, true, cArr);
            }
            if (c != '}') {
                switch (c) {
                    case '+':
                    case '-':
                    case '.':
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        return createElement(pj1Var, i, b.NUMBER, true, cArr);
                    case ',':
                    case ':':
                        return pj1Var;
                    case '/':
                        int i2 = i + 1;
                        if (i2 >= cArr.length || cArr[i2] != '/') {
                            return pj1Var;
                        }
                        this.b = true;
                        return pj1Var;
                    default:
                        if (!(pj1Var instanceof oj1) || (pj1Var instanceof sj1)) {
                            return createElement(pj1Var, i, b.KEY, true, cArr);
                        }
                        pj1 pj1VarCreateElement = createElement(pj1Var, i, b.TOKEN, true, cArr);
                        xj1 xj1Var = (xj1) pj1VarCreateElement;
                        if (xj1Var.validate(c, i)) {
                            return pj1VarCreateElement;
                        }
                        throw new uj1("incorrect token <" + c + "> at line " + this.c, xj1Var);
                }
            }
        }
        pj1Var.setEnd(i - 1);
        pj1 container = pj1Var.getContainer();
        container.setEnd(i);
        return container;
    }

    public static sj1 parse(String str) throws uj1 {
        return new tj1(str).parse();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x014c A[EDGE_INSN: B:106:0x014c->B:116:? BREAK  A[LOOP:1: B:14:0x0036->B:86:0x0146], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    public sj1 parse() throws uj1 {
        boolean z;
        long j;
        char c;
        long j2;
        xj1 xj1Var;
        long j3;
        char[] charArray = this.a.toCharArray();
        int length = charArray.length;
        int i = 1;
        this.c = 1;
        boolean z2 = false;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i2 = -1;
                break;
            }
            char c2 = charArray[i2];
            if (c2 == '{') {
                break;
            }
            if (c2 == '\n') {
                this.c++;
            }
            i2++;
        }
        if (i2 == -1) {
            throw new uj1("invalid json content", null);
        }
        sj1 sj1VarAllocate = sj1.allocate(charArray);
        sj1VarAllocate.setLine(this.c);
        sj1VarAllocate.setStart(i2);
        int i3 = i2 + 1;
        pj1 container = sj1VarAllocate;
        while (i3 < length) {
            char c3 = charArray[i3];
            if (c3 == '\n') {
                this.c += i;
            }
            if (this.b) {
                if (c3 == '\n') {
                    this.b = z2;
                    if (container == null) {
                        break;
                        break;
                    }
                    if (container.isDone()) {
                        container = getNextJsonElement(i3, c3, container, charArray);
                    } else if (container instanceof sj1) {
                        if (c3 == '}') {
                            container.setEnd(i3 - 1);
                        } else {
                            container = getNextJsonElement(i3, c3, container, charArray);
                        }
                    } else if (container instanceof nj1) {
                        z = container instanceof wj1;
                        if (z) {
                            j3 = container.b;
                            if (charArray[(int) j3] == c3) {
                                container.setStart(j3 + 1);
                                container.setEnd(i3 - 1);
                            }
                        } else {
                            if (container instanceof xj1) {
                                xj1Var = (xj1) container;
                                if (!xj1Var.validate(c3, i3)) {
                                    throw new uj1("parsing incorrect token " + xj1Var.content() + " at line " + this.c, xj1Var);
                                }
                            }
                            if (container instanceof qj1) {
                                j = container.b;
                                c = charArray[(int) j];
                                if (c != '\'') {
                                    container.setStart(j + 1);
                                    container.setEnd(i3 - 1);
                                } else {
                                    container.setStart(j + 1);
                                    container.setEnd(i3 - 1);
                                }
                            } else {
                                j = container.b;
                                c = charArray[(int) j];
                                if (c != '\'') {
                                    container.setStart(j + 1);
                                    container.setEnd(i3 - 1);
                                } else {
                                    container.setStart(j + 1);
                                    container.setEnd(i3 - 1);
                                }
                            }
                            if (!container.isDone()) {
                                j2 = i3 - 1;
                                container.setEnd(j2);
                                if (c3 != '}') {
                                    container = container.getContainer();
                                    container.setEnd(j2);
                                    if (container instanceof qj1) {
                                        container = container.getContainer();
                                        container.setEnd(j2);
                                    }
                                } else {
                                    container = container.getContainer();
                                    container.setEnd(j2);
                                    if (container instanceof qj1) {
                                        container = container.getContainer();
                                        container.setEnd(j2);
                                    }
                                }
                            }
                        }
                    } else if (c3 == ']') {
                        container.setEnd(i3 - 1);
                    } else {
                        container = getNextJsonElement(i3, c3, container, charArray);
                    }
                    if (!container.isDone()) {
                    }
                } else {
                    continue;
                }
            } else {
                if (container == null) {
                    break;
                }
                if (container.isDone()) {
                    container = getNextJsonElement(i3, c3, container, charArray);
                } else if (container instanceof sj1) {
                    if (c3 == '}') {
                        container.setEnd(i3 - 1);
                    } else {
                        container = getNextJsonElement(i3, c3, container, charArray);
                    }
                } else if (container instanceof nj1) {
                    z = container instanceof wj1;
                    if (z) {
                        j3 = container.b;
                        if (charArray[(int) j3] == c3) {
                            container.setStart(j3 + 1);
                            container.setEnd(i3 - 1);
                        }
                    } else {
                        if (container instanceof xj1) {
                            xj1Var = (xj1) container;
                            if (!xj1Var.validate(c3, i3)) {
                                throw new uj1("parsing incorrect token " + xj1Var.content() + " at line " + this.c, xj1Var);
                            }
                        }
                        if ((container instanceof qj1) || z) {
                            j = container.b;
                            c = charArray[(int) j];
                            if ((c != '\'' || c == '\"') && c == c3) {
                                container.setStart(j + 1);
                                container.setEnd(i3 - 1);
                            }
                        }
                        if (!container.isDone() && (c3 == '}' || c3 == ']' || c3 == ',' || c3 == ' ' || c3 == '\t' || c3 == '\r' || c3 == '\n' || c3 == ':')) {
                            j2 = i3 - 1;
                            container.setEnd(j2);
                            if (c3 != '}' || c3 == ']') {
                                container = container.getContainer();
                                container.setEnd(j2);
                                if (container instanceof qj1) {
                                    container = container.getContainer();
                                    container.setEnd(j2);
                                }
                            }
                        }
                    }
                } else if (c3 == ']') {
                    container.setEnd(i3 - 1);
                } else {
                    container = getNextJsonElement(i3, c3, container, charArray);
                }
                if (!container.isDone() && (!(container instanceof qj1) || ((qj1) container).C.size() > 0)) {
                    container = container.getContainer();
                }
            }
            i3++;
            i = 1;
            z2 = false;
        }
        while (container != null && !container.isDone()) {
            if (container instanceof wj1) {
                container.setStart(((int) container.b) + 1);
            }
            container.setEnd(length - 1);
            container = container.getContainer();
        }
        if (d) {
            System.out.println("Root: " + sj1VarAllocate.toJSON());
        }
        return sj1VarAllocate;
    }
}
