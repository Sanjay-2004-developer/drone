package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.controller.C7219f0;
import com.ironsource.sdk.handlers.C7260a;
import com.ironsource.services.C7300a;
import p442q.InterfaceC8911g;

/* renamed from: com.ironsource.sdk.controller.n */
/* loaded from: classes3.dex */
public class C7229n extends FrameLayout implements InterfaceC8911g {

    /* renamed from: a */
    private Context f18175a;

    /* renamed from: b */
    private C7219f0 f18176b;

    /* renamed from: com.ironsource.sdk.controller.n$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup windowDecorViewGroup = C7229n.this.getWindowDecorViewGroup();
            if (windowDecorViewGroup != null) {
                windowDecorViewGroup.addView(C7229n.this);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.n$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup windowDecorViewGroup = C7229n.this.getWindowDecorViewGroup();
            if (windowDecorViewGroup != null) {
                windowDecorViewGroup.removeView(C7229n.this);
            }
        }
    }

    public C7229n(Context context) {
        super(context);
        this.f18175a = context;
        setClickable(true);
    }

    /* renamed from: a */
    private void m23412a() {
        ((Activity) this.f18175a).runOnUiThread(new a());
    }

    /* renamed from: a */
    private void m23413a(int i2, int i3) {
        try {
            Context context = this.f18175a;
            if (context != null) {
                int m23926m = C7300a.m23926m(context);
                if (m23926m == 1) {
                    setPadding(0, i2, 0, i3);
                } else if (m23926m == 2) {
                    setPadding(0, i2, i3, 0);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private void m23414b() {
        ((Activity) this.f18175a).runOnUiThread(new b());
    }

    private int getNavigationBarPadding() {
        Activity activity = (Activity) this.f18175a;
        try {
            Rect rect = new Rect();
            activity.getWindow().getDecorView().getDrawingRect(rect);
            Rect rect2 = new Rect();
            activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect2);
            if (C7300a.m23926m(activity) == 1) {
                int i2 = rect.bottom - rect2.bottom;
                if (i2 > 0) {
                    return i2;
                }
                return 0;
            }
            int i3 = rect.right - rect2.right;
            if (i3 > 0) {
                return i3;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    private int getStatusBarHeight() {
        int identifier;
        try {
            Context context = this.f18175a;
            if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", DtbConstants.NATIVE_OS_NAME)) > 0) {
                return this.f18175a.getResources().getDimensionPixelSize(identifier);
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    private int getStatusBarPadding() {
        int statusBarHeight;
        if (!((((Activity) this.f18175a).getWindow().getAttributes().flags & 1024) != 0) && (statusBarHeight = getStatusBarHeight()) > 0) {
            return statusBarHeight;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ViewGroup getWindowDecorViewGroup() {
        Activity activity = (Activity) this.f18175a;
        if (activity != null) {
            return (ViewGroup) activity.getWindow().getDecorView();
        }
        return null;
    }

    /* renamed from: a */
    public void m23415a(C7219f0 c7219f0) {
        this.f18176b = c7219f0;
        c7219f0.setOnWebViewControllerChangeListener(this);
        this.f18176b.requestFocus();
        this.f18175a = this.f18176b.getCurrentActivityContext();
        m23413a(getStatusBarPadding(), getNavigationBarPadding());
        m23412a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f18176b.m23294q();
        this.f18176b.m23266a(true, C7198a.h.f17583Z);
    }

    @Override // p442q.InterfaceC8911g
    public boolean onBackButtonPressed() {
        return C7260a.m23577a().m23578a((Activity) this.f18175a);
    }

    @Override // p442q.InterfaceC8911g
    public void onCloseRequested() {
        m23414b();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f18176b.m23291n();
        this.f18176b.m23266a(false, C7198a.h.f17583Z);
        C7219f0 c7219f0 = this.f18176b;
        if (c7219f0 != null) {
            c7219f0.setState(C7219f0.y.Gone);
            this.f18176b.m23292o();
            this.f18176b.m23293p();
        }
        removeAllViews();
    }

    @Override // p442q.InterfaceC8911g
    public void onOrientationChanged(String str, int i2) {
    }
}
