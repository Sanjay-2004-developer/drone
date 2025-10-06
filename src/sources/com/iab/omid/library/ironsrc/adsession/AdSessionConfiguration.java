package com.iab.omid.library.ironsrc.adsession;

import com.iab.omid.library.ironsrc.utils.C6719c;
import com.iab.omid.library.ironsrc.utils.C6723g;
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
        C6723g.m19961a(creativeType, "CreativeType is null");
        C6723g.m19961a(impressionType, "ImpressionType is null");
        C6723g.m19961a(owner, "Impression owner is null");
        C6723g.m19959a(owner, creativeType, impressionType);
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
        C6719c.m19938a(jSONObject, "impressionOwner", this.impressionOwner);
        C6719c.m19938a(jSONObject, "mediaEventsOwner", this.mediaEventsOwner);
        C6719c.m19938a(jSONObject, "creativeType", this.creativeType);
        C6719c.m19938a(jSONObject, "impressionType", this.impressionType);
        C6719c.m19938a(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.isolateVerificationScripts));
        return jSONObject;
    }
}
