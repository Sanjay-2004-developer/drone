package com.bytedance.sdk.component.utils;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;

/* compiled from: HackTouchDelegate.java */
/* renamed from: com.bytedance.sdk.component.utils.g */
/* loaded from: classes2.dex */
public class C2523g extends TouchDelegate {

    /* renamed from: a */
    private View f8709a;

    /* renamed from: b */
    private Rect f8710b;

    /* renamed from: c */
    private Rect f8711c;

    /* renamed from: d */
    private boolean f8712d;

    /* renamed from: e */
    private int f8713e;

    public C2523g(Rect rect, View view) {
        super(rect, view);
        this.f8710b = rect;
        this.f8713e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        Rect rect2 = new Rect(rect);
        this.f8711c = rect2;
        int i2 = this.f8713e;
        rect2.inset(-i2, -i2);
        this.f8709a = view;
    }

    @Override // android.view.TouchDelegate
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action != 0) {
            if (action == 1 || action == 2) {
                boolean z3 = this.f8712d;
                if (z3) {
                    z = this.f8711c.contains(x, y);
                    z2 = z3;
                } else {
                    z2 = z3;
                }
            } else {
                if (action == 3) {
                    boolean z4 = this.f8712d;
                    this.f8712d = false;
                    z2 = z4;
                }
                z = true;
                z2 = false;
            }
            z = true;
        } else if (this.f8710b.contains(x, y)) {
            this.f8712d = true;
            z = true;
        } else {
            this.f8712d = false;
            z = true;
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        View view = this.f8709a;
        if (z) {
            motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
        } else {
            float f2 = -(this.f8713e * 2);
            motionEvent.setLocation(f2, f2);
        }
        if (view.getVisibility() == 0) {
            return view.dispatchTouchEvent(motionEvent);
        }
        return false;
    }
}
