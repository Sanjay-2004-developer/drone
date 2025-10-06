package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.provider.Settings;
import com.bytedance.sdk.component.adexpress.p160a.p162b.C2139a;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.core.C2883c;
import com.bytedance.sdk.openadsdk.core.C2924j;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.p244e.C2894c;
import com.bytedance.sdk.openadsdk.core.video.p253b.C3011a;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3144d;
import com.bytedance.sdk.openadsdk.p221b.p222a.C2690d;
import com.bytedance.sdk.openadsdk.p268k.C3104b;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3178m;
import com.bytedance.sdk.openadsdk.utils.C3183r;
import com.bytedance.sdk.openadsdk.utils.C3189x;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = new ArrayList();
    public static float animationScale = 1.0f;

    public static void maybeAsyncInitTask(Context context) {
        C3189x.m18491a();
        C3165ad.m18355a(context);
        m13992a(context);
        C2985o.m16728e().mo14194a();
        String m15949a = C2924j.m15949a(context);
        C2894c.m15654b(m15949a);
        C2690d.m14170a(m15949a);
        C2139a.m11234a();
        C3011a.m17032a().m17055b();
        initAnimationScale(context);
    }

    public static void initAnimationScale(Context context) {
        try {
            float f2 = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            animationScale = f2;
            if (f2 <= 0.0f) {
                animationScale = 1.0f;
            }
        } catch (Throwable unused) {
            animationScale = 1.0f;
        }
    }

    /* renamed from: a */
    private static void m13992a(Context context) {
        C2883c.m15594a(context).m15597a("uuid", C3183r.m18451a());
    }

    public static void initMemoryData() {
        C2985o.m16727d();
        C3144d.m18131a("ttopenadsdk", "a", 0);
        C3144d.m18131a("sp_global_file", "a", 0);
        C3144d.m18131a("sp_global_privacy", "a", 0);
        C3144d.m18131a("sp_global_app_id", "a", 0);
        C3144d.m18131a("sp_global_icon_id", "a", 0);
        C3144d.m18131a(C3178m.m18435a(), "a", 0);
        C3144d.m18131a(C3104b.f12658a, "a", 0);
        C3144d.m18131a("tpl_fetch_model", "a", 0);
        C3144d.m18131a("tt_sp", "a", 0);
        C3144d.m18131a("tt_sdk_event_net_ad", "a", 0);
        C3144d.m18131a("tt_sdk_event_net_state", "a", 0);
        C3144d.m18131a("tt_sdk_event_net_trail", "a", 0);
        C3144d.m18131a("tt_sdk_event_db_ad", "a", 0);
        C3144d.m18131a("tt_sdk_event_db_state", "a", 0);
        C3144d.m18131a("tt_sdk_event_db_trail", "a", 0);
    }
}
