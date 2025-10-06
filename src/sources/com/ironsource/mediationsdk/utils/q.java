package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class q {

    /* renamed from: b, reason: collision with root package name */
    private NetworkSettings f10697b;

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<String> f10696a = new ArrayList<>();

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f10698c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f10699d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f10700e = true;

    q() {
    }

    public static q a() {
        return new q();
    }

    public void a(NetworkSettings networkSettings) {
        this.f10697b = networkSettings;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f10696a.add(str);
    }

    public void a(JSONObject jSONObject) {
        this.f10698c = jSONObject;
    }

    public void a(boolean z) {
        this.f10700e = z;
    }

    public JSONObject b() {
        return this.f10698c;
    }

    public void b(boolean z) {
        this.f10699d = z;
    }

    public NetworkSettings c() {
        return this.f10697b;
    }

    public ArrayList<String> d() {
        return this.f10696a;
    }

    public boolean e() {
        return this.f10700e;
    }

    public boolean f() {
        return this.f10699d;
    }
}
