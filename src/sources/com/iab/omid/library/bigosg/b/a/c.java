package com.iab.omid.library.bigosg.b.a;

import com.vungle.ads.internal.model.AdPayload;

/* loaded from: classes3.dex */
public enum c {
    PREROLL("preroll"),
    MIDROLL("midroll"),
    POSTROLL(AdPayload.KEY_POSTROLL),
    STANDALONE("standalone");


    /* renamed from: e, reason: collision with root package name */
    private final String f8185e;

    c(String str) {
        this.f8185e = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8185e;
    }
}
