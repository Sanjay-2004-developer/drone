package com.iab.omid.library.amazon.adsession.media;

import com.iab.omid.library.amazon.utils.C6528d;
import com.iab.omid.library.amazon.utils.C6531g;
import com.ironsource.sdk.constants.C7198a;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class VastProperties {

    /* renamed from: a */
    private final boolean f13617a;

    /* renamed from: b */
    private final Float f13618b;

    /* renamed from: c */
    private final boolean f13619c;

    /* renamed from: d */
    private final Position f13620d;

    private VastProperties(boolean z, Float f2, boolean z2, Position position) {
        this.f13617a = z;
        this.f13618b = f2;
        this.f13619c = z2;
        this.f13620d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z, Position position) {
        C6531g.m19143a(position, "Position is null");
        return new VastProperties(false, null, z, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f2, boolean z, Position position) {
        C6531g.m19143a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f2), z, position);
    }

    /* renamed from: a */
    public JSONObject m18995a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f13617a);
            if (this.f13617a) {
                jSONObject.put("skipOffset", this.f13618b);
            }
            jSONObject.put("autoPlay", this.f13619c);
            jSONObject.put(C7198a.h.f17569L, this.f13620d);
        } catch (JSONException e2) {
            C6528d.m19134a("VastProperties: JSON error", e2);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f13620d;
    }

    public Float getSkipOffset() {
        return this.f13618b;
    }

    public boolean isAutoPlay() {
        return this.f13619c;
    }

    public boolean isSkippable() {
        return this.f13617a;
    }
}
