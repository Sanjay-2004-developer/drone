package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public class MBSplashShakeView extends MBLinearLayout {

    /* renamed from: a */
    private final String f19499a;

    /* renamed from: b */
    private final String f19500b;

    /* renamed from: c */
    private final String f19501c;

    /* renamed from: d */
    private final String f19502d;

    /* renamed from: e */
    private final String f19503e;

    /* renamed from: f */
    private final String f19504f;

    /* renamed from: g */
    private ImageView f19505g;

    /* renamed from: h */
    private Animation f19506h;

    public MBSplashShakeView(Context context) {
        super(context);
        this.f19499a = "浏览第三方应用";
        this.f19500b = "View";
        this.f19501c = "打开第三方应用";
        this.f19502d = "Open";
        this.f19503e = "下载第三方应用";
        this.f19504f = "Install";
    }

    public MBSplashShakeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f19499a = "浏览第三方应用";
        this.f19500b = "View";
        this.f19501c = "打开第三方应用";
        this.f19502d = "Open";
        this.f19503e = "下载第三方应用";
        this.f19504f = "Install";
    }

    public MBSplashShakeView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19499a = "浏览第三方应用";
        this.f19500b = "View";
        this.f19501c = "打开第三方应用";
        this.f19502d = "Open";
        this.f19503e = "下载第三方应用";
        this.f19504f = "Install";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0125, code lost:
    
        if (r0 != false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initView(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.baseview.MBSplashShakeView.initView(java.lang.String):void");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.MBLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19505g != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(-10.0f, 10.0f, 1, 0.5f, 1, 0.5f);
            this.f19506h = rotateAnimation;
            rotateAnimation.setDuration(100L);
            this.f19506h.setRepeatMode(2);
            this.f19506h.setRepeatCount(-1);
            this.f19505g.startAnimation(this.f19506h);
        }
    }
}
