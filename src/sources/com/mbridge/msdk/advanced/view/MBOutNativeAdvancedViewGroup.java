package com.mbridge.msdk.advanced.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.mbridge.msdk.advanced.p306b.C7322c;

/* loaded from: classes3.dex */
public class MBOutNativeAdvancedViewGroup extends RelativeLayout {

    /* renamed from: a */
    private C7322c f18891a;

    public void setProvider(C7322c c7322c) {
        this.f18891a = c7322c;
    }

    public MBOutNativeAdvancedViewGroup(Context context) {
        super(context);
    }

    public MBOutNativeAdvancedViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBOutNativeAdvancedViewGroup(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f18891a != null) {
            m24190a(1);
            if (getVisibility() == 0) {
                m24190a(2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C7322c c7322c = this.f18891a;
        if (c7322c != null) {
            c7322c.m24120e(1);
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            m24190a(2);
            if (getParent() != null) {
                m24190a(1);
                return;
            }
            return;
        }
        C7322c c7322c = this.f18891a;
        if (c7322c != null) {
            c7322c.m24120e(2);
        }
    }

    /* renamed from: a */
    private void m24190a(final int i2) {
        postDelayed(new Runnable() { // from class: com.mbridge.msdk.advanced.view.MBOutNativeAdvancedViewGroup.1
            @Override // java.lang.Runnable
            public final void run() {
                if (MBOutNativeAdvancedViewGroup.this.f18891a != null) {
                    MBOutNativeAdvancedViewGroup.this.f18891a.m24118d(i2);
                }
            }
        }, 200L);
    }
}
