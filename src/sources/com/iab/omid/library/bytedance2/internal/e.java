package com.iab.omid.library.bytedance2.internal;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final com.iab.omid.library.bytedance2.weakreference.a f8388a;

    /* renamed from: b, reason: collision with root package name */
    private final String f8389b;

    /* renamed from: c, reason: collision with root package name */
    private final FriendlyObstructionPurpose f8390c;

    /* renamed from: d, reason: collision with root package name */
    private final String f8391d;

    public e(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        this.f8388a = new com.iab.omid.library.bytedance2.weakreference.a(view);
        this.f8389b = view.getClass().getCanonicalName();
        this.f8390c = friendlyObstructionPurpose;
        this.f8391d = str;
    }

    public String a() {
        return this.f8391d;
    }

    public FriendlyObstructionPurpose b() {
        return this.f8390c;
    }

    public com.iab.omid.library.bytedance2.weakreference.a c() {
        return this.f8388a;
    }

    public String d() {
        return this.f8389b;
    }
}
