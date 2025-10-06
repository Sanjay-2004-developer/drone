package com.applovin.impl.sdk.utils;

import android.content.Context;

/* loaded from: classes.dex */
public class g {
    public static int a(int i2, Context context) {
        if (h.KY()) {
            return context.getColor(i2);
        }
        return context.getResources().getColor(i2);
    }
}
