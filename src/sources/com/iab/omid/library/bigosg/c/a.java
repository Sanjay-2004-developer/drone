package com.iab.omid.library.bigosg.c;

import com.iab.omid.library.bigosg.b.l;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    private static a f8258c = new a();

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList<l> f8259a = new ArrayList<>();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<l> f8260b = new ArrayList<>();

    private a() {
    }

    public static a a() {
        return f8258c;
    }

    public final void a(l lVar) {
        boolean b2 = b();
        this.f8260b.add(lVar);
        if (b2) {
            return;
        }
        f.a().b();
    }

    public final boolean b() {
        return this.f8260b.size() > 0;
    }
}
