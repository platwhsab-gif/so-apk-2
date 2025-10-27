package com.nineoldandroids.animation;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.animation.AnimationUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public class AnimatorInflater {
    private static final int AnimatorSet_ordering = 0;
    private static final int Animator_duration = 1;
    private static final int Animator_interpolator = 0;
    private static final int Animator_repeatCount = 3;
    private static final int Animator_repeatMode = 4;
    private static final int Animator_startOffset = 2;
    private static final int Animator_valueFrom = 5;
    private static final int Animator_valueTo = 6;
    private static final int Animator_valueType = 7;
    private static final int PropertyAnimator_propertyName = 0;
    private static final int TOGETHER = 0;
    private static final int VALUE_TYPE_FLOAT = 0;
    private static final int[] AnimatorSet = {R.attr.ordering};
    private static final int[] PropertyAnimator = {R.attr.propertyName};
    private static final int[] Animator = {R.attr.interpolator, R.attr.duration, R.attr.startOffset, R.attr.repeatCount, R.attr.repeatMode, R.attr.valueFrom, R.attr.valueTo, R.attr.valueType};

    public static Animator loadAnimator(Context context, int id) throws Resources.NotFoundException {
        XmlResourceParser parser = null;
        try {
            try {
                try {
                    parser = context.getResources().getAnimation(id);
                    return createAnimatorFromXml(context, parser);
                } catch (IOException ex) {
                    Resources.NotFoundException rnf = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(id));
                    rnf.initCause(ex);
                    throw rnf;
                }
            } catch (XmlPullParserException ex2) {
                Resources.NotFoundException rnf2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(id));
                rnf2.initCause(ex2);
                throw rnf2;
            }
        } finally {
            if (parser != null) {
                parser.close();
            }
        }
    }

    private static Animator createAnimatorFromXml(Context c, XmlPullParser parser) throws XmlPullParserException, IOException {
        return createAnimatorFromXml(c, parser, Xml.asAttributeSet(parser), null, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:
    
        if (r21 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        if (r6 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a9, code lost:
    
        r5 = new com.nineoldandroids.animation.Animator[r6.size()];
        r9 = 0;
        r8 = r6.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b8, code lost:
    
        if (r8.hasNext() == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        r5[r9] = r8.next();
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c6, code lost:
    
        if (r22 != 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c8, code lost:
    
        r21.playTogether(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cd, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ce, code lost:
    
        r21.playSequentially(r5);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.nineoldandroids.animation.Animator createAnimatorFromXml(android.content.Context r18, org.xmlpull.v1.XmlPullParser r19, android.util.AttributeSet r20, com.nineoldandroids.animation.AnimatorSet r21, int r22) throws org.xmlpull.v1.XmlPullParserException, android.content.res.Resources.NotFoundException, java.io.IOException {
        /*
            r4 = 0
            r6 = 0
            int r7 = r19.getDepth()
        L6:
            int r14 = r19.next()
            r15 = 3
            if (r14 != r15) goto L13
            int r15 = r19.getDepth()
            if (r15 <= r7) goto La5
        L13:
            r15 = 1
            if (r14 == r15) goto La5
            r15 = 2
            if (r14 != r15) goto L6
            java.lang.String r11 = r19.getName()
            java.lang.String r15 = "objectAnimator"
            boolean r15 = r11.equals(r15)
            if (r15 == 0) goto L3a
            r0 = r18
            r1 = r20
            com.nineoldandroids.animation.ObjectAnimator r4 = loadObjectAnimator(r0, r1)
        L2d:
            if (r21 == 0) goto L6
            if (r6 != 0) goto L36
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L36:
            r6.add(r4)
            goto L6
        L3a:
            java.lang.String r15 = "animator"
            boolean r15 = r11.equals(r15)
            if (r15 == 0) goto L4c
            r15 = 0
            r0 = r18
            r1 = r20
            com.nineoldandroids.animation.ValueAnimator r4 = loadAnimator(r0, r1, r15)
            goto L2d
        L4c:
            java.lang.String r15 = "set"
            boolean r15 = r11.equals(r15)
            if (r15 == 0) goto L88
            com.nineoldandroids.animation.AnimatorSet r4 = new com.nineoldandroids.animation.AnimatorSet
            r4.<init>()
            int[] r15 = com.nineoldandroids.animation.AnimatorInflater.AnimatorSet
            r0 = r18
            r1 = r20
            android.content.res.TypedArray r3 = r0.obtainStyledAttributes(r1, r15)
            android.util.TypedValue r13 = new android.util.TypedValue
            r13.<init>()
            r15 = 0
            r3.getValue(r15, r13)
            int r15 = r13.type
            r16 = 16
            r0 = r16
            if (r15 != r0) goto L86
            int r12 = r13.data
        L76:
            r15 = r4
            com.nineoldandroids.animation.AnimatorSet r15 = (com.nineoldandroids.animation.AnimatorSet) r15
            r0 = r18
            r1 = r19
            r2 = r20
            createAnimatorFromXml(r0, r1, r2, r15, r12)
            r3.recycle()
            goto L2d
        L86:
            r12 = 0
            goto L76
        L88:
            java.lang.RuntimeException r15 = new java.lang.RuntimeException
            java.lang.StringBuilder r16 = new java.lang.StringBuilder
            r16.<init>()
            java.lang.String r17 = "Unknown animator name: "
            java.lang.StringBuilder r16 = r16.append(r17)
            java.lang.String r17 = r19.getName()
            java.lang.StringBuilder r16 = r16.append(r17)
            java.lang.String r16 = r16.toString()
            r15.<init>(r16)
            throw r15
        La5:
            if (r21 == 0) goto Lcd
            if (r6 == 0) goto Lcd
            int r15 = r6.size()
            com.nineoldandroids.animation.Animator[] r5 = new com.nineoldandroids.animation.Animator[r15]
            r9 = 0
            java.util.Iterator r8 = r6.iterator()
        Lb4:
            boolean r15 = r8.hasNext()
            if (r15 == 0) goto Lc6
            java.lang.Object r3 = r8.next()
            com.nineoldandroids.animation.Animator r3 = (com.nineoldandroids.animation.Animator) r3
            int r10 = r9 + 1
            r5[r9] = r3
            r9 = r10
            goto Lb4
        Lc6:
            if (r22 != 0) goto Lce
            r0 = r21
            r0.playTogether(r5)
        Lcd:
            return r4
        Lce:
            r0 = r21
            r0.playSequentially(r5)
            goto Lcd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nineoldandroids.animation.AnimatorInflater.createAnimatorFromXml(android.content.Context, org.xmlpull.v1.XmlPullParser, android.util.AttributeSet, com.nineoldandroids.animation.AnimatorSet, int):com.nineoldandroids.animation.Animator");
    }

    private static ObjectAnimator loadObjectAnimator(Context context, AttributeSet attrs) throws Resources.NotFoundException {
        ObjectAnimator anim = new ObjectAnimator();
        loadAnimator(context, attrs, anim);
        TypedArray a = context.obtainStyledAttributes(attrs, PropertyAnimator);
        String propertyName = a.getString(0);
        anim.setPropertyName(propertyName);
        a.recycle();
        return anim;
    }

    private static ValueAnimator loadAnimator(Context context, AttributeSet attrs, ValueAnimator anim) throws Resources.NotFoundException {
        int valueTo;
        int valueFrom;
        int valueTo2;
        TypedArray a = context.obtainStyledAttributes(attrs, Animator);
        long duration = a.getInt(1, 0);
        long startDelay = a.getInt(2, 0);
        int valueType = a.getInt(7, 0);
        if (anim == null) {
            anim = new ValueAnimator();
        }
        boolean getFloats = valueType == 0;
        TypedValue tvFrom = a.peekValue(5);
        boolean hasFrom = tvFrom != null;
        int fromType = hasFrom ? tvFrom.type : 0;
        TypedValue tvTo = a.peekValue(6);
        boolean hasTo = tvTo != null;
        int toType = hasTo ? tvTo.type : 0;
        if ((hasFrom && fromType >= 28 && fromType <= 31) || (hasTo && toType >= 28 && toType <= 31)) {
            getFloats = false;
            anim.setEvaluator(new ArgbEvaluator());
        }
        if (getFloats) {
            if (hasFrom) {
                float valueFrom2 = fromType == 5 ? a.getDimension(5, 0.0f) : a.getFloat(5, 0.0f);
                if (hasTo) {
                    float valueTo3 = toType == 5 ? a.getDimension(6, 0.0f) : a.getFloat(6, 0.0f);
                    anim.setFloatValues(valueFrom2, valueTo3);
                } else {
                    anim.setFloatValues(valueFrom2);
                }
            } else {
                float valueTo4 = toType == 5 ? a.getDimension(6, 0.0f) : a.getFloat(6, 0.0f);
                anim.setFloatValues(valueTo4);
            }
        } else if (hasFrom) {
            if (fromType == 5) {
                valueFrom = (int) a.getDimension(5, 0.0f);
            } else {
                valueFrom = (fromType < 28 || fromType > 31) ? a.getInt(5, 0) : a.getColor(5, 0);
            }
            if (hasTo) {
                if (toType == 5) {
                    valueTo2 = (int) a.getDimension(6, 0.0f);
                } else {
                    valueTo2 = (toType < 28 || toType > 31) ? a.getInt(6, 0) : a.getColor(6, 0);
                }
                anim.setIntValues(valueFrom, valueTo2);
            } else {
                anim.setIntValues(valueFrom);
            }
        } else if (hasTo) {
            if (toType == 5) {
                valueTo = (int) a.getDimension(6, 0.0f);
            } else {
                valueTo = (toType < 28 || toType > 31) ? a.getInt(6, 0) : a.getColor(6, 0);
            }
            anim.setIntValues(valueTo);
        }
        anim.setDuration(duration);
        anim.setStartDelay(startDelay);
        if (a.hasValue(3)) {
            anim.setRepeatCount(a.getInt(3, 0));
        }
        if (a.hasValue(4)) {
            anim.setRepeatMode(a.getInt(4, 1));
        }
        int resID = a.getResourceId(0, 0);
        if (resID > 0) {
            anim.setInterpolator(AnimationUtils.loadInterpolator(context, resID));
        }
        a.recycle();
        return anim;
    }
}
