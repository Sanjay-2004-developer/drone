package com.iab.omid.library.mmadbridge.internal;

import android.view.View;
import com.iab.omid.library.mmadbridge.adsession.FriendlyObstructionPurpose;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.mmadbridge.weakreference.a f8639a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8640b;

    /* renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f8641c;

    /* renamed from: d, reason: collision with root package name */
    private final String f8642d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f8639a = new com.iab.omid.library.mmadbridge.weakreference.a(view);
        this.f8640b = view.getClass().getCanonicalName();
        this.f8641c = friendlyObstructionPurpose;
        this.f8642d = str;
    }

    public String a() {
        return this.f8642d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f8641c;
    }

    public com.iab.omid.library.mmadbridge.weakreference.a c() {
        return this.f8639a;
    }

    public String d() {
        return this.f8640b;
    }
}
