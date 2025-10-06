package sg.bigo.ads.controller.p481a.p482a;

import android.os.Parcel;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.InterfaceC9038d;
import sg.bigo.ads.common.InterfaceC9061g;

/* renamed from: sg.bigo.ads.controller.a.a.d */
/* loaded from: classes4.dex */
public final class C9143d implements InterfaceC9038d, InterfaceC9061g {

    /* renamed from: a */
    public int f26579a = 3;

    /* renamed from: b */
    public int f26580b = 2;

    /* renamed from: c */
    public int f26581c = 12;

    /* renamed from: d */
    public int f26582d = 3;

    /* renamed from: e */
    public int f26583e = 3;

    /* renamed from: f */
    public int f26584f = 10;

    /* renamed from: g */
    public int f26585g = 5;

    @Override // sg.bigo.ads.common.InterfaceC9061g
    /* renamed from: a */
    public final int mo30456a() {
        return this.f26579a;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        synchronized (this) {
            parcel.writeInt(this.f26579a);
            parcel.writeInt(this.f26580b);
            parcel.writeInt(this.f26581c);
            parcel.writeInt(this.f26582d);
            parcel.writeInt(this.f26583e);
            parcel.writeInt(this.f26584f);
            parcel.writeInt(this.f26585g);
        }
    }

    @Override // sg.bigo.ads.common.InterfaceC9061g
    /* renamed from: b */
    public final int mo30457b() {
        return this.f26580b;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26579a = C9075i.m30498a(parcel, 3);
        this.f26580b = C9075i.m30498a(parcel, 2);
        this.f26581c = C9075i.m30498a(parcel, 12);
        this.f26582d = C9075i.m30498a(parcel, 3);
        this.f26583e = C9075i.m30498a(parcel, 3);
        this.f26584f = C9075i.m30498a(parcel, 10);
        this.f26585g = C9075i.m30498a(parcel, 5);
    }

    @Override // sg.bigo.ads.common.InterfaceC9061g
    /* renamed from: c */
    public final int mo30458c() {
        return this.f26581c;
    }

    @Override // sg.bigo.ads.common.InterfaceC9061g
    /* renamed from: d */
    public final int mo30459d() {
        return this.f26582d;
    }

    @Override // sg.bigo.ads.common.InterfaceC9061g
    /* renamed from: e */
    public final int mo30460e() {
        return this.f26583e;
    }

    @Override // sg.bigo.ads.common.InterfaceC9061g
    /* renamed from: f */
    public final int mo30461f() {
        return this.f26584f;
    }

    @Override // sg.bigo.ads.common.InterfaceC9061g
    /* renamed from: g */
    public final int mo30462g() {
        return this.f26585g;
    }

    public final String toString() {
        return super.toString();
    }
}
