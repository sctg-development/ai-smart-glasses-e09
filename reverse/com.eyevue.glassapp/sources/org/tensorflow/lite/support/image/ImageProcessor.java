package org.tensorflow.lite.support.image;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.tensorflow.lite.support.common.Operator;
import org.tensorflow.lite.support.common.SequentialProcessor;
import org.tensorflow.lite.support.common.TensorOperator;
import org.tensorflow.lite.support.common.internal.SupportPreconditions;
import org.tensorflow.lite.support.image.ops.Rot90Op;
import org.tensorflow.lite.support.image.ops.TensorOperatorWrapper;

/* JADX INFO: loaded from: classes7.dex */
public class ImageProcessor extends SequentialProcessor<TensorImage> {

    public static class Builder extends SequentialProcessor.Builder<TensorImage> {
        @Override // org.tensorflow.lite.support.common.SequentialProcessor.Builder
        public /* bridge */ /* synthetic */ SequentialProcessor.Builder<TensorImage> add(Operator<TensorImage> op) {
            return super.add(op);
        }

        public Builder add(ImageOperator op) {
            super.add((Operator) op);
            return this;
        }

        @Override // org.tensorflow.lite.support.common.SequentialProcessor.Builder
        public SequentialProcessor<TensorImage> build() {
            return new ImageProcessor(this);
        }

        public Builder add(TensorOperator op) {
            return add((ImageOperator) new TensorOperatorWrapper(op));
        }
    }

    public PointF inverseTransform(PointF point, int inputImageHeight, int inputImageWidth) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.operatorList.iterator();
        while (it.hasNext()) {
            Operator operator = (Operator) it.next();
            arrayList.add(Integer.valueOf(inputImageWidth));
            arrayList2.add(Integer.valueOf(inputImageHeight));
            ImageOperator imageOperator = (ImageOperator) operator;
            int outputImageHeight = imageOperator.getOutputImageHeight(inputImageHeight, inputImageWidth);
            inputImageWidth = imageOperator.getOutputImageWidth(inputImageHeight, inputImageWidth);
            inputImageHeight = outputImageHeight;
        }
        List<Operator<T>> list = this.operatorList;
        ListIterator listIterator = list.listIterator(list.size());
        ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
        ListIterator listIterator3 = arrayList2.listIterator(arrayList2.size());
        while (listIterator.hasPrevious()) {
            point = ((ImageOperator) listIterator.previous()).inverseTransform(point, ((Integer) listIterator3.previous()).intValue(), ((Integer) listIterator2.previous()).intValue());
        }
        return point;
    }

    public void updateNumberOfRotations(int k) {
        updateNumberOfRotations(k, 0);
    }

    private ImageProcessor(Builder builder) {
        super(builder);
    }

    @Override // org.tensorflow.lite.support.common.SequentialProcessor, org.tensorflow.lite.support.common.Processor
    public TensorImage process(TensorImage image) {
        return (TensorImage) super.process(image);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public synchronized void updateNumberOfRotations(int i, int i2) {
        SupportPreconditions.checkState(this.operatorIndex.containsKey(Rot90Op.class.getName()), "The Rot90Op has not been added to the ImageProcessor.");
        List<Integer> list = this.operatorIndex.get(Rot90Op.class.getName());
        SupportPreconditions.checkElementIndex(i2, list.size(), "occurrence");
        this.operatorList.set(list.get(i2).intValue(), new Rot90Op(i));
    }

    public RectF inverseTransform(RectF rect, int inputImageHeight, int inputImageWidth) {
        PointF pointFInverseTransform = inverseTransform(new PointF(rect.left, rect.top), inputImageHeight, inputImageWidth);
        PointF pointFInverseTransform2 = inverseTransform(new PointF(rect.right, rect.bottom), inputImageHeight, inputImageWidth);
        return new RectF(Math.min(pointFInverseTransform.x, pointFInverseTransform2.x), Math.min(pointFInverseTransform.y, pointFInverseTransform2.y), Math.max(pointFInverseTransform.x, pointFInverseTransform2.x), Math.max(pointFInverseTransform.y, pointFInverseTransform2.y));
    }
}
