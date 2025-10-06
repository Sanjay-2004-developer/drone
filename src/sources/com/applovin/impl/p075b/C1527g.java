package com.applovin.impl.p075b;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1803l;
import com.applovin.impl.sdk.utils.C1816y;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.applovin.impl.b.g */
/* loaded from: classes.dex */
public class C1527g {
    private Uri aXF;
    private Uri aXG;

    /* renamed from: dE */
    private int f5585dE;
    private int height;
    public final Set<C1531k> aXi = new HashSet();
    public final Set<C1531k> aXE = new HashSet();

    /* renamed from: a */
    public static C1527g m7192a(C1816y c1816y, C1760n c1760n) {
        if (c1816y == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c1760n == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        C1816y m9994dK = c1816y.m9994dK("StaticResource");
        if (m9994dK == null || !URLUtil.isValidUrl(m9994dK.m9991LK())) {
            c1760n.m9105BN();
            if (!C1820x.m10022Fn()) {
                return null;
            }
            c1760n.m9105BN().m10036i("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
            return null;
        }
        C1527g c1527g = new C1527g();
        c1527g.aXF = Uri.parse(m9994dK.m9991LK());
        C1816y m9995dL = c1816y.m9995dL("IconClickThrough");
        if (m9995dL != null && URLUtil.isValidUrl(m9995dL.m9991LK())) {
            c1527g.aXG = Uri.parse(m9995dL.m9991LK());
        }
        String str = c1816y.m9990LJ().get("width");
        int i2 = 0;
        int parseInt = (str == null || Integer.parseInt(str) <= 0) ? 0 : Integer.parseInt(str);
        String str2 = c1816y.m9990LJ().get("height");
        if (str2 != null && Integer.parseInt(str2) > 0) {
            i2 = Integer.parseInt(str2);
        }
        int intValue = ((Integer) c1760n.m9165a(C1709b.aPz)).intValue();
        if (parseInt > 0 && i2 > 0) {
            double d2 = parseInt / i2;
            int min = Math.min(Math.max(parseInt, i2), intValue);
            if (parseInt >= i2) {
                c1527g.f5585dE = min;
                c1527g.height = (int) (min / d2);
            } else {
                c1527g.height = min;
                c1527g.f5585dE = (int) (min * d2);
            }
        } else {
            c1527g.height = intValue;
            c1527g.f5585dE = intValue;
        }
        return c1527g;
    }

    /* renamed from: b */
    public static ImageView m7193b(Uri uri, Context context, C1760n c1760n) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(true);
        imageView.setVisibility(8);
        C1803l.m9703a(imageView, uri.toString(), c1760n);
        return imageView;
    }

    /* renamed from: Mv */
    public Uri m7195Mv() {
        return this.aXF;
    }

    /* renamed from: Mw */
    public Uri m7196Mw() {
        return this.aXG;
    }

    public int getWidth() {
        return this.f5585dE;
    }

    public int getHeight() {
        return this.height;
    }

    /* renamed from: Mp */
    public Set<C1531k> m7194Mp() {
        return this.aXi;
    }

    /* renamed from: Mx */
    public Set<C1531k> m7197Mx() {
        return this.aXE;
    }

    public String toString() {
        return "VastIndustryIcon{imageUri='" + m7195Mv() + "', clickUri='" + m7196Mw() + "', width=" + getWidth() + ", height=" + getHeight() + "}";
    }
}
