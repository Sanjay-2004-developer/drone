package com.applovin.impl.adview;

import android.webkit.WebSettings;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import kotlinx.coroutines.DebugKt;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.adview.y */
/* loaded from: classes.dex */
public final class C1519y {
    private final JSONObject aiq;

    public C1519y(JSONObject jSONObject) {
        this.aiq = jSONObject;
    }

    /* renamed from: si */
    Integer m7096si() {
        String string = JsonUtils.getString(this.aiq, "mixed_content_mode", null);
        if (StringUtils.isValidString(string)) {
            if ("always_allow".equalsIgnoreCase(string)) {
                return 0;
            }
            if ("never_allow".equalsIgnoreCase(string)) {
                return 1;
            }
            if ("compatibility_mode".equalsIgnoreCase(string)) {
                return 2;
            }
        }
        return null;
    }

    /* renamed from: sj */
    WebSettings.PluginState m7097sj() {
        String string = JsonUtils.getString(this.aiq, "plugin_state", null);
        if (StringUtils.isValidString(string)) {
            if (DebugKt.DEBUG_PROPERTY_VALUE_ON.equalsIgnoreCase(string)) {
                return WebSettings.PluginState.ON;
            }
            if ("on_demand".equalsIgnoreCase(string)) {
                return WebSettings.PluginState.ON_DEMAND;
            }
            if (DebugKt.DEBUG_PROPERTY_VALUE_OFF.equalsIgnoreCase(string)) {
                return WebSettings.PluginState.OFF;
            }
        }
        return null;
    }

    /* renamed from: sk */
    Boolean m7098sk() {
        return JsonUtils.getBoolean(this.aiq, "allow_file_access", null);
    }

    /* renamed from: sl */
    Boolean m7099sl() {
        return JsonUtils.getBoolean(this.aiq, "load_with_overview_mode", null);
    }

    /* renamed from: sm */
    Boolean m7100sm() {
        return JsonUtils.getBoolean(this.aiq, "use_wide_view_port", null);
    }

    /* renamed from: sn */
    Boolean m7101sn() {
        return JsonUtils.getBoolean(this.aiq, "allow_content_access", null);
    }

    /* renamed from: so */
    Boolean m7102so() {
        return JsonUtils.getBoolean(this.aiq, "use_built_in_zoom_controls", null);
    }

    /* renamed from: sp */
    Boolean m7103sp() {
        return JsonUtils.getBoolean(this.aiq, "display_zoom_controls", null);
    }

    /* renamed from: sq */
    Boolean m7104sq() {
        return JsonUtils.getBoolean(this.aiq, "save_form_data", null);
    }

    /* renamed from: sr */
    Boolean m7105sr() {
        return JsonUtils.getBoolean(this.aiq, "geolocation_enabled", null);
    }

    /* renamed from: ss */
    Boolean m7106ss() {
        return JsonUtils.getBoolean(this.aiq, "need_initial_focus", null);
    }

    /* renamed from: st */
    Boolean m7107st() {
        return JsonUtils.getBoolean(this.aiq, "allow_file_access_from_file_urls", null);
    }

    /* renamed from: su */
    Boolean m7108su() {
        return JsonUtils.getBoolean(this.aiq, "allow_universal_access_from_file_urls", null);
    }

    /* renamed from: sv */
    Boolean m7109sv() {
        return JsonUtils.getBoolean(this.aiq, "offscreen_pre_raster", null);
    }

    /* renamed from: sw */
    Boolean m7110sw() {
        return JsonUtils.getBoolean(this.aiq, "algorithmic_darkening_allowed", null);
    }

    /* renamed from: sx */
    Boolean m7111sx() {
        return JsonUtils.getBoolean(this.aiq, "loads_images_automatically", null);
    }

    /* renamed from: sy */
    Boolean m7112sy() {
        return JsonUtils.getBoolean(this.aiq, "block_network_image", null);
    }
}
