package com.bytedance.sdk.openadsdk.core.g;

import com.bytedance.sdk.openadsdk.core.g.c.a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: VastIcon.java */
/* loaded from: classes2.dex */
public class b extends c {

    /* renamed from: j, reason: collision with root package name */
    private long f6067j;

    /* renamed from: k, reason: collision with root package name */
    private long f6068k;

    public b(int i2, int i3, long j2, long j3, a.EnumC0142a enumC0142a, a.b bVar, String str, List<com.bytedance.sdk.openadsdk.core.g.b.c> list, List<com.bytedance.sdk.openadsdk.core.g.b.c> list2, String str2) {
        super(i2, i3, enumC0142a, bVar, str, list, list2, str2);
        this.f6067j = j2;
        this.f6068k = j3;
        this.f6111i = "icon_click";
    }

    @Override // com.bytedance.sdk.openadsdk.core.g.c
    public JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        if (a2 != null) {
            a2.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f6067j);
            a2.put(IronSourceConstants.EVENTS_DURATION, this.f6068k);
        }
        return a2;
    }

    public static b a(JSONObject jSONObject) {
        c b2 = c.b(jSONObject);
        if (b2 == null) {
            return null;
        }
        return new b(b2.f6103a, b2.f6104b, jSONObject.optLong(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, -1L), jSONObject.optLong(IronSourceConstants.EVENTS_DURATION, -1L), b2.f6105c, b2.f6106d, b2.f6107e, b2.f6108f, b2.f6109g, b2.f6110h);
    }
}
