package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: com.ironsource.mediationsdk.utils.q */
/* loaded from: classes3.dex */
public class C7155q {

    /* renamed from: b */
    private NetworkSettings f17013b;

    /* renamed from: a */
    private ArrayList<String> f17012a = new ArrayList<>();

    /* renamed from: c */
    private JSONObject f17014c = null;

    /* renamed from: d */
    private boolean f17015d = false;

    /* renamed from: e */
    private boolean f17016e = true;

    C7155q() {
    }

    /* renamed from: a */
    public static C7155q m22721a() {
        return new C7155q();
    }

    /* renamed from: a */
    public void m22722a(NetworkSettings networkSettings) {
        this.f17013b = networkSettings;
    }

    /* renamed from: a */
    public void m22723a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f17012a.add(str);
    }

    /* renamed from: a */
    public void m22724a(JSONObject jSONObject) {
        this.f17014c = jSONObject;
    }

    /* renamed from: a */
    public void m22725a(boolean z) {
        this.f17016e = z;
    }

    /* renamed from: b */
    public JSONObject m22726b() {
        return this.f17014c;
    }

    /* renamed from: b */
    public void m22727b(boolean z) {
        this.f17015d = z;
    }

    /* renamed from: c */
    public NetworkSettings m22728c() {
        return this.f17013b;
    }

    /* renamed from: d */
    public ArrayList<String> m22729d() {
        return this.f17012a;
    }

    /* renamed from: e */
    public boolean m22730e() {
        return this.f17016e;
    }

    /* renamed from: f */
    public boolean m22731f() {
        return this.f17015d;
    }
}
