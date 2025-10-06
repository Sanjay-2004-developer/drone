package com.applovin.impl.mediation.p076a;

import android.graphics.Color;
import androidx.core.view.ViewCompat;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.mediation.a.c */
/* loaded from: classes.dex */
public class C1545c {
    private final JSONObject aus;

    public C1545c(JSONObject jSONObject) {
        this.aus = jSONObject == null ? new JSONObject() : jSONObject;
    }

    /* renamed from: mN */
    public int m7304mN() {
        String string = JsonUtils.getString(this.aus, "background_color", null);
        return string != null ? Color.parseColor(string) : ViewCompat.MEASURED_STATE_MASK;
    }

    /* renamed from: xn */
    public int m7305xn() {
        return JsonUtils.getInt(this.aus, "close_button_top_margin", 20);
    }

    /* renamed from: xo */
    public int m7306xo() {
        return JsonUtils.getInt(this.aus, "close_button_h_margin", 5);
    }

    /* renamed from: xp */
    public int m7307xp() {
        return JsonUtils.getInt(this.aus, "close_button_size", 30);
    }

    /* renamed from: xq */
    public int m7308xq() {
        return JsonUtils.getInt(this.aus, "close_button_extended_touch_area_size", 10);
    }

    /* renamed from: xr */
    public long m7309xr() {
        return JsonUtils.getLong(this.aus, "close_button_delay_ms", 3000L);
    }
}
