package com.mbridge.msdk.video.module.p418c;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ironsource.environment.globaldata.C6894a;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.net.p352h.C7661b;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p312c.C7354f;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: VideoViewRequest.java */
/* renamed from: com.mbridge.msdk.video.module.c.a */
/* loaded from: classes4.dex */
public final class C8393a extends C7661b {
    public C8393a(Context context) {
        super(context);
    }

    @Override // com.mbridge.msdk.foundation.same.net.p352h.C7661b
    public final void addExtraParams(String str, C7663d c7663d) {
        super.addExtraParams(str, c7663d);
        c7663d.m25843a("platform", "1");
        c7663d.m25843a("os_version", Build.VERSION.RELEASE);
        c7663d.m25843a("package_name", C7748w.m26451o(this.mContext));
        c7663d.m25843a("app_version_name", C7748w.m26441j(this.mContext));
        c7663d.m25843a("app_version_code", C7748w.m26438i(this.mContext) + "");
        c7663d.m25843a("orientation", C7748w.m26437h(this.mContext) + "");
        c7663d.m25843a("model", C7748w.m26439i());
        c7663d.m25843a("brand", C7748w.m26443k());
        c7663d.m25843a("mnc", C7748w.m26431e(this.mContext));
        c7663d.m25843a("mcc", C7748w.m26427d(this.mContext));
        c7663d.m25843a(C6894a.f14692v0, "");
        c7663d.m25843a("gaid2", C7748w.m26356c());
        int m26456r = C7748w.m26456r(this.mContext);
        c7663d.m25843a("network_type", m26456r + "");
        c7663d.m25843a("network_str", C7748w.m26421a(this.mContext, m26456r) + "");
        c7663d.m25843a(IjkMediaMeta.IJKM_KEY_LANGUAGE, C7748w.m26435g(this.mContext));
        c7663d.m25843a("timezone", C7748w.m26447m());
        c7663d.m25843a("useragent", C7748w.m26445l());
        c7663d.m25843a("sdk_version", MBConfiguration.SDK_VERSION);
        c7663d.m25843a("screen_size", C7748w.m26444l(this.mContext) + "x" + C7748w.m26446m(this.mContext));
        if (C7354f.m24384a().m24393b(C7535b.m25216d().m25239h()) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (TextUtils.isEmpty(jSONObject.toString())) {
                    return;
                }
                String m26414a = C7746u.m26414a(jSONObject.toString());
                if (TextUtils.isEmpty(m26414a)) {
                    return;
                }
                c7663d.m25843a("dvi", m26414a);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
