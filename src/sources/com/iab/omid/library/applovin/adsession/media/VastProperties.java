package com.iab.omid.library.applovin.adsession.media;

import com.iab.omid.library.applovin.utils.C6574d;
import com.iab.omid.library.applovin.utils.C6577g;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f13743a;

    /* renamed from: b */
    private final Float f13744b;

    /* renamed from: c */
    private final boolean f13745c;

    /* renamed from: d */
    private final Position f13746d;

    private VastProperties(boolean z, Float f2, boolean z2, Position position) {
        this.f13743a = z;
        this.f13744b = f2;
        this.f13745c = z2;
        this.f13746d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C6577g.m19377a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f2, boolean z, Position position) {
        C6577g.m19377a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f2), z, position);
    }

    /* renamed from: a */
    public JSONObject m19230a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f13743a);
            if (this.f13743a) {
                jSONObject.put("skipOffset", this.f13744b);
            }
            jSONObject.put("autoPlay", this.f13745c);
            jSONObject.put(C7198a.h.f17569L, this.f13746d);
        } catch (JSONException e2) {
            C6574d.m19368a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f13746d;
    }

    public Float getSkipOffset() {
        return this.f13744b;
    }

    public boolean isAutoPlay() {
        return this.f13745c;
    }

    public boolean isSkippable() {
        return this.f13743a;
    }
}
