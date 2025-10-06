package com.iab.omid.library.applovin.adsession;

import com.iab.omid.library.applovin.utils.C6573c;
import com.iab.omid.library.applovin.utils.C6577g;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AdSessionConfiguration {
    private final CreativeType creativeType;
    private final Owner impressionOwner;
    private final ImpressionType impressionType;
    private final boolean isolateVerificationScripts;
    private final Owner mediaEventsOwner;

    private AdSessionConfiguration(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z) {
        this.creativeType = creativeType;
        this.impressionType = impressionType;
        this.impressionOwner = owner;
        if (owner2 == null) {
            this.mediaEventsOwner = Owner.NONE;
        } else {
            this.mediaEventsOwner = owner2;
        }
        this.isolateVerificationScripts = z;
    }

    public static AdSessionConfiguration createAdSessionConfiguration(CreativeType creativeType, ImpressionType impressionType, Owner owner, Owner owner2, boolean z) {
        C6577g.m19377a(creativeType, "CreativeType is null");
        C6577g.m19377a(impressionType, "ImpressionType is null");
        C6577g.m19377a(owner, "Impression owner is null");
        C6577g.m19375a(owner, creativeType, impressionType);
        return new AdSessionConfiguration(creativeType, impressionType, owner, owner2, z);
    }

    public boolean isNativeImpressionOwner() {
        return Owner.NATIVE == this.impressionOwner;
    }

    public boolean isNativeMediaEventsOwner() {
        return Owner.NATIVE == this.mediaEventsOwner;
    }

    public JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        C6573c.m19354a(jSONObject, "impressionOwner", this.impressionOwner);
        C6573c.m19354a(jSONObject, "mediaEventsOwner", this.mediaEventsOwner);
        C6573c.m19354a(jSONObject, "creativeType", this.creativeType);
        C6573c.m19354a(jSONObject, "impressionType", this.impressionType);
        C6573c.m19354a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return jSONObject;
    }
}
