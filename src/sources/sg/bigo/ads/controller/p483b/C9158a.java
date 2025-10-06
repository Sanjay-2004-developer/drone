package sg.bigo.ads.controller.p483b;

import android.os.Parcel;
import sg.bigo.ads.api.p454a.InterfaceC8991a;

/* renamed from: sg.bigo.ads.controller.b.a */
/* loaded from: classes4.dex */
final class C9158a implements InterfaceC8991a {

    /* renamed from: a */
    long f26681a;

    /* renamed from: b */
    String f26682b;

    /* renamed from: c */
    String f26683c;

    /* renamed from: d */
    String f26684d;

    /* renamed from: e */
    String f26685e;

    /* renamed from: f */
    String f26686f;

    /* renamed from: g */
    String f26687g;

    C9158a() {
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeLong(this.f26681a);
        parcel.writeString(this.f26682b);
        parcel.writeString(this.f26683c);
        parcel.writeString(this.f26684d);
        parcel.writeString(this.f26685e);
        parcel.writeString(this.f26686f);
        parcel.writeString(this.f26687g);
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26681a = parcel.readLong();
        this.f26682b = parcel.readString();
        this.f26683c = parcel.readString();
        this.f26684d = parcel.readString();
        this.f26685e = parcel.readString();
        this.f26686f = parcel.readString();
        this.f26687g = parcel.readString();
    }

    public final String toString() {
        return "{expressId=" + this.f26681a + ", name='" + this.f26682b + "', url='" + this.f26683c + "', md5='" + this.f26684d + "', style='" + this.f26685e + "', adTypes='" + this.f26686f + "', fileId='" + this.f26687g + "'}";
    }
}
