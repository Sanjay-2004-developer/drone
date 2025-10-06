package com.applovin.impl.b;

import android.content.Context;
import android.net.Uri;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.sdk.utils.y;
import com.applovin.impl.sdk.x;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public class g {
    private Uri aXF;
    private Uri aXG;
    private int dE;
    private int height;
    public final Set<k> aXi = new HashSet();
    public final Set<k> aXE = new HashSet();

    public static g a(y yVar, com.applovin.impl.sdk.n nVar) {
        if (yVar == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (nVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        y dK = yVar.dK("StaticResource");
        if (dK == null || !URLUtil.isValidUrl(dK.LK())) {
            nVar.BN();
            if (!x.Fn()) {
                return null;
            }
            nVar.BN().i("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
            return null;
        }
        g gVar = new g();
        gVar.aXF = Uri.parse(dK.LK());
        y dL = yVar.dL("IconClickThrough");
        if (dL != null && URLUtil.isValidUrl(dL.LK())) {
            gVar.aXG = Uri.parse(dL.LK());
        }
        String str = yVar.LJ().get("width");
        int i2 = 0;
        int parseInt = (str == null || Integer.parseInt(str) <= 0) ? 0 : Integer.parseInt(str);
        String str2 = yVar.LJ().get("height");
        if (str2 != null && Integer.parseInt(str2) > 0) {
            i2 = Integer.parseInt(str2);
        }
        int intValue = ((Integer) nVar.a(com.applovin.impl.sdk.c.b.aPz)).intValue();
        if (parseInt > 0 && i2 > 0) {
            double d2 = parseInt / i2;
            int min = Math.min(Math.max(parseInt, i2), intValue);
            if (parseInt >= i2) {
                gVar.dE = min;
                gVar.height = (int) (min / d2);
            } else {
                gVar.height = min;
                gVar.dE = (int) (min * d2);
            }
        } else {
            gVar.height = intValue;
            gVar.dE = intValue;
        }
        return gVar;
    }

    public static ImageView b(Uri uri, Context context, com.applovin.impl.sdk.n nVar) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(true);
        imageView.setVisibility(8);
        com.applovin.impl.sdk.utils.l.a(imageView, uri.toString(), nVar);
        return imageView;
    }

    public Uri Mv() {
        return this.aXF;
    }

    public Uri Mw() {
        return this.aXG;
    }

    public int getWidth() {
        return this.dE;
    }

    public int getHeight() {
        return this.height;
    }

    public Set<k> Mp() {
        return this.aXi;
    }

    public Set<k> Mx() {
        return this.aXE;
    }

    public String toString() {
        return "VastIndustryIcon{imageUri='" + Mv() + "', clickUri='" + Mw() + "', width=" + getWidth() + ", height=" + getHeight() + "}";
    }
}
