package com.iab.omid.library.vungle.adsession.media;

import com.iab.omid.library.vungle.utils.C6812d;
import com.iab.omid.library.vungle.utils.C6815g;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f14426a;

    /* renamed from: b */
    private final Float f14427b;

    /* renamed from: c */
    private final boolean f14428c;

    /* renamed from: d */
    private final Position f14429d;

    private VastProperties(boolean z, Float f2, boolean z2, Position position) {
        this.f14426a = z;
        this.f14427b = f2;
        this.f14428c = z2;
        this.f14429d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C6815g.m20431a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f2, boolean z, Position position) {
        C6815g.m20431a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f2), z, position);
    }

    /* renamed from: a */
    public JSONObject m20283a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f14426a);
            if (this.f14426a) {
                jSONObject.put("skipOffset", this.f14427b);
            }
            jSONObject.put("autoPlay", this.f14428c);
            jSONObject.put(C7198a.h.f17569L, this.f14429d);
        } catch (JSONException e2) {
            C6812d.m20422a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f14429d;
    }

    public Float getSkipOffset() {
        return this.f14427b;
    }

    public boolean isAutoPlay() {
        return this.f14428c;
    }

    public boolean isSkippable() {
        return this.f14426a;
    }
}
