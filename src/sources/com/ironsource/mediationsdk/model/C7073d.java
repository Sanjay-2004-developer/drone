package com.ironsource.mediationsdk.model;

import android.text.TextUtils;
import java.util.HashSet;

/* renamed from: com.ironsource.mediationsdk.model.d */
/* loaded from: classes3.dex */
public class C7073d {

    /* renamed from: c */
    private String f16175c;

    /* renamed from: d */
    private String f16176d;

    /* renamed from: f */
    private int f16178f;

    /* renamed from: b */
    private HashSet<String> f16174b = new HashSet<>();

    /* renamed from: a */
    private boolean f16173a = false;

    /* renamed from: e */
    private boolean f16177e = false;

    /* renamed from: g */
    private boolean f16179g = true;

    /* renamed from: a */
    public int m21906a() {
        return this.f16178f;
    }

    /* renamed from: a */
    public void m21907a(int i2) {
        this.f16178f = i2;
    }

    /* renamed from: a */
    public void m21908a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16174b.add(str);
    }

    /* renamed from: a */
    public void m21909a(boolean z) {
        this.f16173a = z;
    }

    /* renamed from: b */
    public HashSet<String> m21910b() {
        return this.f16174b;
    }

    /* renamed from: b */
    public void m21911b(String str) {
        this.f16176d = str;
    }

    /* renamed from: b */
    public void m21912b(boolean z) {
        this.f16179g = z;
    }

    /* renamed from: c */
    public String m21913c() {
        return this.f16176d;
    }

    /* renamed from: c */
    public void m21914c(String str) {
        this.f16175c = str;
    }

    /* renamed from: c */
    public void m21915c(boolean z) {
        this.f16177e = z;
    }

    /* renamed from: d */
    public String m21916d() {
        return this.f16175c;
    }

    /* renamed from: e */
    public boolean m21917e() {
        return this.f16177e;
    }

    /* renamed from: f */
    public boolean m21918f() {
        return this.f16173a;
    }

    /* renamed from: g */
    public boolean m21919g() {
        return this.f16179g;
    }
}
