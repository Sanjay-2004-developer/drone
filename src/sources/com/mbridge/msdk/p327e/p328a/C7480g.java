package com.mbridge.msdk.p327e.p328a;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;

/* compiled from: Header.java */
/* renamed from: com.mbridge.msdk.e.a.g */
/* loaded from: classes3.dex */
public final class C7480g {

    /* renamed from: a */
    private final String f19889a;

    /* renamed from: b */
    private final String f19890b;

    public C7480g(String str, String str2) {
        this.f19889a = str;
        this.f19890b = str2;
    }

    /* renamed from: a */
    public final String m24832a() {
        return this.f19889a;
    }

    /* renamed from: b */
    public final String m24833b() {
        return this.f19890b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7480g c7480g = (C7480g) obj;
        return TextUtils.equals(this.f19889a, c7480g.f19889a) && TextUtils.equals(this.f19890b, c7480g.f19890b);
    }

    public final int hashCode() {
        return (this.f19889a.hashCode() * 31) + this.f19890b.hashCode();
    }

    public final String toString() {
        return "Header[name=" + this.f19889a + ",value=" + this.f19890b + C7198a.i.f17669e;
    }
}
