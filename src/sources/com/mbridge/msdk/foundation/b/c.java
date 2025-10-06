package com.mbridge.msdk.foundation.b;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CandidateResult.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static int f13299a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f13300b = 1;

    /* renamed from: c, reason: collision with root package name */
    public static int f13301c = 2;

    /* renamed from: d, reason: collision with root package name */
    public static int f13302d = 3;

    /* renamed from: e, reason: collision with root package name */
    public static int f13303e = 4;

    /* renamed from: f, reason: collision with root package name */
    private String f13304f;

    /* renamed from: g, reason: collision with root package name */
    private CopyOnWriteArrayList<CampaignEx> f13305g;

    /* renamed from: h, reason: collision with root package name */
    private int f13306h = f13299a;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList<String> f13307i = new ArrayList<>();

    /* renamed from: j, reason: collision with root package name */
    private List<String> f13308j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private List<String> f13309k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    private List<String> f13310l = new ArrayList();

    public final String a() {
        ArrayList<String> arrayList = this.f13307i;
        return arrayList == null ? "" : arrayList.toString();
    }

    public final String b() {
        List<String> list = this.f13308j;
        return list == null ? "" : list.toString();
    }

    public final String c() {
        List<String> list = this.f13309k;
        return list == null ? "" : list.toString();
    }

    public final String d() {
        List<String> list = this.f13310l;
        return list == null ? "" : list.toString();
    }

    public final void a(String str) {
        try {
            ArrayList<String> arrayList = this.f13307i;
            if (arrayList != null) {
                arrayList.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(String str) {
        try {
            List<String> list = this.f13308j;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void c(String str) {
        try {
            List<String> list = this.f13309k;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void d(String str) {
        try {
            List<String> list = this.f13310l;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final int e() {
        return this.f13306h;
    }

    public final void a(int i2) {
        this.f13306h = i2;
    }

    public final String f() {
        return this.f13304f;
    }

    public final void e(String str) {
        this.f13304f = str;
    }

    public final CopyOnWriteArrayList<CampaignEx> g() {
        return this.f13305g;
    }

    public final void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f13305g = copyOnWriteArrayList;
    }
}
