package sg.bigo.ads.controller.p481a.p482a;

import android.os.Parcel;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.InterfaceC9038d;

/* renamed from: sg.bigo.ads.controller.a.a.h */
/* loaded from: classes4.dex */
public final class C9147h implements InterfaceC9038d {

    /* renamed from: a */
    public long f26608a;

    /* renamed from: b */
    public long f26609b;

    /* renamed from: c */
    public long f26610c;

    /* renamed from: d */
    public long f26611d;

    /* renamed from: e */
    public long f26612e;

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.f26608a);
            parcel.writeLong(this.f26609b);
            parcel.writeLong(this.f26610c);
            parcel.writeLong(this.f26611d);
            parcel.writeLong(this.f26612e);
        }
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        synchronized (this) {
            this.f26608a = C9075i.m30499a(parcel, 0L);
            this.f26609b = C9075i.m30499a(parcel, 0L);
            this.f26610c = C9075i.m30499a(parcel, 0L);
            this.f26611d = C9075i.m30499a(parcel, 0L);
            this.f26612e = C9075i.m30499a(parcel, 0L);
        }
    }

    public final String toString() {
        return super.toString();
    }
}
