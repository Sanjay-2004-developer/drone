package com.iab.omid.library.amazon.adsession;

import com.iab.omid.library.amazon.utils.C6531g;

/* loaded from: classes3.dex */
public class Partner {
    private final String name;
    private final String version;

    private Partner(String str, String str2) {
        this.name = str;
        this.version = str2;
    }

    public static Partner createPartner(String str, String str2) {
        C6531g.m19145a(str, "Name is null or empty");
        C6531g.m19145a(str2, "Version is null or empty");
        return new Partner(str, str2);
    }

    public String getName() {
        return this.name;
    }

    public String getVersion() {
        return this.version;
    }
}
