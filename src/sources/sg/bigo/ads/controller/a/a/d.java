package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import sg.bigo.ads.common.i;

/* loaded from: classes4.dex */
public final class d implements sg.bigo.ads.common.d, sg.bigo.ads.common.g {

    /* renamed from: a, reason: collision with root package name */
    public int f18807a = 3;

    /* renamed from: b, reason: collision with root package name */
    public int f18808b = 2;

    /* renamed from: c, reason: collision with root package name */
    public int f18809c = 12;

    /* renamed from: d, reason: collision with root package name */
    public int f18810d = 3;

    /* renamed from: e, reason: collision with root package name */
    public int f18811e = 3;

    /* renamed from: f, reason: collision with root package name */
    public int f18812f = 10;

    /* renamed from: g, reason: collision with root package name */
    public int f18813g = 5;

    @Override // sg.bigo.ads.common.g
    public final int a() {
        return this.f18807a;
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        synchronized (this) {
            parcel.writeInt(this.f18807a);
            parcel.writeInt(this.f18808b);
            parcel.writeInt(this.f18809c);
            parcel.writeInt(this.f18810d);
            parcel.writeInt(this.f18811e);
            parcel.writeInt(this.f18812f);
            parcel.writeInt(this.f18813g);
        }
    }

    @Override // sg.bigo.ads.common.g
    public final int b() {
        return this.f18808b;
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18807a = i.a(parcel, 3);
        this.f18808b = i.a(parcel, 2);
        this.f18809c = i.a(parcel, 12);
        this.f18810d = i.a(parcel, 3);
        this.f18811e = i.a(parcel, 3);
        this.f18812f = i.a(parcel, 10);
        this.f18813g = i.a(parcel, 5);
    }

    @Override // sg.bigo.ads.common.g
    public final int c() {
        return this.f18809c;
    }

    @Override // sg.bigo.ads.common.g
    public final int d() {
        return this.f18810d;
    }

    @Override // sg.bigo.ads.common.g
    public final int e() {
        return this.f18811e;
    }

    @Override // sg.bigo.ads.common.g
    public final int f() {
        return this.f18812f;
    }

    @Override // sg.bigo.ads.common.g
    public final int g() {
        return this.f18813g;
    }

    public final String toString() {
        return super.toString();
    }
}
