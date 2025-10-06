package com.iab.omid.library.bigosg.b.a;

import com.mbridge.msdk.foundation.entity.CampaignEx;

/* loaded from: classes3.dex */
public enum a {
    CLICK(CampaignEx.JSON_NATIVE_VIDEO_CLICK),
    INVITATION_ACCEPTED("invitationAccept");


    /* renamed from: c, reason: collision with root package name */
    String f8178c;

    a(String str) {
        this.f8178c = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8178c;
    }
}
