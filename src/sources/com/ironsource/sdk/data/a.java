package com.ironsource.sdk.data;

/* loaded from: classes3.dex */
public class a extends f {

    /* renamed from: h, reason: collision with root package name */
    private static String f11708h = "type";

    /* renamed from: i, reason: collision with root package name */
    private static String f11709i = "numOfAdUnits";

    /* renamed from: j, reason: collision with root package name */
    private static String f11710j = "firstCampaignCredits";

    /* renamed from: k, reason: collision with root package name */
    private static String f11711k = "totalNumberCredits";

    /* renamed from: l, reason: collision with root package name */
    private static String f11712l = "productType";

    /* renamed from: b, reason: collision with root package name */
    private String f11713b;

    /* renamed from: c, reason: collision with root package name */
    private String f11714c;

    /* renamed from: d, reason: collision with root package name */
    private String f11715d;

    /* renamed from: e, reason: collision with root package name */
    private String f11716e;

    /* renamed from: f, reason: collision with root package name */
    private String f11717f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f11718g;

    public a(String str) {
        super(str);
        boolean z;
        if (a(f11708h)) {
            k(d(f11708h));
        }
        if (a(f11709i)) {
            h(d(f11709i));
            z = true;
        } else {
            z = false;
        }
        a(z);
        if (a(f11710j)) {
            g(d(f11710j));
        }
        if (a(f11711k)) {
            j(d(f11711k));
        }
        if (a(f11712l)) {
            i(d(f11712l));
        }
    }

    private void a(boolean z) {
        this.f11718g = z;
    }

    public String b() {
        return this.f11716e;
    }

    public String c() {
        return this.f11715d;
    }

    public String d() {
        return this.f11714c;
    }

    public String e() {
        return this.f11717f;
    }

    public String f() {
        return this.f11713b;
    }

    public void g(String str) {
        this.f11716e = str;
    }

    public boolean g() {
        return this.f11718g;
    }

    public void h(String str) {
        this.f11715d = str;
    }

    public void i(String str) {
        this.f11714c = str;
    }

    public void j(String str) {
        this.f11717f = str;
    }

    public void k(String str) {
        this.f11713b = str;
    }
}
