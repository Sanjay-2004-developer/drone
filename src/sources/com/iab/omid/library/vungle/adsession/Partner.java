package com.iab.omid.library.vungle.adsession;

import com.iab.omid.library.vungle.utils.C6815g;

/* loaded from: classes3.dex */
public class Partner {
    private final String name;
    private final String version;

    private Partner(String str, String str2) {
        this.name = str;
        this.version = str2;
    }

    public static Partner createPartner(String str, String str2) {
        C6815g.m20433a(str, "Name is null or empty");
        C6815g.m20433a(str2, "Version is null or empty");
        return new Partner(str, str2);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}
