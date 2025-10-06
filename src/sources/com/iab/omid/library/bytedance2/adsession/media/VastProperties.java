package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.utils.C6674d;
import com.iab.omid.library.bytedance2.utils.C6677g;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f14050a;

    /* renamed from: b */
    private final Float f14051b;

    /* renamed from: c */
    private final boolean f14052c;

    /* renamed from: d */
    private final Position f14053d;

    private VastProperties(boolean z, Float f2, boolean z2, Position position) {
        this.f14050a = z;
        this.f14051b = f2;
        this.f14052c = z2;
        this.f14053d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C6677g.m19726a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f2, boolean z, Position position) {
        C6677g.m19726a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f2), z, position);
    }

    /* renamed from: a */
    public JSONObject m19578a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f14050a);
            if (this.f14050a) {
                jSONObject.put("skipOffset", this.f14051b);
            }
            jSONObject.put("autoPlay", this.f14052c);
            jSONObject.put(C7198a.h.f17569L, this.f14053d);
        } catch (JSONException e2) {
            C6674d.m19717a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f14053d;
    }

    public Float getSkipOffset() {
        return this.f14051b;
    }

    public boolean isAutoPlay() {
        return this.f14052c;
    }

    public boolean isSkippable() {
        return this.f14050a;
    }
}
