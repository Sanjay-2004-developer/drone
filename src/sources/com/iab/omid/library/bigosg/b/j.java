package com.iab.omid.library.bigosg.b;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f8235a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8236b;

    private j(String str, String str2) {
        this.f8235a = str;
        this.f8236b = str2;
    }

    public static j a(String str, String str2) {
        com.iab.omid.library.bigosg.e.d.a(str, "Name is null or empty");
        com.iab.omid.library.bigosg.e.d.a(str2, "Version is null or empty");
        return new j(str, str2);
    }
}
