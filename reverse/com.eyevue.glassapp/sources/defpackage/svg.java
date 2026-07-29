package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface svg {
    public static final String a = "CUSTOM";
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 4;
    public static final int e = 8;
    public static final int f = 100;
    public static final int g = 101;

    public interface a {
        public static final String A = "rotationX";
        public static final String B = "rotationY";
        public static final String C = "rotationZ";
        public static final String D = "scaleX";
        public static final String E = "scaleY";
        public static final String F = "pivotX";
        public static final String G = "pivotY";
        public static final String H = "progress";
        public static final String I = "pathRotate";
        public static final String J = "easing";
        public static final String K = "CUSTOM";
        public static final String M = "target";
        public static final String a = "KeyAttributes";
        public static final int b = 301;
        public static final int c = 302;
        public static final int d = 303;
        public static final int e = 304;
        public static final int f = 305;
        public static final int g = 306;
        public static final int h = 307;
        public static final int i = 308;
        public static final int j = 309;
        public static final int k = 310;
        public static final int l = 311;
        public static final int m = 312;
        public static final int n = 313;
        public static final int o = 314;
        public static final int p = 315;
        public static final int q = 316;
        public static final int r = 317;
        public static final int s = 318;
        public static final String t = "curveFit";
        public static final String u = "visibility";
        public static final String v = "alpha";
        public static final String w = "translationX";
        public static final String x = "translationY";
        public static final String y = "translationZ";
        public static final String z = "elevation";
        public static final String L = "frame";
        public static final String N = "pivotTarget";
        public static final String[] O = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "CUSTOM", L, "target", N};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "easing":
                    return r;
                case "rotationX":
                    return 308;
                case "rotationY":
                    return 309;
                case "rotationZ":
                    return 310;
                case "translationX":
                    return 304;
                case "translationY":
                    return 305;
                case "translationZ":
                    return 306;
                case "progress":
                    return 315;
                case "pivotX":
                    return 313;
                case "pivotY":
                    return 314;
                case "scaleX":
                    return 311;
                case "scaleY":
                    return 312;
                case "target":
                    return 101;
                case "elevation":
                    return 307;
                case "alpha":
                    return 303;
                case "frame":
                    return 100;
                case "curveFit":
                    return 301;
                case "pathRotate":
                    return q;
                case "pivotTarget":
                    return s;
                case "visibility":
                    return 302;
                default:
                    return -1;
            }
        }

        static int getType(int i2) {
            if (i2 == 100) {
                return 2;
            }
            if (i2 == 101) {
                return 8;
            }
            switch (i2) {
                case 301:
                case 302:
                    return 2;
                case 303:
                case 304:
                case 305:
                case 306:
                case 307:
                case 308:
                case 309:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 315:
                case q /* 316 */:
                    return 4;
                case r /* 317 */:
                case s /* 318 */:
                    return 8;
                default:
                    return -1;
            }
        }
    }

    public interface b {
        public static final String a = "Custom";
        public static final String b = "integer";
        public static final String d = "color";
        public static final int j = 900;
        public static final int k = 901;
        public static final int l = 902;
        public static final int m = 903;
        public static final int n = 904;
        public static final int o = 905;
        public static final int p = 906;
        public static final String c = "float";
        public static final String e = "string";
        public static final String f = "boolean";
        public static final String g = "dimension";
        public static final String h = "refrence";
        public static final String[] i = {c, "color", e, f, g, h};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "dimension":
                    return o;
                case "string":
                    return m;
                case "refrence":
                    return p;
                case "boolean":
                    return n;
                case "color":
                    return 902;
                case "float":
                    return 901;
                case "integer":
                    return 900;
                default:
                    return -1;
            }
        }
    }

    public interface c {
        public static final String A = "translationX";
        public static final String B = "translationY";
        public static final String C = "translationZ";
        public static final String D = "elevation";
        public static final String E = "rotationX";
        public static final String F = "rotationY";
        public static final String G = "rotationZ";
        public static final String H = "scaleX";
        public static final String I = "scaleY";
        public static final String J = "pivotX";
        public static final String K = "pivotY";
        public static final String L = "progress";
        public static final String M = "pathRotate";
        public static final String N = "easing";
        public static final String O = "waveShape";
        public static final String P = "customWave";
        public static final String Q = "period";
        public static final String R = "offset";
        public static final String S = "phase";
        public static final String[] T = {"curveFit", "visibility", "alpha", "translationX", "translationY", "translationZ", "elevation", "rotationX", "rotationY", "rotationZ", "scaleX", "scaleY", "pivotX", "pivotY", "progress", "pathRotate", "easing", "waveShape", P, Q, R, S};
        public static final String a = "KeyCycle";
        public static final int b = 401;
        public static final int c = 402;
        public static final int d = 403;
        public static final int e = 304;
        public static final int f = 305;
        public static final int g = 306;
        public static final int h = 307;
        public static final int i = 308;
        public static final int j = 309;
        public static final int k = 310;
        public static final int l = 311;
        public static final int m = 312;
        public static final int n = 313;
        public static final int o = 314;
        public static final int p = 315;
        public static final int q = 416;
        public static final int r = 420;
        public static final int s = 421;
        public static final int t = 422;
        public static final int u = 423;
        public static final int v = 424;
        public static final int w = 425;
        public static final String x = "curveFit";
        public static final String y = "visibility";
        public static final String z = "alpha";

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "easing":
                    return 420;
                case "rotationX":
                    return 308;
                case "rotationY":
                    return 309;
                case "rotationZ":
                    return 310;
                case "translationX":
                    return 304;
                case "translationY":
                    return 305;
                case "translationZ":
                    return 306;
                case "progress":
                    return 315;
                case "pivotX":
                    return 313;
                case "pivotY":
                    return 314;
                case "scaleX":
                    return 311;
                case "scaleY":
                    return 312;
                case "alpha":
                    return 403;
                case "curveFit":
                    return 401;
                case "pathRotate":
                    return 416;
                case "visibility":
                    return c;
                default:
                    return -1;
            }
        }

        static int getType(int i2) {
            if (i2 == 100) {
                return 2;
            }
            if (i2 == 101) {
                return 8;
            }
            if (i2 == 416) {
                return 4;
            }
            if (i2 == 420 || i2 == 421) {
                return 8;
            }
            switch (i2) {
                case 304:
                case 305:
                case 306:
                case 307:
                case 308:
                case 309:
                case 310:
                case 311:
                case 312:
                case 313:
                case 314:
                case 315:
                    return 4;
                default:
                    switch (i2) {
                        case 401:
                        case c /* 402 */:
                            return 2;
                        case 403:
                            return 4;
                        default:
                            switch (i2) {
                                case u /* 423 */:
                                case v /* 424 */:
                                case w /* 425 */:
                                    return 4;
                                default:
                                    return -1;
                            }
                    }
            }
        }
    }

    public interface d {
        public static final String a = "MotionScene";
        public static final int d = 600;
        public static final int e = 601;
        public static final String b = "defaultDuration";
        public static final String c = "layoutDuringTransition";
        public static final String[] f = {b, c};

        static int getId(String str) {
            str.hashCode();
            if (str.equals(b)) {
                return 600;
            }
            return !str.equals(c) ? -1 : 601;
        }

        static int getType(int i) {
            if (i != 600) {
                return i != 601 ? -1 : 1;
            }
            return 2;
        }
    }

    public interface e {
        public static final int A = 611;
        public static final int B = 612;
        public static final String a = "Motion";
        public static final String b = "Stagger";
        public static final String c = "PathRotate";
        public static final String d = "QuantizeMotionPhase";
        public static final String e = "TransitionEasing";
        public static final String f = "QuantizeInterpolator";
        public static final String g = "AnimateRelativeTo";
        public static final String h = "AnimateCircleAngleTo";
        public static final String i = "PathMotionArc";
        public static final String j = "DrawPath";
        public static final String k = "PolarRelativeTo";
        public static final String l = "QuantizeMotionSteps";
        public static final String m = "QuantizeInterpolatorType";
        public static final String n = "QuantizeInterpolatorID";
        public static final String[] o = {b, c, d, e, f, g, h, i, j, k, l, m, n};
        public static final int p = 600;
        public static final int q = 601;
        public static final int r = 602;
        public static final int s = 603;
        public static final int t = 604;
        public static final int u = 605;
        public static final int v = 606;
        public static final int w = 607;
        public static final int x = 608;
        public static final int y = 609;
        public static final int z = 610;

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "AnimateCircleAngleTo":
                    return v;
                case "QuantizeMotionPhase":
                    return r;
                case "QuantizeMotionSteps":
                    return z;
                case "PathRotate":
                    return 601;
                case "QuantizeInterpolator":
                    return t;
                case "DrawPath":
                    return x;
                case "Stagger":
                    return 600;
                case "PolarRelativeTo":
                    return y;
                case "QuantizeInterpolatorType":
                    return A;
                case "QuantizeInterpolatorID":
                    return B;
                case "TransitionEasing":
                    return s;
                case "AnimateRelativeTo":
                    return u;
                case "PathMotionArc":
                    return w;
                default:
                    return -1;
            }
        }
    }

    public interface f {
        public static final String a = "dragscale";
        public static final String b = "dragthreshold";
        public static final String c = "maxvelocity";
        public static final String d = "maxacceleration";
        public static final String e = "springmass";
        public static final String f = "springstiffness";
        public static final String g = "springdamping";
        public static final String h = "springstopthreshold";
        public static final String i = "dragdirection";
        public static final String j = "touchanchorid";
        public static final String k = "touchanchorside";
        public static final String l = "rotationcenterid";
        public static final String m = "touchregionid";
        public static final String n = "limitboundsto";
        public static final String o = "movewhenscrollattop";
        public static final String p = "ontouchup";
        public static final String r = "springboundary";
        public static final String t = "autocompletemode";
        public static final String v = "nestedscrollflags";
        public static final String[] q = {"autoComplete", "autoCompleteToStart", "autoCompleteToEnd", v85.j, dn4.i, "decelerateAndComplete", "neverCompleteToStart", "neverCompleteToEnd"};
        public static final String[] s = {dn4.n, "bounceStart", "bounceEnd", "bounceBoth"};
        public static final String[] u = {"continuousVelocity", "spring"};
        public static final String[] w = {"none", "disablePostScroll", "disableScroll", "supportScrollUp"};
    }

    public interface g {
        public static final String a = "KeyPosition";
        public static final String b = "transitionEasing";
        public static final String c = "drawPath";
        public static final String d = "percentWidth";
        public static final String e = "percentHeight";
        public static final String f = "sizePercent";
        public static final String g = "percentX";
        public static final String h = "percentY";
        public static final int i = 501;
        public static final int j = 502;
        public static final int k = 503;
        public static final int l = 504;
        public static final int m = 505;
        public static final int n = 506;
        public static final int o = 507;
        public static final int p = 508;
        public static final int q = 509;
        public static final int r = 510;
        public static final String[] s = {"transitionEasing", "drawPath", "percentWidth", "percentHeight", "sizePercent", "percentX", "percentY"};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "transitionEasing":
                    return i;
                case "percentWidth":
                    return 503;
                case "percentHeight":
                    return 504;
                case "drawPath":
                    return 502;
                case "sizePercent":
                    return m;
                case "percentX":
                    return n;
                case "percentY":
                    return o;
                default:
                    return -1;
            }
        }

        static int getType(int i2) {
            if (i2 == 100) {
                return 2;
            }
            if (i2 == 101) {
                return 8;
            }
            switch (i2) {
                case i /* 501 */:
                case 502:
                    return 8;
                case 503:
                case 504:
                case m /* 505 */:
                case n /* 506 */:
                case o /* 507 */:
                    return 4;
                case 508:
                    return 2;
                default:
                    return -1;
            }
        }
    }

    public interface h {
        public static final String a = "Transitions";
        public static final String b = "duration";
        public static final String d = "to";
        public static final int j = 700;
        public static final int k = 701;
        public static final int l = 702;
        public static final int m = 509;
        public static final int n = 704;
        public static final int o = 705;
        public static final int p = 706;
        public static final int q = 707;
        public static final String c = "from";
        public static final String e = "pathMotionArc";
        public static final String f = "autoTransition";
        public static final String g = "motionInterpolator";
        public static final String h = "staggered";
        public static final String i = "transitionFlags";
        public static final String[] r = {"duration", c, "to", e, f, g, h, c, i};

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "transitionFlags":
                    return q;
                case "duration":
                    return 700;
                case "motionInterpolator":
                    return o;
                case "autoTransition":
                    return n;
                case "to":
                    return 702;
                case "from":
                    return 701;
                case "pathMotionArc":
                    return 509;
                case "staggered":
                    return p;
                default:
                    return -1;
            }
        }

        static int getType(int i2) {
            if (i2 == 509) {
                return 2;
            }
            switch (i2) {
                case 700:
                    return 2;
                case 701:
                case 702:
                    return 8;
                default:
                    switch (i2) {
                        case o /* 705 */:
                        case q /* 707 */:
                            return 8;
                        case p /* 706 */:
                            return 4;
                        default:
                            return -1;
                    }
            }
        }
    }

    public interface i {
        public static final String a = "KeyTrigger";
        public static final String b = "viewTransitionOnCross";
        public static final String c = "viewTransitionOnPositiveCross";
        public static final String d = "viewTransitionOnNegativeCross";
        public static final String e = "postLayout";
        public static final String f = "triggerSlack";
        public static final String g = "triggerCollisionView";
        public static final String h = "triggerCollisionId";
        public static final String i = "triggerID";
        public static final String j = "positiveCross";
        public static final String k = "negativeCross";
        public static final String l = "triggerReceiver";
        public static final String m = "CROSS";
        public static final String[] n = {"viewTransitionOnCross", "viewTransitionOnPositiveCross", "viewTransitionOnNegativeCross", "postLayout", "triggerSlack", "triggerCollisionView", "triggerCollisionId", "triggerID", "positiveCross", "negativeCross", "triggerReceiver", "CROSS"};
        public static final int o = 301;
        public static final int p = 302;
        public static final int q = 303;
        public static final int r = 304;
        public static final int s = 305;
        public static final int t = 306;
        public static final int u = 307;
        public static final int v = 308;
        public static final int w = 309;
        public static final int x = 310;
        public static final int y = 311;
        public static final int z = 312;

        static int getId(String str) {
            str.hashCode();
            switch (str) {
                case "positiveCross":
                    return 309;
                case "viewTransitionOnPositiveCross":
                    return 302;
                case "triggerCollisionId":
                    return 307;
                case "triggerID":
                    return 308;
                case "negativeCross":
                    return 310;
                case "triggerCollisionView":
                    return 306;
                case "viewTransitionOnNegativeCross":
                    return 303;
                case "CROSS":
                    return 312;
                case "triggerSlack":
                    return 305;
                case "viewTransitionOnCross":
                    return 301;
                case "postLayout":
                    return 304;
                case "triggerReceiver":
                    return 311;
                default:
                    return -1;
            }
        }
    }

    int getId(String str);

    boolean setValue(int i2, float f2);

    boolean setValue(int i2, int i3);

    boolean setValue(int i2, String str);

    boolean setValue(int i2, boolean z);
}
