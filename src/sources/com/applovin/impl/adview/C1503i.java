package com.applovin.impl.adview;

import android.content.Context;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.applovin.impl.sdk.C1820x;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.applovin.impl.adview.i */
/* loaded from: classes.dex */
public class C1503i extends WebView {
    private static Boolean ahy;
    private final AtomicReference<MotionEvent> ahz;

    public C1503i(Context context) {
        super(context);
        this.ahz = new AtomicReference<>();
        if (ahy == null) {
            try {
                WebView.class.getDeclaredMethod("onTouchEvent", MotionEvent.class);
                ahy = true;
            } catch (NoSuchMethodException unused) {
                C1820x.m10024H("AppLovinSdk", "WebView.onTouchEvent() not implemented");
                ahy = false;
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.ahz.set(MotionEvent.obtain(motionEvent));
        if (ahy.booleanValue()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    /* renamed from: rz */
    public boolean m7020rz() {
        return this.ahz.get() != null;
    }

    public MotionEvent getLastClickEvent() {
        return this.ahz.get();
    }

    public MotionEvent getAndClearLastClickEvent() {
        return this.ahz.getAndSet(null);
    }
}
