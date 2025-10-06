package com.iab.omid.library.adcolony.adsession.media;

import com.iab.omid.library.adcolony.p290d.C6480c;
import com.iab.omid.library.adcolony.p290d.C6482e;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f13505a;

    /* renamed from: b */
    private final Float f13506b;

    /* renamed from: c */
    private final boolean f13507c;

    /* renamed from: d */
    private final Position f13508d;

    private VastProperties(boolean z, Float f2, boolean z2, Position position) {
        this.f13505a = z;
        this.f13506b = f2;
        this.f13507c = z2;
        this.f13508d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C6482e.m18883a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f2, boolean z, Position position) {
        C6482e.m18883a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f2), z, position);
    }

    /* renamed from: a */
    public JSONObject m18789a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f13505a);
            if (this.f13505a) {
                jSONObject.put("skipOffset", this.f13506b);
            }
            jSONObject.put("autoPlay", this.f13507c);
            jSONObject.put(C7198a.h.f17569L, this.f13508d);
        } catch (JSONException e2) {
            C6480c.m18878a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f13508d;
    }

    public Float getSkipOffset() {
        return this.f13506b;
    }

    public boolean isAutoPlay() {
        return this.f13507c;
    }

    public boolean isSkippable() {
        return this.f13505a;
    }
}
