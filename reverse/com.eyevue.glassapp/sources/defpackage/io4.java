package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nEditCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditCommand.kt\nandroidx/compose/foundation/text/input/internal/EditCommandKt\n+ 2 MathUtils.kt\nandroidx/compose/foundation/text/input/internal/MathUtilsKt\n*L\n1#1,304:1\n27#2,3:305\n36#2,4:308\n*S KotlinDebug\n*F\n+ 1 EditCommand.kt\nandroidx/compose/foundation/text/input/internal/EditCommandKt\n*L\n156#1:305,3\n161#1:308,4\n*E\n"})
public final class io4 {
    public static final void backspace(@dza lo4 lo4Var) {
        if (lo4Var.hasComposition()) {
            lo4Var.delete(lo4Var.getCompositionStart(), lo4Var.getCompositionEnd());
            return;
        }
        if (lo4Var.getCursor() != -1) {
            if (lo4Var.getCursor() != 0) {
                lo4Var.delete(hkf.findPrecedingBreak(lo4Var.toString(), lo4Var.getCursor()), lo4Var.getCursor());
            }
        } else {
            int selectionStart = lo4Var.getSelectionStart();
            int selectionEnd = lo4Var.getSelectionEnd();
            lo4Var.setCursor(lo4Var.getSelectionStart());
            lo4Var.delete(selectionStart, selectionEnd);
        }
    }

    public static final void commitText(@dza lo4 lo4Var, @dza String str, int i) {
        if (lo4Var.hasComposition()) {
            lo4Var.replace(lo4Var.getCompositionStart(), lo4Var.getCompositionEnd(), str);
        } else {
            lo4Var.replace(lo4Var.getSelectionStart(), lo4Var.getSelectionEnd(), str);
        }
        int cursor = lo4Var.getCursor();
        lo4Var.setCursor(y6d.coerceIn(i > 0 ? (cursor + i) - 1 : (cursor + i) - str.length(), 0, lo4Var.getLength()));
    }

    public static final void deleteAll(@dza lo4 lo4Var) {
        lo4Var.replace(0, lo4Var.getLength(), "");
    }

    public static final void deleteSurroundingText(@dza lo4 lo4Var, int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.").toString());
        }
        int selectionEnd = lo4Var.getSelectionEnd();
        int length = selectionEnd + i2;
        if (((i2 ^ length) & (selectionEnd ^ length)) < 0) {
            length = lo4Var.getLength();
        }
        lo4Var.delete(lo4Var.getSelectionEnd(), Math.min(length, lo4Var.getLength()));
        int selectionStart = lo4Var.getSelectionStart();
        int i3 = selectionStart - i;
        if (((i ^ selectionStart) & (selectionStart ^ i3)) < 0) {
            i3 = 0;
        }
        lo4Var.delete(Math.max(0, i3), lo4Var.getSelectionStart());
    }

    public static final void deleteSurroundingTextInCodePoints(@dza lo4 lo4Var, int i, int i2) {
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.").toString());
        }
        int selectionStart = 0;
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = selectionStart + 1;
            if (lo4Var.getSelectionStart() <= i4) {
                selectionStart = lo4Var.getSelectionStart();
                break;
            }
            selectionStart = isSurrogatePair(lo4Var.get((lo4Var.getSelectionStart() - i4) + (-1)), lo4Var.get(lo4Var.getSelectionStart() - i4)) ? selectionStart + 2 : i4;
        }
        int length = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int i6 = length + 1;
            if (lo4Var.getSelectionEnd() + i6 >= lo4Var.getLength()) {
                length = lo4Var.getLength() - lo4Var.getSelectionEnd();
                break;
            }
            length = isSurrogatePair(lo4Var.get((lo4Var.getSelectionEnd() + i6) + (-1)), lo4Var.get(lo4Var.getSelectionEnd() + i6)) ? length + 2 : i6;
        }
        lo4Var.delete(lo4Var.getSelectionEnd(), lo4Var.getSelectionEnd() + length);
        lo4Var.delete(lo4Var.getSelectionStart() - selectionStart, lo4Var.getSelectionStart());
    }

    public static final void finishComposingText(@dza lo4 lo4Var) {
        lo4Var.commitComposition();
    }

    private static final boolean isSurrogatePair(char c, char c2) {
        return Character.isHighSurrogate(c) && Character.isLowSurrogate(c2);
    }

    public static final void moveCursor(@dza lo4 lo4Var, int i) {
        if (lo4Var.getCursor() == -1) {
            lo4Var.setCursor(lo4Var.getSelectionStart());
        }
        int selectionStart = lo4Var.getSelectionStart();
        String string = lo4Var.toString();
        int i2 = 0;
        if (i <= 0) {
            int i3 = -i;
            while (i2 < i3) {
                int iFindPrecedingBreak = hkf.findPrecedingBreak(string, selectionStart);
                if (iFindPrecedingBreak == -1) {
                    break;
                }
                i2++;
                selectionStart = iFindPrecedingBreak;
            }
        } else {
            while (i2 < i) {
                int iFindFollowingBreak = hkf.findFollowingBreak(string, selectionStart);
                if (iFindFollowingBreak == -1) {
                    break;
                }
                i2++;
                selectionStart = iFindFollowingBreak;
            }
        }
        lo4Var.setCursor(selectionStart);
    }

    public static final void setComposingRegion(@dza lo4 lo4Var, int i, int i2) {
        if (lo4Var.hasComposition()) {
            lo4Var.commitComposition();
        }
        int iCoerceIn = y6d.coerceIn(i, 0, lo4Var.getLength());
        int iCoerceIn2 = y6d.coerceIn(i2, 0, lo4Var.getLength());
        if (iCoerceIn != iCoerceIn2) {
            if (iCoerceIn < iCoerceIn2) {
                lo4Var.setComposition(iCoerceIn, iCoerceIn2);
            } else {
                lo4Var.setComposition(iCoerceIn2, iCoerceIn);
            }
        }
    }

    public static final void setComposingText(@dza lo4 lo4Var, @dza String str, int i) {
        if (lo4Var.hasComposition()) {
            int compositionStart = lo4Var.getCompositionStart();
            lo4Var.replace(compositionStart, lo4Var.getCompositionEnd(), str);
            if (str.length() > 0) {
                lo4Var.setComposition(compositionStart, str.length() + compositionStart);
            }
        } else {
            int selectionStart = lo4Var.getSelectionStart();
            lo4Var.replace(selectionStart, lo4Var.getSelectionEnd(), str);
            if (str.length() > 0) {
                lo4Var.setComposition(selectionStart, str.length() + selectionStart);
            }
        }
        int cursor = lo4Var.getCursor();
        lo4Var.setCursor(y6d.coerceIn(i > 0 ? (cursor + i) - 1 : (cursor + i) - str.length(), 0, lo4Var.getLength()));
    }
}
