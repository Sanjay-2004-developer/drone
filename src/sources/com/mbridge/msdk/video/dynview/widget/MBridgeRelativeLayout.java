package com.mbridge.msdk.video.dynview.widget;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.mbridge.msdk.video.dynview.moffer.InterfaceC8305b;
import com.mbridge.msdk.video.dynview.moffer.InterfaceC8307d;

/* loaded from: classes4.dex */
public class MBridgeRelativeLayout extends RelativeLayout {

    /* renamed from: a */
    private InterfaceC8307d f23601a;

    /* renamed from: b */
    private boolean f23602b;

    /* renamed from: c */
    private AnimatorSet f23603c;

    /* renamed from: d */
    private boolean f23604d;

    /* renamed from: e */
    private InterfaceC8305b f23605e;

    public MBridgeRelativeLayout(Context context) {
        super(context);
    }

    public MBridgeRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBridgeRelativeLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public void setAnimatorSet(AnimatorSet animatorSet) {
        this.f23603c = animatorSet;
    }

    public void setMoreOfferShowFailedCallBack(InterfaceC8307d interfaceC8307d) {
        this.f23601a = interfaceC8307d;
    }

    public void setMoreOfferCacheReportCallBack(InterfaceC8305b interfaceC8305b) {
        this.f23605e = interfaceC8305b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        AnimatorSet animatorSet = this.f23603c;
        if (animatorSet != null) {
            try {
                animatorSet.start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        InterfaceC8307d interfaceC8307d;
        super.onDetachedFromWindow();
        if (!this.f23602b && (interfaceC8307d = this.f23601a) != null) {
            this.f23602b = true;
            interfaceC8307d.mo28287a();
        }
        AnimatorSet animatorSet = this.f23603c;
        if (animatorSet != null) {
            try {
                animatorSet.cancel();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i2) {
        InterfaceC8305b interfaceC8305b;
        super.onVisibilityChanged(view, i2);
        if (!(view instanceof MBridgeRelativeLayout) || i2 != 0 || (interfaceC8305b = this.f23605e) == null || this.f23604d) {
            return;
        }
        this.f23604d = true;
        interfaceC8305b.mo28286a();
    }
}
