package com.iab.omid.library.mmadbridge.adsession.media;

import com.iab.omid.library.mmadbridge.utils.C6766d;
import com.iab.omid.library.mmadbridge.utils.C6769g;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f14301a;

    /* renamed from: b */
    private final Float f14302b;

    /* renamed from: c */
    private final boolean f14303c;

    /* renamed from: d */
    private final Position f14304d;

    private VastProperties(boolean z, Float f2, boolean z2, Position position) {
        this.f14301a = z;
        this.f14302b = f2;
        this.f14303c = z2;
        this.f14304d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C6769g.m20196a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f2, boolean z, Position position) {
        C6769g.m20196a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f2), z, position);
    }

    /* renamed from: a */
    public JSONObject m20048a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f14301a);
            if (this.f14301a) {
                jSONObject.put("skipOffset", this.f14302b);
            }
            jSONObject.put("autoPlay", this.f14303c);
            jSONObject.put(C7198a.h.f17569L, this.f14304d);
        } catch (JSONException e2) {
            C6766d.m20187a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f14304d;
    }

    public Float getSkipOffset() {
        return this.f14302b;
    }

    public boolean isAutoPlay() {
        return this.f14303c;
    }

    public boolean isSkippable() {
        return this.f14301a;
    }
}
