package com.applovin.impl.adview;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.applovin.impl.adview.j */
/* loaded from: classes.dex */
public abstract class AbstractC1504j extends View {

    /* renamed from: E */
    protected final Context f5582E;
    protected float ahA;

    public abstract a getStyle();

    /* renamed from: com.applovin.impl.adview.j$a */
    public enum a {
        WHITE_ON_BLACK(0),
        WHITE_ON_TRANSPARENT(1),
        INVISIBLE(2),
        TRANSPARENT_SKIP(3);

        private final int ahF;

        a(int i2) {
            this.ahF = i2;
        }

        public int getValue() {
            return this.ahF;
        }
    }

    protected AbstractC1504j(Context context) {
        super(context);
        this.ahA = 1.0f;
        this.f5582E = context;
    }

    public void setViewScale(float f2) {
        this.ahA = f2;
    }

    public float getSize() {
        return this.ahA * 30.0f;
    }

    /* renamed from: fZ */
    public void mo7022fZ(int i2) {
        setViewScale(i2 / 30.0f);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = (int) getSize();
            layoutParams.height = (int) getSize();
        }
    }

    /* renamed from: a */
    public static AbstractC1504j m7021a(a aVar, Context context) {
        if (aVar.equals(a.INVISIBLE)) {
            return new C1512r(context);
        }
        if (aVar.equals(a.WHITE_ON_TRANSPARENT)) {
            return new C1513s(context);
        }
        if (aVar.equals(a.TRANSPARENT_SKIP)) {
            return new C1514t(context);
        }
        return new C1520z(context);
    }
}
