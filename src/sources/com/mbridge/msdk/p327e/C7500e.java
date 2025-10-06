package com.mbridge.msdk.p327e;

import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: Event.java */
/* renamed from: com.mbridge.msdk.e.e */
/* loaded from: classes3.dex */
public final class C7500e implements Serializable {

    /* renamed from: a */
    private String f19959a;

    /* renamed from: d */
    private JSONObject f19962d;

    /* renamed from: i */
    private InterfaceC7503h f19967i;

    /* renamed from: b */
    private int f19960b = 0;

    /* renamed from: c */
    private int f19961c = 0;

    /* renamed from: g */
    private long f19965g = 0;

    /* renamed from: h */
    private long f19966h = 604800000;

    /* renamed from: j */
    private boolean f19968j = false;

    /* renamed from: k */
    private boolean f19969k = false;

    /* renamed from: f */
    private long f19964f = System.currentTimeMillis();

    /* renamed from: e */
    private String f19963e = UUID.randomUUID().toString();

    public C7500e(String str) {
        this.f19959a = str;
    }

    /* renamed from: a */
    public final String m24906a() {
        return this.f19959a;
    }

    /* renamed from: b */
    public final int m24913b() {
        return this.f19960b;
    }

    /* renamed from: a */
    public final void m24907a(int i2) {
        this.f19960b = i2;
    }

    /* renamed from: c */
    public final int m24916c() {
        return this.f19961c;
    }

    /* renamed from: b */
    public final void m24914b(int i2) {
        this.f19961c = i2;
    }

    /* renamed from: d */
    public final JSONObject m24918d() {
        return this.f19962d;
    }

    /* renamed from: a */
    public final void m24911a(JSONObject jSONObject) {
        this.f19962d = jSONObject;
    }

    /* renamed from: e */
    public final String m24919e() {
        return this.f19963e;
    }

    /* renamed from: a */
    final void m24910a(String str) {
        this.f19963e = str;
    }

    /* renamed from: f */
    public final long m24920f() {
        return this.f19964f;
    }

    /* renamed from: a */
    public final void m24908a(long j2) {
        this.f19964f = j2;
    }

    /* renamed from: g */
    public final long m24921g() {
        return this.f19965g;
    }

    /* renamed from: b */
    public final void m24915b(long j2) {
        this.f19965g = j2;
    }

    /* renamed from: c */
    final void m24917c(long j2) {
        this.f19966h = j2;
    }

    /* renamed from: h */
    public final long m24922h() {
        return this.f19966h;
    }

    /* renamed from: i */
    public final InterfaceC7503h m24923i() {
        return this.f19967i;
    }

    /* renamed from: a */
    public final void m24909a(InterfaceC7503h interfaceC7503h) {
        this.f19967i = interfaceC7503h;
    }

    /* renamed from: j */
    public final boolean m24924j() {
        return this.f19968j;
    }

    /* renamed from: a */
    public final void m24912a(boolean z) {
        this.f19969k = z;
    }

    /* renamed from: k */
    public final boolean m24925k() {
        return this.f19969k;
    }
}
