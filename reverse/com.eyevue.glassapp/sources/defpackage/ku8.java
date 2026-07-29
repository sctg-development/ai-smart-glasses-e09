package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ku8 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public b a = b.START_DEFINITION;
    public final StringBuilder b = new StringBuilder();
    public final List<ju8> c = new ArrayList();
    public boolean i = false;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.PARAGRAPH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.START_DEFINITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.LABEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.DESTINATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.START_TITLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.TITLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum b {
        START_DEFINITION,
        LABEL,
        DESTINATION,
        START_TITLE,
        TITLE,
        PARAGRAPH
    }

    private int destination(CharSequence charSequence, int i) {
        int iSkipSpaceTab = e1c.skipSpaceTab(charSequence, i, charSequence.length());
        int iScanLinkDestination = nu8.scanLinkDestination(charSequence, iSkipSpaceTab);
        if (iScanLinkDestination == -1) {
            return -1;
        }
        this.f = charSequence.charAt(iSkipSpaceTab) == '<' ? charSequence.subSequence(iSkipSpaceTab + 1, iScanLinkDestination - 1).toString() : charSequence.subSequence(iSkipSpaceTab, iScanLinkDestination).toString();
        int iSkipSpaceTab2 = e1c.skipSpaceTab(charSequence, iScanLinkDestination, charSequence.length());
        if (iSkipSpaceTab2 >= charSequence.length()) {
            this.i = true;
            this.b.setLength(0);
        } else if (iSkipSpaceTab2 == iScanLinkDestination) {
            return -1;
        }
        this.a = b.START_TITLE;
        return iSkipSpaceTab2;
    }

    private void finishReference() {
        if (this.i) {
            String strUnescapeString = hx4.unescapeString(this.f);
            StringBuilder sb = this.h;
            this.c.add(new ju8(this.e, strUnescapeString, sb != null ? hx4.unescapeString(sb.toString()) : null));
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }

    private int label(CharSequence charSequence, int i) {
        int i2;
        int iScanLinkLabelContent = nu8.scanLinkLabelContent(charSequence, i);
        if (iScanLinkLabelContent == -1) {
            return -1;
        }
        this.d.append(charSequence, i, iScanLinkLabelContent);
        if (iScanLinkLabelContent >= charSequence.length()) {
            this.d.append('\n');
            return iScanLinkLabelContent;
        }
        if (charSequence.charAt(iScanLinkLabelContent) != ']' || (i2 = iScanLinkLabelContent + 1) >= charSequence.length() || charSequence.charAt(i2) != ':' || this.d.length() > 999) {
            return -1;
        }
        String strNormalizeLabelContent = hx4.normalizeLabelContent(this.d.toString());
        if (strNormalizeLabelContent.isEmpty()) {
            return -1;
        }
        this.e = strNormalizeLabelContent;
        this.a = b.DESTINATION;
        return e1c.skipSpaceTab(charSequence, iScanLinkLabelContent + 2, charSequence.length());
    }

    private int startDefinition(CharSequence charSequence, int i) {
        int iSkipSpaceTab = e1c.skipSpaceTab(charSequence, i, charSequence.length());
        if (iSkipSpaceTab >= charSequence.length() || charSequence.charAt(iSkipSpaceTab) != '[') {
            return -1;
        }
        this.a = b.LABEL;
        this.d = new StringBuilder();
        int i2 = iSkipSpaceTab + 1;
        if (i2 >= charSequence.length()) {
            this.d.append('\n');
        }
        return i2;
    }

    private int startTitle(CharSequence charSequence, int i) {
        int iSkipSpaceTab = e1c.skipSpaceTab(charSequence, i, charSequence.length());
        if (iSkipSpaceTab >= charSequence.length()) {
            this.a = b.START_DEFINITION;
            return iSkipSpaceTab;
        }
        this.g = (char) 0;
        char cCharAt = charSequence.charAt(iSkipSpaceTab);
        if (cCharAt == '\"' || cCharAt == '\'') {
            this.g = cCharAt;
        } else if (cCharAt == '(') {
            this.g = ')';
        }
        if (this.g != 0) {
            this.a = b.TITLE;
            this.h = new StringBuilder();
            iSkipSpaceTab++;
            if (iSkipSpaceTab == charSequence.length()) {
                this.h.append('\n');
            }
        } else {
            finishReference();
            this.a = b.START_DEFINITION;
        }
        return iSkipSpaceTab;
    }

    private int title(CharSequence charSequence, int i) {
        int iScanLinkTitleContent = nu8.scanLinkTitleContent(charSequence, i, this.g);
        if (iScanLinkTitleContent == -1) {
            return -1;
        }
        this.h.append(charSequence.subSequence(i, iScanLinkTitleContent));
        if (iScanLinkTitleContent >= charSequence.length()) {
            this.h.append('\n');
            return iScanLinkTitleContent;
        }
        int iSkipSpaceTab = e1c.skipSpaceTab(charSequence, iScanLinkTitleContent + 1, charSequence.length());
        if (iSkipSpaceTab != charSequence.length()) {
            return -1;
        }
        this.i = true;
        finishReference();
        this.b.setLength(0);
        this.a = b.START_DEFINITION;
        return iSkipSpaceTab;
    }

    public List<ju8> a() {
        finishReference();
        return this.c;
    }

    public CharSequence b() {
        return this.b;
    }

    public b c() {
        return this.a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[LOOP:0: B:6:0x0015->B:23:?, LOOP_END, SYNTHETIC] */
    public void parse(CharSequence charSequence) {
        if (this.b.length() != 0) {
            this.b.append('\n');
        }
        this.b.append(charSequence);
        int iStartDefinition = 0;
        while (iStartDefinition < charSequence.length()) {
            switch (a.a[this.a.ordinal()]) {
                case 1:
                    return;
                case 2:
                    iStartDefinition = startDefinition(charSequence, iStartDefinition);
                    if (iStartDefinition == -1) {
                        this.a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 3:
                    iStartDefinition = label(charSequence, iStartDefinition);
                    if (iStartDefinition == -1) {
                        this.a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 4:
                    iStartDefinition = destination(charSequence, iStartDefinition);
                    if (iStartDefinition == -1) {
                        this.a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 5:
                    iStartDefinition = startTitle(charSequence, iStartDefinition);
                    if (iStartDefinition == -1) {
                        this.a = b.PARAGRAPH;
                        return;
                    }
                    break;
                case 6:
                    iStartDefinition = title(charSequence, iStartDefinition);
                    if (iStartDefinition == -1) {
                        this.a = b.PARAGRAPH;
                        return;
                    }
                    break;
                default:
                    if (iStartDefinition == -1) {
                        this.a = b.PARAGRAPH;
                        return;
                    }
                    break;
            }
        }
    }
}
