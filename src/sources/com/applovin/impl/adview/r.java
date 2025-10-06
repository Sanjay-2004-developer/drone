package com.applovin.impl.adview;

import android.content.Context;
import com.applovin.impl.adview.j;

/* loaded from: classes.dex */
public final class r extends j {
    public r(Context context) {
        super(context);
    }

    @Override // com.applovin.impl.adview.j
    public j.a getStyle() {
        return j.a.INVISIBLE;
    }

    @Override // com.applovin.impl.adview.j
    public void fZ(int i2) {
        setViewScale(i2 / 30.0f);
    }
}
