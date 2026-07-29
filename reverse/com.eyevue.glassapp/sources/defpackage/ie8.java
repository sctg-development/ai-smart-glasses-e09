package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class ie8 {

    @dza
    public static final he8 a = new c(commonKeyMapping(new hyc() { // from class: ie8.b
        @Override // defpackage.hyc, defpackage.rc8
        @k1b
        public Object get(@k1b Object obj) {
            return Boolean.valueOf(wd8.m5028isCtrlPressedZmokQxo(((sd8) obj).m4330unboximpl()));
        }
    }));

    public static final class a implements he8 {
        public final /* synthetic */ gm6<sd8, Boolean> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super sd8, Boolean> gm6Var) {
            this.a = gm6Var;
        }

        @Override // defpackage.he8
        @k1b
        /* JADX INFO: renamed from: map-ZmokQxo */
        public pd8 mo2168mapZmokQxo(@dza KeyEvent keyEvent) {
            if (this.a.invoke(sd8.m4324boximpl(keyEvent)).booleanValue() && wd8.m5030isShiftPressedZmokQxo(keyEvent)) {
                if (kd8.m2595equalsimpl0(wd8.m5024getKeyZmokQxo(keyEvent), jg9.a.m2469getZEK5gGoQ())) {
                    return pd8.REDO;
                }
                return null;
            }
            if (this.a.invoke(sd8.m4324boximpl(keyEvent)).booleanValue()) {
                long jM5024getKeyZmokQxo = wd8.m5024getKeyZmokQxo(keyEvent);
                jg9 jg9Var = jg9.a;
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2449getCEK5gGoQ()) ? true : kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2459getInsertEK5gGoQ())) {
                    return pd8.COPY;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2466getVEK5gGoQ())) {
                    return pd8.PASTE;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2467getXEK5gGoQ())) {
                    return pd8.CUT;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2446getAEK5gGoQ())) {
                    return pd8.SELECT_ALL;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2468getYEK5gGoQ())) {
                    return pd8.REDO;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2469getZEK5gGoQ())) {
                    return pd8.UNDO;
                }
                return null;
            }
            if (wd8.m5028isCtrlPressedZmokQxo(keyEvent)) {
                return null;
            }
            if (wd8.m5030isShiftPressedZmokQxo(keyEvent)) {
                long jM5024getKeyZmokQxo2 = wd8.m5024getKeyZmokQxo(keyEvent);
                jg9 jg9Var2 = jg9.a;
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2454getDirectionLeftEK5gGoQ())) {
                    return pd8.SELECT_LEFT_CHAR;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2455getDirectionRightEK5gGoQ())) {
                    return pd8.SELECT_RIGHT_CHAR;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2456getDirectionUpEK5gGoQ())) {
                    return pd8.SELECT_UP;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2453getDirectionDownEK5gGoQ())) {
                    return pd8.SELECT_DOWN;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2463getPageUpEK5gGoQ())) {
                    return pd8.SELECT_PAGE_UP;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2462getPageDownEK5gGoQ())) {
                    return pd8.SELECT_PAGE_DOWN;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2461getMoveHomeEK5gGoQ())) {
                    return pd8.SELECT_LINE_START;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2460getMoveEndEK5gGoQ())) {
                    return pd8.SELECT_LINE_END;
                }
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2459getInsertEK5gGoQ())) {
                    return pd8.PASTE;
                }
                return null;
            }
            long jM5024getKeyZmokQxo3 = wd8.m5024getKeyZmokQxo(keyEvent);
            jg9 jg9Var3 = jg9.a;
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2454getDirectionLeftEK5gGoQ())) {
                return pd8.LEFT_CHAR;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2455getDirectionRightEK5gGoQ())) {
                return pd8.RIGHT_CHAR;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2456getDirectionUpEK5gGoQ())) {
                return pd8.UP;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2453getDirectionDownEK5gGoQ())) {
                return pd8.DOWN;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2463getPageUpEK5gGoQ())) {
                return pd8.PAGE_UP;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2462getPageDownEK5gGoQ())) {
                return pd8.PAGE_DOWN;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2461getMoveHomeEK5gGoQ())) {
                return pd8.LINE_START;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2460getMoveEndEK5gGoQ())) {
                return pd8.LINE_END;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2457getEnterEK5gGoQ())) {
                return pd8.NEW_LINE;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2448getBackspaceEK5gGoQ())) {
                return pd8.DELETE_PREV_CHAR;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2452getDeleteEK5gGoQ())) {
                return pd8.DELETE_NEXT_CHAR;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2464getPasteEK5gGoQ())) {
                return pd8.PASTE;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2451getCutEK5gGoQ())) {
                return pd8.CUT;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2450getCopyEK5gGoQ())) {
                return pd8.COPY;
            }
            if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2465getTabEK5gGoQ())) {
                return pd8.TAB;
            }
            return null;
        }
    }

    public static final class c implements he8 {
        public final /* synthetic */ he8 a;

        public c(he8 he8Var) {
            this.a = he8Var;
        }

        @Override // defpackage.he8
        @k1b
        /* JADX INFO: renamed from: map-ZmokQxo */
        public pd8 mo2168mapZmokQxo(@dza KeyEvent keyEvent) {
            pd8 pd8Var = null;
            if (wd8.m5030isShiftPressedZmokQxo(keyEvent) && wd8.m5028isCtrlPressedZmokQxo(keyEvent)) {
                long jM5024getKeyZmokQxo = wd8.m5024getKeyZmokQxo(keyEvent);
                jg9 jg9Var = jg9.a;
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2454getDirectionLeftEK5gGoQ())) {
                    pd8Var = pd8.SELECT_LEFT_WORD;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2455getDirectionRightEK5gGoQ())) {
                    pd8Var = pd8.SELECT_RIGHT_WORD;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2456getDirectionUpEK5gGoQ())) {
                    pd8Var = pd8.SELECT_PREV_PARAGRAPH;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2453getDirectionDownEK5gGoQ())) {
                    pd8Var = pd8.SELECT_NEXT_PARAGRAPH;
                }
            } else if (wd8.m5028isCtrlPressedZmokQxo(keyEvent)) {
                long jM5024getKeyZmokQxo2 = wd8.m5024getKeyZmokQxo(keyEvent);
                jg9 jg9Var2 = jg9.a;
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2454getDirectionLeftEK5gGoQ())) {
                    pd8Var = pd8.LEFT_WORD;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2455getDirectionRightEK5gGoQ())) {
                    pd8Var = pd8.RIGHT_WORD;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2456getDirectionUpEK5gGoQ())) {
                    pd8Var = pd8.PREV_PARAGRAPH;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2453getDirectionDownEK5gGoQ())) {
                    pd8Var = pd8.NEXT_PARAGRAPH;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2458getHEK5gGoQ())) {
                    pd8Var = pd8.DELETE_PREV_CHAR;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2452getDeleteEK5gGoQ())) {
                    pd8Var = pd8.DELETE_NEXT_WORD;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2448getBackspaceEK5gGoQ())) {
                    pd8Var = pd8.DELETE_PREV_WORD;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2447getBackslashEK5gGoQ())) {
                    pd8Var = pd8.DESELECT;
                }
            } else if (wd8.m5030isShiftPressedZmokQxo(keyEvent)) {
                long jM5024getKeyZmokQxo3 = wd8.m5024getKeyZmokQxo(keyEvent);
                jg9 jg9Var3 = jg9.a;
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2461getMoveHomeEK5gGoQ())) {
                    pd8Var = pd8.SELECT_LINE_LEFT;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo3, jg9Var3.m2460getMoveEndEK5gGoQ())) {
                    pd8Var = pd8.SELECT_LINE_RIGHT;
                }
            } else if (wd8.m5027isAltPressedZmokQxo(keyEvent)) {
                long jM5024getKeyZmokQxo4 = wd8.m5024getKeyZmokQxo(keyEvent);
                jg9 jg9Var4 = jg9.a;
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo4, jg9Var4.m2448getBackspaceEK5gGoQ())) {
                    pd8Var = pd8.DELETE_FROM_LINE_START;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo4, jg9Var4.m2452getDeleteEK5gGoQ())) {
                    pd8Var = pd8.DELETE_TO_LINE_END;
                }
            }
            return pd8Var == null ? this.a.mo2168mapZmokQxo(keyEvent) : pd8Var;
        }
    }

    @dza
    public static final he8 commonKeyMapping(@dza gm6<? super sd8, Boolean> gm6Var) {
        return new a(gm6Var);
    }

    @dza
    public static final he8 getDefaultKeyMapping() {
        return a;
    }
}
