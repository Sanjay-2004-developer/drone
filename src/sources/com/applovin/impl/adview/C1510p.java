package com.applovin.impl.adview;

import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Map;

/* renamed from: com.applovin.impl.adview.p */
/* loaded from: classes.dex */
public class C1510p {
    private final Map<String, Object> agg;
    private final C1760n sdk;

    public String getIdentifier() {
        return "google watermark";
    }

    public C1510p(Map<String, Object> map, C1760n c1760n) {
        this.agg = map;
        this.sdk = c1760n;
    }

    /* renamed from: rM */
    public Drawable m7049rM() {
        Object obj = this.agg.get("google_watermark");
        if (!m7048U(obj)) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10036i("GoogleWatermarkGenerator", "Unable to render invalid watermark: " + obj);
            }
            return null;
        }
        try {
            byte[] decode = Base64.decode((String) obj, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(C1760n.getApplicationContext().getResources(), BitmapFactory.decodeByteArray(decode, 0, decode.length));
            bitmapDrawable.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            return bitmapDrawable;
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("GoogleWatermarkGenerator", "Failed to render watermark", th);
            }
            return null;
        }
    }

    /* renamed from: rN */
    public boolean m7050rN() {
        return m7048U(this.agg.get("google_watermark"));
    }

    /* renamed from: U */
    private boolean m7048U(Object obj) {
        return (obj instanceof String) && StringUtils.isValidString((String) obj);
    }
}
