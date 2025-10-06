package sg.bigo.ads.controller.p481a;

import android.os.Parcel;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.InterfaceC9038d;

/* renamed from: sg.bigo.ads.controller.a.j */
/* loaded from: classes4.dex */
public class C9156j implements InterfaceC9038d {

    /* renamed from: a */
    String f26678a;

    /* renamed from: b */
    public boolean f26679b;

    /* renamed from: c */
    private String f26680c;

    public C9156j() {
    }

    public C9156j(String str, String str2, boolean z) {
        this.f26680c = str;
        this.f26678a = str2;
        this.f26679b = z;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public void mo29440a(Parcel parcel) {
        parcel.writeString(this.f26680c);
        parcel.writeString(this.f26678a);
        C9075i.m30507a(parcel, this.f26679b);
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public void mo29442b(Parcel parcel) {
        this.f26680c = C9075i.m30500a(parcel, "");
        this.f26678a = C9075i.m30500a(parcel, "");
        this.f26679b = C9075i.m30512b(parcel, false);
    }

    public String toString() {
        return super.toString();
    }
}
