package sg.bigo.ads.controller.a;

import android.os.Parcel;

/* loaded from: classes4.dex */
public class j implements sg.bigo.ads.common.d {

    /* renamed from: a, reason: collision with root package name */
    String f18906a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f18907b;

    /* renamed from: c, reason: collision with root package name */
    private String f18908c;

    public j() {
    }

    public j(String str, String str2, boolean z) {
        this.f18908c = str;
        this.f18906a = str2;
        this.f18907b = z;
    }

    @Override // sg.bigo.ads.common.d
    public void a(Parcel parcel) {
        parcel.writeString(this.f18908c);
        parcel.writeString(this.f18906a);
        sg.bigo.ads.common.i.a(parcel, this.f18907b);
    }

    @Override // sg.bigo.ads.common.d
    public void b(Parcel parcel) {
        this.f18908c = sg.bigo.ads.common.i.a(parcel, "");
        this.f18906a = sg.bigo.ads.common.i.a(parcel, "");
        this.f18907b = sg.bigo.ads.common.i.b(parcel, false);
    }

    public String toString() {
        return super.toString();
    }
}
