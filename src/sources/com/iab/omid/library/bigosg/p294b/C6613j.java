package com.iab.omid.library.bigosg.p294b;

import com.iab.omid.library.bigosg.p298e.C6630d;

/* renamed from: com.iab.omid.library.bigosg.b.j */
/* loaded from: classes3.dex */
public final class C6613j {

    /* renamed from: a */
    public final String f13927a;

    /* renamed from: b */
    public final String f13928b;

    private C6613j(String str, String str2) {
        this.f13927a = str;
        this.f13928b = str2;
    }

    /* renamed from: a */
    public static C6613j m19471a(String str, String str2) {
        C6630d.m19522a(str, "Name is null or empty");
        C6630d.m19522a(str2, "Version is null or empty");
        return new C6613j(str, str2);
    }
}
