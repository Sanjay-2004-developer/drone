package sg.bigo.ads;

import android.content.Context;
import android.os.Parcel;
import sg.bigo.ads.common.AbstractC9028c;
import sg.bigo.ads.common.C9075i;

/* renamed from: sg.bigo.ads.a */
/* loaded from: classes4.dex */
public final class C8923a extends AbstractC9028c {

    /* renamed from: a */
    public String f25153a;

    public C8923a(Context context) {
        super(context);
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: a */
    public final String mo29439a() {
        return "bigo_app.dat";
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeString(this.f25153a);
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: b */
    public final String mo29441b() {
        return "bigo_app.dat";
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f25153a = C9075i.m30500a(parcel, "");
    }
}
