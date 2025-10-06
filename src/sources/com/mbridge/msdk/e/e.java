package com.mbridge.msdk.e;

import java.io.Serializable;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: Event.java */
/* loaded from: classes3.dex */
public final class e implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f13150a;

    /* renamed from: d, reason: collision with root package name */
    private JSONObject f13153d;

    /* renamed from: i, reason: collision with root package name */
    private h f13158i;

    /* renamed from: b, reason: collision with root package name */
    private int f13151b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f13152c = 0;

    /* renamed from: g, reason: collision with root package name */
    private long f13156g = 0;

    /* renamed from: h, reason: collision with root package name */
    private long f13157h = 604800000;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13159j = false;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13160k = false;

    /* renamed from: f, reason: collision with root package name */
    private long f13155f = System.currentTimeMillis();

    /* renamed from: e, reason: collision with root package name */
    private String f13154e = UUID.randomUUID().toString();

    public e(String str) {
        this.f13150a = str;
    }

    public final String a() {
        return this.f13150a;
    }

    public final int b() {
        return this.f13151b;
    }

    public final void a(int i2) {
        this.f13151b = i2;
    }

    public final int c() {
        return this.f13152c;
    }

    public final void b(int i2) {
        this.f13152c = i2;
    }

    public final JSONObject d() {
        return this.f13153d;
    }

    public final void a(JSONObject jSONObject) {
        this.f13153d = jSONObject;
    }

    public final String e() {
        return this.f13154e;
    }

    final void a(String str) {
        this.f13154e = str;
    }

    public final long f() {
        return this.f13155f;
    }

    public final void a(long j2) {
        this.f13155f = j2;
    }

    public final long g() {
        return this.f13156g;
    }

    public final void b(long j2) {
        this.f13156g = j2;
    }

    final void c(long j2) {
        this.f13157h = j2;
    }

    public final long h() {
        return this.f13157h;
    }

    public final h i() {
        return this.f13158i;
    }

    public final void a(h hVar) {
        this.f13158i = hVar;
    }

    public final boolean j() {
        return this.f13159j;
    }

    public final void a(boolean z) {
        this.f13160k = z;
    }

    public final boolean k() {
        return this.f13160k;
    }
}
