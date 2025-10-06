package com.applovin.impl.adview.activity;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.sdk.AppLovinSdkUtils;

/* renamed from: com.applovin.impl.adview.activity.b */
/* loaded from: classes.dex */
public class C1488b {
    private final Activity ahM;
    private final int aiH;
    private final int aiI;
    private final boolean aiJ;
    private final boolean aiK;

    public C1488b(Activity activity) {
        this.ahM = activity;
        int m9931ag = AbstractC1812u.m9931ag(activity);
        this.aiI = m9931ag;
        boolean isTablet = AppLovinSdkUtils.isTablet(activity);
        this.aiJ = isTablet;
        this.aiH = m6789p(m9931ag, isTablet);
        this.aiK = isTablet && 2 == m6790v(activity);
    }

    /* renamed from: c */
    public void m6791c(AbstractC1694e abstractC1694e) {
        int i2;
        if (abstractC1694e.m8587Gr() && (i2 = this.aiH) != -1) {
            m6788gd(i2);
        } else {
            m6787a(abstractC1694e.m8573Gb());
        }
    }

    /* renamed from: p */
    private int m6789p(int i2, boolean z) {
        if (z && this.aiK) {
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 1) {
                return 9;
            }
            if (i2 == 2) {
                return 8;
            }
            return i2 == 3 ? 1 : -1;
        }
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 9;
        }
        return i2 == 3 ? 8 : -1;
    }

    /* renamed from: a */
    private void m6787a(AbstractC1694e.b bVar) {
        if (bVar == AbstractC1694e.b.ACTIVITY_PORTRAIT) {
            if (this.aiJ && this.aiK) {
                int i2 = this.aiI;
                if (i2 != 1 && i2 != 3) {
                    m6788gd(1);
                    return;
                } else if (i2 == 1) {
                    m6788gd(9);
                    return;
                } else {
                    m6788gd(1);
                    return;
                }
            }
            int i3 = this.aiI;
            if (i3 != 0 && i3 != 2) {
                m6788gd(1);
                return;
            } else {
                m6788gd(i3 != 0 ? 9 : 1);
                return;
            }
        }
        if (bVar == AbstractC1694e.b.ACTIVITY_LANDSCAPE) {
            if (this.aiJ && this.aiK) {
                int i4 = this.aiI;
                if (i4 != 0 && i4 != 2) {
                    m6788gd(0);
                    return;
                } else {
                    m6788gd(i4 != 2 ? 0 : 8);
                    return;
                }
            }
            int i5 = this.aiI;
            if (i5 != 1 && i5 != 3) {
                m6788gd(0);
            } else {
                m6788gd(i5 == 1 ? 0 : 8);
            }
        }
    }

    /* renamed from: v */
    private static int m6790v(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        return (((rotation == 0 || rotation == 2) && configuration.orientation == 2) || ((rotation == 1 || rotation == 3) && configuration.orientation == 1)) ? 2 : 1;
    }

    /* renamed from: gd */
    private void m6788gd(int i2) {
        try {
            this.ahM.setRequestedOrientation(i2);
        } catch (Throwable unused) {
        }
    }
}
