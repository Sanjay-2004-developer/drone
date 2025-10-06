package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;

/* compiled from: AnimationWrapper.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    Paint f2621a;

    /* renamed from: b, reason: collision with root package name */
    Path f2622b = new Path();

    /* renamed from: c, reason: collision with root package name */
    Path f2623c = new Path();

    /* renamed from: d, reason: collision with root package name */
    private int f2624d;

    /* renamed from: e, reason: collision with root package name */
    private int f2625e;

    /* renamed from: f, reason: collision with root package name */
    private int f2626f;

    public a() {
        Paint paint = new Paint();
        this.f2621a = paint;
        paint.setAntiAlias(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0160 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.graphics.Canvas r24, com.bytedance.sdk.component.adexpress.dynamic.animation.view.b r25, android.view.View r26) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.animation.view.a.a(android.graphics.Canvas, com.bytedance.sdk.component.adexpress.dynamic.animation.view.b, android.view.View):void");
    }

    public void a(View view, float f2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) (this.f2626f * f2);
        view.setTranslationX((this.f2626f - layoutParams.width) / 2);
        if (view instanceof DynamicImageView) {
            int i2 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i2 >= viewGroup.getChildCount()) {
                    break;
                }
                viewGroup.getChildAt(i2).setTranslationX((-(this.f2626f - layoutParams.width)) / 2);
                i2++;
            }
        }
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.view.View r6, int r7, int r8) {
        /*
            r5 = this;
            int r0 = r7 / 2
            r5.f2624d = r0
            int r0 = r8 / 2
            r5.f2625e = r0
            java.lang.String r0 = ""
            int r1 = r5.f2626f
            if (r1 != 0) goto L1e
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
            int r1 = r1.width
            if (r1 <= 0) goto L1e
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
            int r1 = r1.width
            r5.f2626f = r1
        L1e:
            r1 = 0
            int r2 = com.bytedance.sdk.component.adexpress.dynamic.a.f2558d     // Catch: java.lang.Exception -> L3f
            java.lang.Object r2 = r6.getTag(r2)     // Catch: java.lang.Exception -> L3f
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L3f
            android.graphics.RectF r0 = new android.graphics.RectF     // Catch: java.lang.Exception -> L3c
            float r7 = (float) r7     // Catch: java.lang.Exception -> L3c
            float r3 = (float) r8     // Catch: java.lang.Exception -> L3c
            r0.<init>(r1, r1, r7, r3)     // Catch: java.lang.Exception -> L3c
            android.graphics.Path r7 = r5.f2623c     // Catch: java.lang.Exception -> L3c
            int r3 = r8 / 2
            float r3 = (float) r3     // Catch: java.lang.Exception -> L3c
            int r8 = r8 / 2
            float r8 = (float) r8     // Catch: java.lang.Exception -> L3c
            android.graphics.Path$Direction r4 = android.graphics.Path.Direction.CW     // Catch: java.lang.Exception -> L3c
            r7.addRoundRect(r0, r3, r8, r4)     // Catch: java.lang.Exception -> L3c
            goto L41
        L3c:
            r0 = r2
            goto L40
        L3f:
        L40:
            r2 = r0
        L41:
            java.lang.String r7 = "right"
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto L58
            int r7 = r5.f2624d
            int r7 = r7 * 2
            float r7 = (float) r7
            r6.setPivotX(r7)
            int r7 = r5.f2625e
            float r7 = (float) r7
            r6.setPivotY(r7)
            goto L76
        L58:
            java.lang.String r7 = "left"
            boolean r7 = r7.equals(r2)
            if (r7 == 0) goto L6a
            r6.setPivotX(r1)
            int r7 = r5.f2625e
            float r7 = (float) r7
            r6.setPivotY(r7)
            goto L76
        L6a:
            int r7 = r5.f2624d
            float r7 = (float) r7
            r6.setPivotX(r7)
            int r7 = r5.f2625e
            float r7 = (float) r7
            r6.setPivotY(r7)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.adexpress.dynamic.animation.view.a.a(android.view.View, int, int):void");
    }
}
