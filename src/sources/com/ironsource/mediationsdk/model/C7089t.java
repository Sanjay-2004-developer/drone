package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import java.util.ArrayList;

/* renamed from: com.ironsource.mediationsdk.model.t */
/* loaded from: classes3.dex */
public class C7089t {

    /* renamed from: a */
    private final ArrayList<String> f16289a = new ArrayList<>();

    /* renamed from: b */
    private final ArrayList<String> f16290b = new ArrayList<>();

    /* renamed from: c */
    private final ArrayList<String> f16291c = new ArrayList<>();

    /* renamed from: d */
    private final ArrayList<String> f16292d = new ArrayList<>();

    /* renamed from: a */
    public ArrayList<String> m22069a() {
        return this.f16291c;
    }

    /* renamed from: a */
    public void m22070a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16291c.add(str);
    }

    /* renamed from: b */
    public ArrayList<String> m22071b() {
        return this.f16290b;
    }

    /* renamed from: b */
    public void m22072b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16290b.add(str);
    }

    /* renamed from: c */
    public ArrayList<String> m22073c() {
        return this.f16292d;
    }

    /* renamed from: c */
    public void m22074c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16292d.add(str);
    }

    /* renamed from: d */
    public ArrayList<String> m22075d() {
        return this.f16289a;
    }

    /* renamed from: d */
    public void m22076d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16289a.add(str);
    }
}
