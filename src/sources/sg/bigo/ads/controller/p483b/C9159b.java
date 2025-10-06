package sg.bigo.ads.controller.p483b;

import android.os.Parcel;
import sg.bigo.ads.api.p454a.InterfaceC8993c;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.controller.b.b */
/* loaded from: classes4.dex */
public final class C9159b implements InterfaceC8993c {

    /* renamed from: h */
    private static final int[][] f26688h = {new int[]{1, 2}, new int[]{3, 4}};

    /* renamed from: a */
    int f26689a = 0;

    /* renamed from: b */
    String f26690b = "";

    /* renamed from: c */
    String f26691c = "";

    /* renamed from: d */
    int f26692d = 0;

    /* renamed from: e */
    int f26693e = 0;

    /* renamed from: f */
    int f26694f = 0;

    /* renamed from: g */
    int f26695g = 0;

    @Override // sg.bigo.ads.api.p454a.InterfaceC8993c
    /* renamed from: a */
    public final int mo29981a() {
        return this.f26689a;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8993c
    /* renamed from: a */
    public final int mo29982a(int i2) {
        if (i2 == 1) {
            return this.f26695g;
        }
        if (i2 == 12) {
            return this.f26694f;
        }
        if (i2 == 3) {
            return this.f26692d;
        }
        if (i2 != 4) {
            return 0;
        }
        return this.f26693e;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeInt(this.f26689a);
        parcel.writeString(this.f26690b);
        parcel.writeString(this.f26691c);
        parcel.writeInt(this.f26692d);
        parcel.writeInt(this.f26693e);
        parcel.writeInt(this.f26694f);
        parcel.writeInt(this.f26695g);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8993c
    /* renamed from: a */
    public final boolean mo29983a(String str, int i2) {
        int i3 = !C9132q.m30789a((CharSequence) this.f26690b) ? 1 : 0;
        int i4 = !C9132q.m30789a((CharSequence) this.f26691c) ? 1 : 0;
        if (mo29982a(i2) > 0) {
            int i5 = f26688h[i3][i4];
            if (i5 != 1) {
                if (i5 != 2) {
                    return i5 == 3 && C9132q.m30790a(this.f26690b.split(","), str);
                }
                if (!C9132q.m30790a(this.f26691c.split(","), str)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26689a = parcel.readInt();
        this.f26690b = parcel.readString();
        this.f26691c = parcel.readString();
        this.f26692d = parcel.readInt();
        this.f26693e = parcel.readInt();
        this.f26694f = parcel.readInt();
        this.f26695g = parcel.readInt();
    }
}
