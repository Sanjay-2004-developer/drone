package com.mbridge.msdk.nativex.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;

/* loaded from: classes3.dex */
public class MBNativeRollView extends LinearLayout {

    /* renamed from: a */
    private RollingBCView f22057a;

    /* renamed from: b */
    private Context f22058b;

    /* renamed from: c */
    private NativeListener.FilpListener f22059c;

    /* renamed from: com.mbridge.msdk.nativex.view.MBNativeRollView$a */
    public interface InterfaceC7917a {
        /* renamed from: a */
        View m27203a(Frame frame, int i2);
    }

    public void setFilpListening(NativeListener.FilpListener filpListener) {
        if (filpListener != null) {
            this.f22059c = filpListener;
            this.f22057a.setFilpListening(filpListener);
        }
    }

    public MBNativeRollView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    public MBNativeRollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22058b = context;
        RollingBCView rollingBCView = new RollingBCView(context);
        this.f22057a = rollingBCView;
        addView(rollingBCView);
        this.f22057a.setLayoutParams(new LinearLayout.LayoutParams((int) (C7717af.m26293g(context) * 0.9d), -2));
        setClipChildren(false);
    }

    public MBNativeRollView(Context context) {
        this(context, null);
    }

    public void setData(List<Frame> list, Context context, String str, InterfaceC7917a interfaceC7917a) {
        this.f22057a.setData(list, context, str, interfaceC7917a);
    }

    public void setFrameWidth(int i2) {
        this.f22057a.setLayoutParams(new LinearLayout.LayoutParams(i2, -2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f22057a.dispatchTouchEvent(motionEvent);
    }
}
