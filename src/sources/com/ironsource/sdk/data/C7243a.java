package com.ironsource.sdk.data;

/* renamed from: com.ironsource.sdk.data.a */
/* loaded from: classes3.dex */
public class C7243a extends C7248f {

    /* renamed from: h */
    private static String f18284h = "type";

    /* renamed from: i */
    private static String f18285i = "numOfAdUnits";

    /* renamed from: j */
    private static String f18286j = "firstCampaignCredits";

    /* renamed from: k */
    private static String f18287k = "totalNumberCredits";

    /* renamed from: l */
    private static String f18288l = "productType";

    /* renamed from: b */
    private String f18289b;

    /* renamed from: c */
    private String f18290c;

    /* renamed from: d */
    private String f18291d;

    /* renamed from: e */
    private String f18292e;

    /* renamed from: f */
    private String f18293f;

    /* renamed from: g */
    private boolean f18294g;

    public C7243a(String str) {
        super(str);
        boolean z;
        if (m23536a(f18284h)) {
            m23472k(m23540d(f18284h));
        }
        if (m23536a(f18285i)) {
            m23469h(m23540d(f18285i));
            z = true;
        } else {
            z = false;
        }
        m23461a(z);
        if (m23536a(f18286j)) {
            m23467g(m23540d(f18286j));
        }
        if (m23536a(f18287k)) {
            m23471j(m23540d(f18287k));
        }
        if (m23536a(f18288l)) {
            m23470i(m23540d(f18288l));
        }
    }

    /* renamed from: a */
    private void m23461a(boolean z) {
        this.f18294g = z;
    }

    /* renamed from: b */
    public String m23462b() {
        return this.f18292e;
    }

    /* renamed from: c */
    public String m23463c() {
        return this.f18291d;
    }

    /* renamed from: d */
    public String m23464d() {
        return this.f18290c;
    }

    /* renamed from: e */
    public String m23465e() {
        return this.f18293f;
    }

    /* renamed from: f */
    public String m23466f() {
        return this.f18289b;
    }

    /* renamed from: g */
    public void m23467g(String str) {
        this.f18292e = str;
    }

    /* renamed from: g */
    public boolean m23468g() {
        return this.f18294g;
    }

    /* renamed from: h */
    public void m23469h(String str) {
        this.f18291d = str;
    }

    /* renamed from: i */
    public void m23470i(String str) {
        this.f18290c = str;
    }

    /* renamed from: j */
    public void m23471j(String str) {
        this.f18293f = str;
    }

    /* renamed from: k */
    public void m23472k(String str) {
        this.f18289b = str;
    }
}
