package com.iab.omid.library.ironsrc.adsession.media;

import com.iab.omid.library.ironsrc.utils.C6720d;
import com.iab.omid.library.ironsrc.utils.C6723g;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f14176a;

    /* renamed from: b */
    private final Float f14177b;

    /* renamed from: c */
    private final boolean f14178c;

    /* renamed from: d */
    private final Position f14179d;

    private VastProperties(boolean z, Float f2, boolean z2, Position position) {
        this.f14176a = z;
        this.f14177b = f2;
        this.f14178c = z2;
        this.f14179d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C6723g.m19961a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f2, boolean z, Position position) {
        C6723g.m19961a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f2), z, position);
    }

    /* renamed from: a */
    public JSONObject m19813a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f14176a);
            if (this.f14176a) {
                jSONObject.put("skipOffset", this.f14177b);
            }
            jSONObject.put("autoPlay", this.f14178c);
            jSONObject.put(C7198a.h.f17569L, this.f14179d);
        } catch (JSONException e2) {
            C6720d.m19952a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f14179d;
    }

    public Float getSkipOffset() {
        return this.f14177b;
    }

    public boolean isAutoPlay() {
        return this.f14178c;
    }

    public boolean isSkippable() {
        return this.f14176a;
    }
}
