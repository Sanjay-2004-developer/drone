package com.bytedance.sdk.openadsdk.core.p246g;

import com.bytedance.sdk.openadsdk.core.p246g.p249b.C2909c;
import com.bytedance.sdk.openadsdk.core.p246g.p250c.C2911a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: VastIcon.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.g.b */
/* loaded from: classes2.dex */
public class C2906b extends C2910c {

    /* renamed from: j */
    private long f11021j;

    /* renamed from: k */
    private long f11022k;

    public C2906b(int i2, int i3, long j2, long j3, C2911a.a aVar, C2911a.b bVar, String str, List<C2909c> list, List<C2909c> list2, String str2) {
        super(i2, i3, aVar, bVar, str, list, list2, str2);
        this.f11021j = j2;
        this.f11022k = j3;
        this.f11065i = "icon_click";
    }

    @Override // com.bytedance.sdk.openadsdk.core.p246g.C2910c
    /* renamed from: a */
    public JSONObject mo15740a() throws JSONException {
        JSONObject mo15740a = super.mo15740a();
        if (mo15740a != null) {
            mo15740a.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, this.f11021j);
            mo15740a.put(IronSourceConstants.EVENTS_DURATION, this.f11022k);
        }
        return mo15740a;
    }

    /* renamed from: a */
    public static C2906b m15739a(JSONObject jSONObject) {
        C2910c m15773b = C2910c.m15773b(jSONObject);
        if (m15773b == null) {
            return null;
        }
        return new C2906b(m15773b.f11057a, m15773b.f11058b, jSONObject.optLong(IjkMediaPlayer.OnNativeInvokeListener.ARG_OFFSET, -1L), jSONObject.optLong(IronSourceConstants.EVENTS_DURATION, -1L), m15773b.f11059c, m15773b.f11060d, m15773b.f11061e, m15773b.f11062f, m15773b.f11063g, m15773b.f11064h);
    }
}
