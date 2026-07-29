package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static final String a = "TransitionBuilder";

    public static b.C0119b buildTransition(b scene, int transitionId, int startConstraintSetId, androidx.constraintlayout.widget.d startConstraintSet, int endConstraintSetId, androidx.constraintlayout.widget.d endConstraintSet) {
        b.C0119b c0119b = new b.C0119b(transitionId, scene, startConstraintSetId, endConstraintSetId);
        updateConstraintSetInMotionScene(scene, c0119b, startConstraintSet, endConstraintSet);
        return c0119b;
    }

    private static void updateConstraintSetInMotionScene(b scene, b.C0119b transition, androidx.constraintlayout.widget.d startConstraintSet, androidx.constraintlayout.widget.d endConstraintSet) {
        int startConstraintSetId = transition.getStartConstraintSetId();
        int endConstraintSetId = transition.getEndConstraintSetId();
        scene.setConstraintSet(startConstraintSetId, startConstraintSet);
        scene.setConstraintSet(endConstraintSetId, endConstraintSet);
    }

    public static void validate(MotionLayout layout) {
        b bVar = layout.A1;
        if (bVar == null) {
            throw new RuntimeException("Invalid motion layout. Layout missing Motion Scene.");
        }
        if (!bVar.validateLayout(layout)) {
            throw new RuntimeException("MotionLayout doesn't have the right motion scene.");
        }
        if (bVar.c == null || bVar.getDefinedTransitions().isEmpty()) {
            throw new RuntimeException("Invalid motion layout. Motion Scene doesn't have any transition.");
        }
    }
}
