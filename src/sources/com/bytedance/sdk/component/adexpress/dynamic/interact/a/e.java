package com.bytedance.sdk.component.adexpress.dynamic.interact.a;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.interact.h;

/* compiled from: TapTouch.java */
/* loaded from: classes2.dex */
public class e implements View.OnTouchListener {

    /* renamed from: c, reason: collision with root package name */
    private static int f2901c = 10;

    /* renamed from: a, reason: collision with root package name */
    private float f2902a;

    /* renamed from: b, reason: collision with root package name */
    private float f2903b;

    /* renamed from: d, reason: collision with root package name */
    private boolean f2904d;

    /* renamed from: e, reason: collision with root package name */
    private h f2905e;

    public e(h hVar) {
        this.f2905e = hVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f2902a = motionEvent.getX();
            this.f2903b = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.f2902a) >= f2901c || Math.abs(y - this.f2903b) >= f2901c) {
                    this.f2904d = true;
                }
            } else if (action == 3) {
                this.f2904d = false;
            }
        } else {
            if (this.f2904d) {
                this.f2904d = false;
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.f2902a) >= f2901c || Math.abs(y2 - this.f2903b) >= f2901c) {
                this.f2904d = false;
            } else {
                h hVar = this.f2905e;
                if (hVar != null) {
                    hVar.a();
                }
            }
        }
        return true;
    }
}
