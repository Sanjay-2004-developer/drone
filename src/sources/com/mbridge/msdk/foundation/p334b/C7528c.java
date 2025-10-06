package com.mbridge.msdk.foundation.p334b;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: CandidateResult.java */
/* renamed from: com.mbridge.msdk.foundation.b.c */
/* loaded from: classes3.dex */
public final class C7528c {

    /* renamed from: a */
    public static int f20108a = 0;

    /* renamed from: b */
    public static int f20109b = 1;

    /* renamed from: c */
    public static int f20110c = 2;

    /* renamed from: d */
    public static int f20111d = 3;

    /* renamed from: e */
    public static int f20112e = 4;

    /* renamed from: f */
    private String f20113f;

    /* renamed from: g */
    private CopyOnWriteArrayList<CampaignEx> f20114g;

    /* renamed from: h */
    private int f20115h = f20108a;

    /* renamed from: i */
    private ArrayList<String> f20116i = new ArrayList<>();

    /* renamed from: j */
    private List<String> f20117j = new ArrayList();

    /* renamed from: k */
    private List<String> f20118k = new ArrayList();

    /* renamed from: l */
    private List<String> f20119l = new ArrayList();

    /* renamed from: a */
    public final String m25113a() {
        ArrayList<String> arrayList = this.f20116i;
        return arrayList == null ? "" : arrayList.toString();
    }

    /* renamed from: b */
    public final String m25117b() {
        List<String> list = this.f20117j;
        return list == null ? "" : list.toString();
    }

    /* renamed from: c */
    public final String m25119c() {
        List<String> list = this.f20118k;
        return list == null ? "" : list.toString();
    }

    /* renamed from: d */
    public final String m25121d() {
        List<String> list = this.f20119l;
        return list == null ? "" : list.toString();
    }

    /* renamed from: a */
    public final void m25115a(String str) {
        try {
            ArrayList<String> arrayList = this.f20116i;
            if (arrayList != null) {
                arrayList.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m25118b(String str) {
        try {
            List<String> list = this.f20117j;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m25120c(String str) {
        try {
            List<String> list = this.f20118k;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public final void m25122d(String str) {
        try {
            List<String> list = this.f20119l;
            if (list != null) {
                list.add(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: e */
    public final int m25123e() {
        return this.f20115h;
    }

    /* renamed from: a */
    public final void m25114a(int i2) {
        this.f20115h = i2;
    }

    /* renamed from: f */
    public final String m25125f() {
        return this.f20113f;
    }

    /* renamed from: e */
    public final void m25124e(String str) {
        this.f20113f = str;
    }

    /* renamed from: g */
    public final CopyOnWriteArrayList<CampaignEx> m25126g() {
        return this.f20114g;
    }

    /* renamed from: a */
    public final void m25116a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        this.f20114g = copyOnWriteArrayList;
    }
}
